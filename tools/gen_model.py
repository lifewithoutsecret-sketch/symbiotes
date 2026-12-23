"""Генерирует модель брони, текстуры и превью. Запуск из корня проекта: python3 tools/gen_model.py [preview.png]"""
import math, random, sys
from PIL import Image

ROOT = 'src/main/'
TEX = 256
PARTS = ['head', 'body', 'right_arm', 'left_arm', 'right_leg', 'left_leg']
PIVOT = {'head': (0, 0, 0), 'body': (0, 0, 0), 'right_arm': (-5, 2, 0), 'left_arm': (5, 2, 0),
         'right_leg': (-1.9, 12, 0), 'left_leg': (1.9, 12, 0)}

def build(heavy):
    cubes = []
    def c(part, pos, size, mat, rx=0, ry=0, rz=0):
        cubes.append(dict(part=part, pos=pos, size=size, mat=mat, rot=(rx, ry, rz)))
    def both(part, pos, size, mat, rx=0, ry=0, rz=0):
        """Деталь правой конечности и её зеркальная копия на левой."""
        c('right_' + part, pos, size, mat, rx, ry, rz)
        c('left_' + part, (-pos[0], pos[1], pos[2]), size, mat, rx, -ry, -rz)

    # ---- морда ----
    c('head', (0, -4.1, 0), (9.6, 9.6, 9.6), 'flesh')
    for s in (-1, 1):
        c('head', (s * 2.3, -5.1, -4.95), (3.6, 1.7, .4), 'eye', rz=-s * 24)
        c('head', (s * 3.35, -6.0, -4.97), (2.0, 1.3, .4), 'eye', rz=-s * 38)
        c('head', (s * 2.4, -6.9, -4.9), (4.6, 1.2, 1.1), 'plate', rz=-s * 24)
        c('head', (s * 4.5, -1.6, -3.4), (1.6, 3.6, 3.6), 'plate', rz=s * 12)
    c('head', (0, -1.25, -4.82), (7.8, 2.9, .4), 'maw')
    for i, x in enumerate((-3.1, -1.9, -.65, .65, 1.9, 3.1)):
        c('head', (x, -2.05 + (0.25 if i in (1, 4) else 0), -5.15), (.75, 1.7 if i in (1, 4) else 1.15, .45), 'bone')
    for x in (-2.6, -1.3, 0, 1.3, 2.6):
        c('head', (x, -.3, -5.15), (.75, 1.05, .45), 'bone')
    c('head', (0, .65, -4.3), (8.6, 1.3, 2.0), 'plate')
    c('head', (.45, .2, -5.55), (2.0, 2.4, .6), 'tongue', rx=-8)
    c('head', (.8, 2.1, -5.9), (1.5, 2.2, .5), 'tongue', rx=-14, rz=-12)
    if heavy:
        c('head', (0, -9.3, -.6), (2.2, 1.4, 8.2), 'plate')
        for s in (-1, 1):
            c('head', (s * 3.4, -9.1, .4), (1.6, 1.4, 6.6), 'plate', rz=s * 18)

    # ---- туловище и эмблема ----
    front = -3.7 if heavy else -2.55
    if heavy:
        c('body', (0, 2.7, 0), (11.4, 6.2, 6.4), 'flesh')
        c('body', (0, 7.4, 0), (9.2, 3.8, 5.4), 'flesh')
        for s in (-1, 1):
            c('body', (s * 2.85, 2.3, -3.25), (5.5, 4.2, .9), 'plate', rz=-s * 7)
            c('body', (s * 4.3, -.1, .5), (4.6, 2.4, 5.4), 'plate', rz=s * 22)
            c('body', (s * 4.7, 7.4, -.2), (1.2, 4.2, 4.8), 'plate', rz=s * 12)
            for y in (6.3, 8.0, 9.7):
                c('body', (s * 1.55, y, -2.85), (2.8, 1.45, .9), 'plate', rz=-s * 6)
        c('body', (0, 11.1, 0), (9.0, 2.0, 5.2), 'plate')
        c('body', (0, 3.0, 3.6), (8.4, 5.6, 1.6), 'plate')
        for y, z, n in ((.6, 5.0, 3.6), (3.2, 5.3, 4.2), (6.0, 4.4, 3.2), (8.6, 3.6, 2.4)):
            c('body', (0, y, z), (1.2, 1.2, n), 'spike', rx=28)
    else:
        c('body', (0, 5.9, 0), (8.6, 12.2, 4.8), 'flesh')
    z = front - .2 if heavy else front
    for s in (-1, 1):
        c('body', (s * 2.3, 1.5, z - .2), (4.8, .8, .3), 'emblem', rz=s * -28)
        c('body', (s * 3.0, 3.3, z - .2), (3.6, .65, .3), 'emblem', rz=s * -12)
        c('body', (s * 2.5, 4.9, z - .2 if heavy else z), (3.0, .55, .3), 'emblem', rz=s * 20)
        c('body', (s * .65, 3.6, z - .2), (.8, 4.4, .3), 'emblem', rz=s * 14)
    c('body', (0, 2.6, z - .25), (1.7, 1.9, .3), 'emblem')

    # ---- руки ----
    if heavy:
        both('arm', (-1.7, -.7, 0), (6.6, 4.4, 6.6), 'plate', rz=-6)
        both('arm', (-1.8, 1.5, 0), (7.0, 1.1, 7.0), 'flesh', rz=-6)
        both('arm', (-2.6, -3.5, -1.4), (1.3, 2.8, 1.3), 'spike', rz=-24)
        both('arm', (-3.8, -2.8, 1.3), (1.2, 2.4, 1.2), 'spike', rz=-40)
        both('arm', (-1.3, 3.4, 0), (5.2, 4.2, 5.2), 'flesh')
        both('arm', (-1.4, 7.4, 0), (6.2, 5.2, 6.2), 'plate')
        both('arm', (-1.4, 5.1, 0), (6.7, 1.0, 6.7), 'flesh')
        both('arm', (-1.4, 10.6, -.2), (5.8, 2.8, 5.8), 'flesh')
        both('arm', (-4.7, 7.0, .6), (1.0, 3.2, 1.6), 'spike', rz=24)
    else:
        both('arm', (-1.0, 4.0, 0), (4.7, 12.4, 4.7), 'flesh')
        both('arm', (-1.2, -.9, 0), (5.2, 2.8, 5.2), 'plate', rz=-6)
    claw_z = -2.9 if heavy else -2.0
    for x in (-3.0, -1.4, .2):
        both('arm', (x, 12.3 if heavy else 11.0, claw_z), (.9, 2.4, .9), 'bone', rx=-18)

    # ---- ноги ----
    if heavy:
        both('leg', (-.35, 2.6, 0), (4.9, 5.4, 5.2), 'flesh')
        both('leg', (-.6, 2.4, -2.7), (3.4, 4.0, .8), 'plate', rz=8)
        both('leg', (-.2, 5.8, -2.8), (3.8, 2.4, 1.6), 'plate')
        both('leg', (-.2, 5.2, -4.0), (1.0, 1.0, 1.8), 'spike', rx=30)
        both('leg', (-.35, 8.4, 0), (4.8, 4.0, 5.0), 'plate')
        both('leg', (-.4, 10.9, -.7), (5.0, 2.4, 6.4), 'flesh')
        for x in (-1.8, -.3, 1.2):
            both('leg', (x, 11.5, -4.4), (.9, .9, 1.8), 'bone', rx=12)
    else:
        both('leg', (0, 6.0, 0), (4.6, 12.2, 4.7), 'flesh')
    return cubes

def build_weapon(kind):
    """Оружие вырастает из правого кулака (ось Y руки смотрит вниз, -Z вперёд)."""
    cubes = []
    def c(pos, size, mat, rx=0, ry=0, rz=0):
        cubes.append(dict(part='right_arm', pos=pos, size=size, mat=mat, rot=(rx, ry, rz)))
    x = -1.4
    if kind == 'axe':
        c((x, 14.2, 0), (2.8, 7.0, 2.8), 'flesh')
        c((x, 18.6, 0), (2.2, 4.0, 2.2), 'flesh')
        c((x, 17.4, -2.6), (1.8, 4.4, 3.4), 'plate')
        c((x, 17.4, -5.0), (1.4, 8.4, 2.2), 'plate')
        c((x, 17.4, -6.4), (.8, 10.6, 1.0), 'bone')
        c((x, 12.6, -6.0), (.8, 1.0, 2.2), 'bone', rx=-35)
        c((x, 22.2, -6.0), (.8, 1.0, 2.2), 'bone', rx=35)
        c((x, 17.4, 2.4), (1.4, 2.0, 3.2), 'spike')
        c((x, 17.4, -2.6), (2.1, .9, 3.0), 'maw')
    else:
        c((x, 13.0, 0), (3.2, 3.6, 4.2), 'flesh')
        c((x, 18.4, -.3), (1.2, 9.0, 3.4), 'plate')
        c((x, 18.4, -2.3), (.7, 9.0, .9), 'bone')
        c((x, 23.4, -.9), (1.0, 2.6, 2.0), 'plate', rx=20)
        c((x, 18.0, -.3), (1.5, 7.0, .7), 'maw')
        c((x, 15.0, 2.0), (.9, 3.0, 1.0), 'spike', rx=35)
    return cubes

# ---------- развёртка и покраска ----------
def uv_dims(cube):
    return [max(1, int(round(v))) for v in cube['size']]

def pack(cubes):
    x = y = row = 0
    for cube in sorted(cubes, key=lambda q: -(uv_dims(q)[1] + uv_dims(q)[2])):
        w, h, d = uv_dims(cube)
        fw, fh = 2 * (w + d), d + h
        if x + fw > TEX:
            x, y, row = 0, y + row, 0
        cube['uv'] = (x, y)
        x += fw
        row = max(row, fh)
    assert y + row <= TEX, 'texture too small'

def faces(cube):
    """(имя, u, v, ширина, высота) в раскладке ModelPart."""
    u, v = cube['uv']
    w, h, d = uv_dims(cube)
    return [('top', u + d, v, w, d), ('bottom', u + d + w, v, w, d),
            ('west', u, v + d, d, h), ('north', u + d, v + d, w, h),
            ('east', u + d + w, v + d, d, h), ('south', u + d + w + d, v + d, w, h)]

PALETTES = {
    'venom':       dict(flesh=(30, 28, 40), plate=(52, 47, 70), spike=(78, 70, 100), rim=(122, 112, 158), vein=(9, 8, 14)),
    'venom_titan': dict(flesh=(31, 37, 58), plate=(48, 60, 94), spike=(86, 102, 148), rim=(122, 148, 205), vein=(9, 11, 22)),
}
FIXED = dict(eye=(244, 248, 255), bone=(232, 228, 208), maw=(70, 8, 18), tongue=(188, 36, 66), emblem=(218, 224, 238))

def paint(cubes, palette, path):
    img = Image.new('RGBA', (TEX, TEX), (0, 0, 0, 0))
    rnd = random.Random(11)
    shade = lambda color, k: tuple(max(0, min(255, int(c * k))) for c in color) + (255,)
    for cube in cubes:
        mat = cube['mat']
        base = FIXED.get(mat) or palette[mat]
        for name, u, v, w, h in faces(cube):
            for i in range(w):
                for j in range(h):
                    k = 1.0
                    if mat in ('flesh', 'plate', 'spike'):
                        k = rnd.uniform(.9, 1.1) * (1.18 - .34 * j / max(1, h - 1))
                        color = base
                        if mat == 'plate' and h > 1 and j == 0: color, k = palette['rim'], 1.0
                        elif mat == 'plate' and w > 2 and i in (0, w - 1): k *= .72
                    else:
                        color = base
                        k = rnd.uniform(.96, 1.04)
                        if mat == 'tongue' and i == w // 2: k = .7
                    img.putpixel((u + i, v + j), shade(color, k))
            if mat in ('flesh', 'plate') and w >= 4 and h >= 3:
                for _ in range(max(1, w * h // 40)):
                    i, j = rnd.randrange(w), rnd.randrange(h)
                    for step in range(rnd.randint(3, 7)):
                        if 0 <= i < w and 0 <= j < h:
                            img.putpixel((u + i, v + j), palette['vein'] + (255,))
                            if step == 0 and j + 1 < h: img.putpixel((u + i, v + j + 1), shade(palette['rim'], .8))
                        i += rnd.choice((-1, 0, 1)); j += rnd.choice((0, 1))
    img.save(path)
    return img

# ---------- Java ----------
def java(models):
    out = ['package com.symbiotes.client;', '',
           'import net.minecraft.client.model.geom.PartPose;',
           'import net.minecraft.client.model.geom.builders.*;', '',
           '/** Сгенерировано tools/gen_model.py, руками не править. */',
           'public final class SuitGeometry {']
    f = lambda v: f'{round(float(v), 4)}F'
    for model, cubes in models.items():
        for glow in (False, True):
            out += [f'    public static LayerDefinition {model + ("Glow" if glow else "")}() {{',
                    '        MeshDefinition mesh = new MeshDefinition();',
                    '        PartDefinition root = mesh.getRoot();']
            for part in PARTS:
                out.append(f'        PartDefinition {part} = root.addOrReplaceChild("{part}", CubeListBuilder.create(), PartPose.ZERO);')
                for n, q in enumerate(x for x in cubes if x['part'] == part and (x['mat'] == 'eye') == glow):
                    dims = uv_dims(q)
                    grow = [(s - d) / 2 for s, d in zip(q['size'], dims)]
                    out.append(f'        add({part}, "c{n}", {q["uv"][0]}, {q["uv"][1]}, {", ".join(map(str, dims))}, '
                               f'{", ".join(map(f, grow))}, {", ".join(map(f, q["pos"]))}, {", ".join(map(f, map(math.radians, q["rot"])))});')
            out += [f'        return LayerDefinition.create(mesh, {TEX}, {TEX});', '    }', '']
    out += ['    private static void add(PartDefinition parent, String name, int u, int v, int w, int h, int d,',
            '                            float gx, float gy, float gz, float x, float y, float z,',
            '                            float rx, float ry, float rz) {',
            '        parent.addOrReplaceChild(name, CubeListBuilder.create().texOffs(u, v)',
            '                        .addBox(-w / 2F, -h / 2F, -d / 2F, w, h, d, new CubeDeformation(gx, gy, gz)),',
            '                PartPose.offsetAndRotation(x, y, z, rx, ry, rz));',
            '    }', '}', '']
    open(ROOT + 'java/com/symbiotes/client/SuitGeometry.java', 'w', encoding='utf-8').write('\n'.join(out))

# ---------- превью: тот же порядок поворотов, что в игре ----------
def preview(views, path):
    import numpy as np
    W, H, S = 420, 620, 15
    sheet = Image.new('RGB', (W * len(views), H), (150, 185, 225))
    for n, (cubes, tex, yaw) in enumerate(views):
        tex = np.array(tex)
        img = np.array(Image.new('RGB', (W, H), (150, 185, 225)))
        depth = np.full((H, W), 1e9)
        cy, sy = math.cos(math.radians(yaw)), math.sin(math.radians(yaw))
        ct, st = math.cos(math.radians(12)), math.sin(math.radians(12))
        def project(p):
            x, y, z = p
            x, z = x * cy - z * sy, x * sy + z * cy
            y, z = y * ct + z * st, -y * st + z * ct
            return np.array([W / 2 + x * S, H / 2 + (y - 7) * S, z])
        def quad(o, a, b, color_at, light):
            p0, pa, pb = project(o), project(o + a), project(o + b)
            e1, e2 = (pa - p0), (pb - p0)
            det = e1[0] * e2[1] - e1[1] * e2[0]
            if abs(det) < 1e-6: return
            pts = np.array([p0, pa, pb, pa + e2])
            x0, y0 = np.maximum(pts[:, :2].min(0).astype(int), 0)
            x1, y1 = np.minimum(pts[:, :2].max(0).astype(int) + 2, (W, H))
            if x1 <= x0 or y1 <= y0: return
            gx, gy = np.meshgrid(np.arange(x0, x1) + .5, np.arange(y0, y1) + .5)
            dx, dy = gx - p0[0], gy - p0[1]
            s = (dx * e2[1] - dy * e2[0]) / det
            t = (dy * e1[0] - dx * e1[1]) / det
            z = p0[2] + s * e1[2] + t * e2[2]
            m = (s >= 0) & (s <= 1) & (t >= 0) & (t <= 1) & (z < depth[y0:y1, x0:x1])
            if not m.any(): return
            colors = color_at(np.clip(s[m], 0, .999), np.clip(t[m], 0, .999))
            img[y0:y1, x0:x1][m] = np.clip(colors * light, 0, 255)
            depth[y0:y1, x0:x1][m] = z[m]
        def box(center, half, R, part, colors, full):
            origin = np.array(PIVOT[part], float)
            hx, hy, hz = half
            X, Y, Z = np.eye(3)
            spec = {'top': ((-hx, -hy, hz), 2 * hx * X, -2 * hz * Z, 1.0), 'bottom': ((-hx, hy, -hz), 2 * hx * X, 2 * hz * Z, .55),
                    'north': ((-hx, -hy, -hz), 2 * hx * X, 2 * hy * Y, .95), 'south': ((hx, -hy, hz), -2 * hx * X, 2 * hy * Y, .8),
                    'west': ((-hx, -hy, hz), -2 * hz * Z, 2 * hy * Y, .7), 'east': ((hx, -hy, -hz), 2 * hz * Z, 2 * hy * Y, .7)}
            for name, (o, a, b, light) in spec.items():
                quad(origin + center + R @ np.array(o), R @ a, R @ b, colors(name), 1.0 if full else light)
        # скин игрока под костюмом (ярко-розовый: если его видно на картинке, это ошибка)
        for part, pos, size in (('head', (0, -4, 0), (9, 9, 9)), ('body', (0, 6, 0), (8.5, 12.5, 4.5)),
                                ('right_arm', (-1, 4, 0), (4.5, 12.5, 4.5)), ('left_arm', (1, 4, 0), (4.5, 12.5, 4.5)),
                                ('right_leg', (0, 6, 0), (4.5, 12.5, 4.5)), ('left_leg', (0, 6, 0), (4.5, 12.5, 4.5))):
            box(np.array(pos, float), np.array(size) / 2, np.eye(3), part,
                lambda name: (lambda s, t: np.tile((255, 0, 200), (len(s), 1))), False)
        # костюм-основа повторяет форму скина
            box(np.array(pos, float), np.array(size) / 2 + .02, np.eye(3), part,
                lambda name: (lambda s, t: np.tile((22, 24, 36), (len(s), 1))), False)
        for q in cubes:
            rx, ry, rz = map(math.radians, q['rot'])
            mx = np.array([[1, 0, 0], [0, math.cos(rx), -math.sin(rx)], [0, math.sin(rx), math.cos(rx)]])
            my = np.array([[math.cos(ry), 0, math.sin(ry)], [0, 1, 0], [-math.sin(ry), 0, math.cos(ry)]])
            mz = np.array([[math.cos(rz), -math.sin(rz), 0], [math.sin(rz), math.cos(rz), 0], [0, 0, 1]])
            table = {f[0]: f[1:] for f in faces(q)}
            def colors(name, table=table, q=q):
                u, v, w, h = table[name]
                src = np.array(q['img']) if 'img' in q else tex
                return lambda s, t: src[(v + t * h).astype(int), (u + s * w).astype(int), :3].astype(float)
            box(np.array(q['pos'], float), np.array(q['size']) / 2, mz @ my @ mx, q['part'], colors, q['mat'] == 'eye')
        sheet.paste(Image.fromarray(img), (n * W, 0))
    sheet.save(path)

models = {'heavy': build(True), 'light': build(False), 'axe': build_weapon('axe'), 'blade': build_weapon('blade')}
for cubes in models.values(): pack(cubes)
assets = ROOT + 'resources/assets/symbiotes/textures/entity/'
textures = {'venom_titan': paint(models['heavy'], PALETTES['venom_titan'], assets + 'venom_titan.png'),
            'venom': paint(models['light'], PALETTES['venom'], assets + 'venom.png')}
weapons = {(name, w): paint(models[w], PALETTES[name], f'{assets}{name}_{w}.png')
           for name in PALETTES for w in ('axe', 'blade')}
for name, pal in PALETTES.items():
    skin = Image.new('RGBA', (64, 64))
    rnd = random.Random(3)
    for x in range(64):
        for y in range(64):
            skin.putpixel((x, y), tuple(int(c * rnd.uniform(.75, .95)) for c in pal['flesh']) + (255,))
    skin.save(assets + name + '_skin.png')
java(models)
if len(sys.argv) > 1:
    t, l = textures['venom_titan'], textures['venom']
    with_weapon = lambda body, name, w: models[body] + [dict(q, img=weapons[name, w]) for q in models[w]]
    preview([(models['heavy'], t, 0), (with_weapon('heavy', 'venom_titan', 'axe'), t, 55),
             (with_weapon('light', 'venom', 'blade'), l, 55)], sys.argv[1])
