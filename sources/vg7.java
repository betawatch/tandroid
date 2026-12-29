// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class vg7 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ mk7 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ long e;
    public final /* synthetic */ long f;
    public final /* synthetic */ int g;
    public final /* synthetic */ int h;
    public final /* synthetic */ int i;
    public final /* synthetic */ int j;
    public final /* synthetic */ int k;
    public final /* synthetic */ int l;
    public final /* synthetic */ int m;
    public final /* synthetic */ int n;
    public final /* synthetic */ long o;
    public final /* synthetic */ int p;
    public final /* synthetic */ boolean q;
    public final /* synthetic */ int r;
    public final /* synthetic */ boolean s;
    public final /* synthetic */ boolean t;

    public /* synthetic */ vg7(mk7 mk7Var, int i, int i2, long j, long j2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, long j3, int i11, boolean z, int i12, boolean z2, boolean z3) {
        this.b = mk7Var;
        this.c = i;
        this.d = i2;
        this.e = j;
        this.f = j2;
        this.g = i3;
        this.h = i4;
        this.i = i5;
        this.j = i6;
        this.k = i7;
        this.l = i8;
        this.m = i9;
        this.n = i10;
        this.o = j3;
        this.p = i11;
        this.q = z;
        this.r = i12;
        this.s = z2;
        this.t = z3;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        int i;
        switch (this.a) {
            case 0:
                mk7 mk7Var = this.b;
                long j = this.e;
                long j2 = this.f;
                int i2 = this.c;
                int i3 = this.d;
                int i4 = this.g;
                int i5 = this.h;
                int i6 = this.i;
                int i7 = this.j;
                int i8 = this.k;
                int i9 = this.l;
                int i10 = this.m;
                int i11 = this.n;
                long j3 = this.o;
                int i12 = this.p;
                boolean z = this.q;
                int i13 = this.r;
                boolean z2 = this.s;
                boolean z3 = this.t;
                if (tLObject == null) {
                    if (tL_error != null && "SHORTCUT_INVALID".equals(tL_error.text)) {
                        mk7Var.Z3(new kfd(), 0, j, j2, i2, i3, i4, false, i5, i6, i7, i8, i9, i10, false, i11, j3, i12, z, i13, z2, z3, null);
                        break;
                    }
                } else {
                    ifd ifdVar = (ifd) tLObject;
                    if (!(ifdVar instanceof lfd)) {
                        mk7Var.Z3(ifdVar, ifdVar.messages.size(), j, j2, i2, i3, i4, false, i5, i6, i7, i8, i9, i10, false, i11, j3, i12, z, i13, z2, z3, null);
                        break;
                    }
                }
                break;
            default:
                if (tLObject != null) {
                    ifd ifdVar2 = (ifd) tLObject;
                    if (!(ifdVar2 instanceof lfd)) {
                        int i14 = this.d;
                        if (i14 == 0 || ifdVar2.messages.isEmpty()) {
                            i = this.c;
                        } else {
                            i = ((TLRPC.Message) h50.g(1, ifdVar2.messages)).id;
                            int size = ifdVar2.messages.size() - 1;
                            while (true) {
                                if (size >= 0) {
                                    TLRPC.Message message = ifdVar2.messages.get(size);
                                    if (message.date > i14) {
                                        i = message.id;
                                    } else {
                                        size--;
                                    }
                                }
                            }
                        }
                        this.b.Z3(ifdVar2, ifdVar2.messages.size(), this.e, this.f, this.g, i, i14, false, this.h, this.i, this.j, this.k, this.l, this.m, false, this.n, this.o, this.p, this.q, this.r, this.s, this.t, null);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ vg7(mk7 mk7Var, long j, long j2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, long j3, int i11, boolean z, int i12, boolean z2, boolean z3) {
        this.b = mk7Var;
        this.e = j;
        this.f = j2;
        this.c = i;
        this.d = i2;
        this.g = i3;
        this.h = i4;
        this.i = i5;
        this.j = i6;
        this.k = i7;
        this.l = i8;
        this.m = i9;
        this.n = i10;
        this.o = j3;
        this.p = i11;
        this.q = z;
        this.r = i12;
        this.s = z2;
        this.t = z3;
    }
}
