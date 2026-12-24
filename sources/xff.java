// default package

import java.io.IOException;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class xff implements Cloneable {
    public final bgf a;
    public bgf b;
    public boolean c = false;

    public xff(bgf bgfVar) {
        this.a = bgfVar;
        this.b = (bgf) bgfVar.d(4);
    }

    public static void b(bgf bgfVar, bgf bgfVar2) {
        sof sofVar = sof.c;
        sofVar.getClass();
        sofVar.a(bgfVar.getClass()).e(bgfVar, bgfVar2);
    }

    public final void a(bgf bgfVar) {
        if (this.c) {
            d();
            this.c = false;
        }
        b(this.b, bgfVar);
    }

    public final void c(byte[] bArr, int i, fdf fdfVar) {
        if (this.c) {
            d();
            this.c = false;
        }
        try {
            sof sofVar = sof.c;
            bgf bgfVar = this.b;
            sofVar.getClass();
            kpf a = sofVar.a(bgfVar.getClass());
            bgf bgfVar2 = this.b;
            m3e m3eVar = new m3e();
            fdfVar.getClass();
            a.c(bgfVar2, bArr, 0, i, m3eVar);
        } catch (IndexOutOfBoundsException unused) {
            throw thf.a();
        } catch (thf e) {
            throw e;
        } catch (IOException e2) {
            w5c.i("Reading from byte array should not throw IOException.", e2);
        }
    }

    public final /* synthetic */ Object clone() {
        xff xffVar = (xff) this.a.d(5);
        xffVar.a(e());
        return xffVar;
    }

    public final void d() {
        bgf bgfVar = (bgf) this.b.d(4);
        b(bgfVar, this.b);
        this.b = bgfVar;
    }

    public final bgf e() {
        boolean z = this.c;
        bgf bgfVar = this.b;
        if (z) {
            return bgfVar;
        }
        sof sofVar = sof.c;
        sofVar.getClass();
        sofVar.a(bgfVar.getClass()).b(bgfVar);
        this.c = true;
        return this.b;
    }

    public final bgf f() {
        bgf e = e();
        boolean z = true;
        byte byteValue = ((Byte) e.d(1)).byteValue();
        if (byteValue != 1) {
            if (byteValue == 0) {
                z = false;
            } else {
                sof sofVar = sof.c;
                sofVar.getClass();
                z = sofVar.a(e.getClass()).a(e);
                e.d(2);
            }
        }
        if (z) {
            return e;
        }
        throw new su2("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}
