// default package

import java.io.FileInputStream;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class via implements tha {
    public final fja a;

    public via(fja fjaVar) {
        fjaVar.getClass();
        this.a = fjaVar;
    }

    @Override // tha
    public final Object d() {
        return new uia(this.a.a(null), null, null);
    }

    @Override // tha
    public final void h(Object obj, vic vicVar) {
        byte[] bytes = d36.d.b(uia.Companion.serializer(), (uia) obj).getBytes(wl1.a);
        bytes.getClass();
        vicVar.a.write(bytes);
    }

    @Override // tha
    public final Object l(FileInputStream fileInputStream) {
        try {
            d36 d36Var = d36.d;
            String str = new String(e6e.b(fileInputStream), wl1.a);
            uuf uufVar = d36Var.b;
            return (uia) d36Var.a(uia.Companion.serializer(), str);
        } catch (Exception e) {
            throw new q03("Cannot parse session data", e);
        }
    }
}
