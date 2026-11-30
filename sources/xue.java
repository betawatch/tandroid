// default package

import java.io.IOException;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class xue implements Cloneable {
    public final bve a;
    public bve b;
    public boolean c = false;

    public xue(bve bveVar) {
        this.a = bveVar;
        this.b = (bve) bveVar.d(4);
    }

    public static void b(bve bveVar, bve bveVar2) {
        t3f t3fVar = t3f.c;
        t3fVar.getClass();
        t3fVar.a(bveVar.getClass()).d(bveVar, bveVar2);
    }

    public final void a(bve bveVar) {
        if (this.c) {
            d();
            this.c = false;
        }
        b(this.b, bveVar);
    }

    public final void c(byte[] bArr, int i, fse fseVar) {
        if (this.c) {
            d();
            this.c = false;
        }
        try {
            t3f t3fVar = t3f.c;
            bve bveVar = this.b;
            t3fVar.getClass();
            l4f a = t3fVar.a(bveVar.getClass());
            bve bveVar2 = this.b;
            iid iidVar = new iid();
            fseVar.getClass();
            a.c(bveVar2, bArr, 0, i, iidVar);
        } catch (IndexOutOfBoundsException unused) {
            throw twe.a();
        } catch (twe e) {
            throw e;
        } catch (IOException e2) {
            wtb.j("Reading from byte array should not throw IOException.", e2);
        }
    }

    public final /* synthetic */ Object clone() {
        xue xueVar = (xue) this.a.d(5);
        xueVar.a(e());
        return xueVar;
    }

    public final void d() {
        bve bveVar = (bve) this.b.d(4);
        b(bveVar, this.b);
        this.b = bveVar;
    }

    public final bve e() {
        boolean z = this.c;
        bve bveVar = this.b;
        if (z) {
            return bveVar;
        }
        t3f t3fVar = t3f.c;
        t3fVar.getClass();
        t3fVar.a(bveVar.getClass()).b(bveVar);
        this.c = true;
        return this.b;
    }

    public final bve f() {
        bve e = e();
        boolean z = true;
        byte byteValue = ((Byte) e.d(1)).byteValue();
        if (byteValue != 1) {
            if (byteValue == 0) {
                z = false;
            } else {
                t3f t3fVar = t3f.c;
                t3fVar.getClass();
                z = t3fVar.a(e.getClass()).a(e);
                e.d(2);
            }
        }
        if (z) {
            return e;
        }
        throw new iq2("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}
