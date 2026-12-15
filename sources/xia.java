// default package

import java.io.FileInputStream;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class xia implements vha {
    public final hja a;

    public xia(hja hjaVar) {
        hjaVar.getClass();
        this.a = hjaVar;
    }

    @Override // vha
    public final Object d() {
        return new wia(this.a.a(null), null, null);
    }

    @Override // vha
    public final void h(Object obj, xic xicVar) {
        byte[] bytes = f36.d.b(wia.Companion.serializer(), (wia) obj).getBytes(wl1.a);
        bytes.getClass();
        xicVar.a.write(bytes);
    }

    @Override // vha
    public final Object l(FileInputStream fileInputStream) {
        try {
            f36 f36Var = f36.d;
            String str = new String(g6e.b(fileInputStream), wl1.a);
            wuf wufVar = f36Var.b;
            return (wia) f36Var.a(wia.Companion.serializer(), str);
        } catch (Exception e) {
            throw new q03("Cannot parse session data", e);
        }
    }
}
