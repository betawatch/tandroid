// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class zai {
    public static y0h a(ghb ghbVar) {
        vug vugVar = (vug) xj7.c().a(vug.class);
        e0i e0iVar = (e0i) vugVar.a.c(ghbVar);
        Executor executor = (Executor) vugVar.b.a.get();
        xri b = fsi.b();
        y0h y0hVar = new y0h(e0iVar, executor);
        o4f o4fVar = new o4f((byte) 4);
        o4fVar.d = dii.b;
        rpg rpgVar = new rpg((byte) 8);
        rpgVar.c = ghbVar.a();
        rpgVar.b = uii.b;
        o4fVar.e = new doi(rpgVar);
        emg.a(1, new fe1(b, new yy(o4fVar, 1), xii.R4, b.c(), (byte) 5));
        return y0hVar;
    }
}
