// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class wg7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mk7 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;
    public final /* synthetic */ int g;
    public final /* synthetic */ long h;
    public final /* synthetic */ long i;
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
    public final /* synthetic */ TLMethod u;

    public /* synthetic */ wg7(mk7 mk7Var, long j, int i, int i2, int i3, long j2, int i4, int i5, int i6, int i7, int i8, int i9, int i10, long j3, int i11, boolean z, int i12, boolean z2, boolean z3, TLMethod tLMethod, byte b) {
        this.a = b;
        this.b = mk7Var;
        this.h = j;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.i = j2;
        this.f = i4;
        this.g = i5;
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
        this.u = tLMethod;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        int i;
        int i2;
        byte b = this.a;
        TLMethod tLMethod = this.u;
        int i3 = this.d;
        switch (b) {
            case 0:
                v2e v2eVar = (v2e) tLMethod;
                mk7 mk7Var = this.b;
                int i4 = this.f;
                if (tLObject != null) {
                    ifd ifdVar = (ifd) tLObject;
                    ArrayList<TLRPC.Message> arrayList = ifdVar.messages;
                    long j = this.h;
                    mk7Var.u4(arrayList, j);
                    int size = ifdVar.messages.size();
                    int i5 = this.c;
                    if (size > i5) {
                        ifdVar.messages.remove(0);
                    }
                    int i6 = this.e;
                    if (i6 != 0 && !ifdVar.messages.isEmpty()) {
                        i3 = ((TLRPC.Message) h50.g(1, ifdVar.messages)).id;
                        int size2 = ifdVar.messages.size() - 1;
                        while (true) {
                            if (size2 >= 0) {
                                TLRPC.Message message = ifdVar.messages.get(size2);
                                if (message.date > i6) {
                                    i3 = message.id;
                                } else {
                                    size2--;
                                }
                            }
                        }
                    }
                    mk7Var.Z3(ifdVar, ifdVar.messages.size(), j, this.i, i5, i3, i6, false, i4, this.g, this.j, this.k, this.l, this.m, false, this.n, this.o, this.p, this.q, this.r, this.s, this.t, null);
                    break;
                } else {
                    nm.h3(new ya6(mk7Var, i4, v2eVar, tL_error, (byte) 8));
                    break;
                }
            case 1:
                q2e q2eVar = (q2e) tLMethod;
                mk7 mk7Var2 = this.b;
                int i7 = this.j;
                if (tLObject == null) {
                    nm.h3(new ya6(mk7Var2, i7, q2eVar, tL_error, (byte) 7));
                    break;
                } else {
                    ifd ifdVar2 = (ifd) tLObject;
                    int size3 = ifdVar2.messages.size();
                    int i8 = this.c;
                    if (size3 > i8) {
                        ifdVar2.messages.remove(0);
                    }
                    boolean isEmpty = ifdVar2.messages.isEmpty();
                    int i9 = this.e;
                    int i10 = this.g;
                    if (!isEmpty) {
                        if (i9 == 0) {
                            int i11 = this.f;
                            if (i11 != 0 && i10 == 2 && i3 > 0) {
                                for (int size4 = ifdVar2.messages.size() - 1; size4 >= 0; size4--) {
                                    TLRPC.Message message2 = ifdVar2.messages.get(size4);
                                    int i12 = message2.id;
                                    if (i12 > i11 && !message2.out) {
                                        i2 = i3;
                                        i = i12;
                                        mk7Var2.Z3(ifdVar2, ifdVar2.messages.size(), this.h, this.i, i8, i2, i9, false, i7, i, this.k, this.l, this.m, i10, false, this.n, this.o, this.p, this.q, this.r, this.s, this.t, null);
                                        break;
                                    }
                                }
                            }
                        } else {
                            int i13 = ((TLRPC.Message) h50.g(1, ifdVar2.messages)).id;
                            int size5 = ifdVar2.messages.size() - 1;
                            while (true) {
                                if (size5 >= 0) {
                                    TLRPC.Message message3 = ifdVar2.messages.get(size5);
                                    if (message3.date > i9) {
                                        i3 = message3.id;
                                    } else {
                                        size5--;
                                    }
                                } else {
                                    i3 = i13;
                                }
                            }
                        }
                    }
                    i = 0;
                    i2 = i3;
                    mk7Var2.Z3(ifdVar2, ifdVar2.messages.size(), this.h, this.i, i8, i2, i9, false, i7, i, this.k, this.l, this.m, i10, false, this.n, this.o, this.p, this.q, this.r, this.s, this.t, null);
                }
                break;
            default:
                q1e q1eVar = (q1e) tLMethod;
                mk7 mk7Var3 = this.b;
                int i14 = this.f;
                if (tLObject != null) {
                    ifd ifdVar3 = (ifd) tLObject;
                    ArrayList<TLRPC.Message> arrayList2 = ifdVar3.messages;
                    long j2 = this.h;
                    mk7Var3.u4(arrayList2, j2);
                    int size6 = ifdVar3.messages.size();
                    int i15 = this.c;
                    if (size6 > i15) {
                        ifdVar3.messages.remove(0);
                    }
                    int i16 = this.e;
                    if (i16 != 0 && !ifdVar3.messages.isEmpty()) {
                        i3 = ((TLRPC.Message) h50.g(1, ifdVar3.messages)).id;
                        int size7 = ifdVar3.messages.size() - 1;
                        while (true) {
                            if (size7 >= 0) {
                                TLRPC.Message message4 = ifdVar3.messages.get(size7);
                                if (message4.date > i16) {
                                    i3 = message4.id;
                                } else {
                                    size7--;
                                }
                            }
                        }
                    }
                    mk7Var3.Z3(ifdVar3, ifdVar3.messages.size(), j2, this.i, i15, i3, i16, false, i14, this.g, this.j, this.k, this.l, this.m, false, this.n, this.o, this.p, this.q, this.r, this.s, this.t, null);
                    break;
                } else {
                    nm.h3(new ya6(mk7Var3, i14, q1eVar, tL_error, (byte) 6));
                    break;
                }
        }
    }

    public /* synthetic */ wg7(mk7 mk7Var, int i, int i2, int i3, int i4, int i5, long j, long j2, int i6, int i7, int i8, int i9, int i10, long j3, int i11, boolean z, int i12, boolean z2, boolean z3, q2e q2eVar) {
        this.a = (byte) 1;
        this.b = mk7Var;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.g = i5;
        this.h = j;
        this.i = j2;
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
        this.u = q2eVar;
    }
}
