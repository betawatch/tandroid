// default package

import android.graphics.Canvas;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class z20 extends w06 {
    public final /* synthetic */ byte e;
    public final /* synthetic */ Object f;

    public /* synthetic */ z20(Object obj, byte b) {
        this.e = b;
        this.f = obj;
    }

    @Override // w06
    public final void a(RecyclerView recyclerView, fh9 fh9Var) {
        switch (this.e) {
            case 0:
                super.a(recyclerView, fh9Var);
                View view = fh9Var.a;
                view.setPressed(false);
                view.setTag(R.id.dragging, null);
                break;
            case 1:
                super.a(recyclerView, fh9Var);
                fh9Var.a.setPressed(false);
                break;
            case 2:
                super.a(recyclerView, fh9Var);
                View view2 = fh9Var.a;
                view2.setPressed(false);
                view2.setTag(R.id.dragging, null);
                break;
            case 3:
                super.a(recyclerView, fh9Var);
                View view3 = fh9Var.a;
                view3.setPressed(false);
                view3.setBackground(null);
                break;
            case 4:
                super.a(recyclerView, fh9Var);
                fh9Var.a.setPressed(false);
                break;
            case 5:
                super.a(recyclerView, fh9Var);
                fh9Var.a.setPressed(false);
                break;
            case 6:
                super.a(recyclerView, fh9Var);
                fh9Var.a.setPressed(false);
                break;
            case 7:
                super.a(recyclerView, fh9Var);
                fh9Var.a.setPressed(false);
                break;
            case 8:
                yjc yjcVar = (yjc) this.f;
                super.a(recyclerView, fh9Var);
                View view4 = fh9Var.a;
                view4.setPressed(false);
                if (view4.getBackground() instanceof rp9) {
                    rp9 rp9Var = (rp9) view4.getBackground();
                    if (rp9Var.c) {
                        rp9Var.c = false;
                        rp9Var.invalidateSelf();
                    }
                }
                if (yjcVar.K1()) {
                    yjcVar.P1(fh9Var);
                    view4.animate().scaleX(0.5f).scaleY(0.5f).setDuration(200L).setInterpolator(f73.h).start();
                    break;
                }
                break;
            default:
                super.a(recyclerView, fh9Var);
                break;
        }
    }

    @Override // w06
    public final int f(RecyclerView recyclerView, fh9 fh9Var) {
        k2a v;
        byte b = this.e;
        int i = 15;
        Object obj = this.f;
        switch (b) {
            case 0:
                if (fh9Var.f == 0) {
                    break;
                }
                break;
            case 1:
                ps0 ps0Var = (ps0) obj;
                if (!ps0Var.a0.H.F1 || !ps0Var.w.L(fh9Var.b())) {
                    break;
                } else {
                    ps0Var.f.setItemAnimator(ps0Var.n);
                    break;
                }
            case 2:
                if (fh9Var.f != 4 || !((eg1) fh9Var.a).H) {
                    break;
                } else {
                    break;
                }
                break;
            case 3:
                if (fh9Var.f == 5) {
                    break;
                } else {
                    break;
                }
            case 4:
                if (fh9Var.f != 1 || !((eg1) fh9Var.a).H) {
                    break;
                } else {
                    break;
                }
            case 5:
                if (fh9Var.f != 5 || !u(fh9Var.b())) {
                    break;
                } else {
                    break;
                }
                break;
            case 6:
                y4a y4aVar = (y4a) obj;
                if (fh9Var.b() >= y4aVar.w && fh9Var.b() < y4aVar.x) {
                    break;
                } else {
                    break;
                }
            case 7:
                int m = w06.m(0, 0);
                rsa rsaVar = ((csa) obj).y;
                if (rsaVar.F1 && recyclerView.getAdapter() != rsaVar.V && (v = v(fh9Var)) != null && v.b) {
                    break;
                }
                break;
            case 8:
                yjc yjcVar = (yjc) obj;
                if (yjcVar.l3 && yjcVar.h3.H(fh9Var.b()) >= 0) {
                    boolean z = yjcVar.g3.o;
                    boolean z2 = yjcVar.k3;
                    if (z) {
                        if (!z2) {
                            i = 3;
                        }
                    } else if (!z2) {
                        i = 12;
                    }
                    break;
                } else {
                    break;
                }
                break;
            default:
                if (!((etc) obj).E.s(fh9Var.b())) {
                    break;
                } else {
                    break;
                }
        }
        return w06.m(0, 0);
    }

    @Override // w06
    public final boolean l() {
        byte b = this.e;
        Object obj = this.f;
        switch (b) {
            case 1:
                return ((ps0) obj).a0.H.F1;
            case 5:
                return true;
            case 6:
                return ((y4a) obj).J.u();
            case 8:
                yjc yjcVar = (yjc) obj;
                return yjcVar.l3 && yjcVar.n3;
            default:
                return super.l();
        }
    }

    @Override // w06
    public final void n(Canvas canvas, RecyclerView recyclerView, fh9 fh9Var, float f, float f2, int i, boolean z) {
        byte b = this.e;
        Object obj = this.f;
        switch (b) {
            case 8:
                yjc yjcVar = (yjc) obj;
                if (i != 2 || z || !yjcVar.K1()) {
                    super.n(canvas, recyclerView, fh9Var, f, f2, i, z);
                    if (i == 2 && z) {
                        yjcVar.O1(fh9Var);
                        break;
                    }
                }
                break;
            case 9:
                super.n(canvas, recyclerView, fh9Var, f, f2, i, z);
                ((etc) obj).invalidate();
                break;
            default:
                super.n(canvas, recyclerView, fh9Var, f, f2, i, z);
                break;
        }
    }

    @Override // w06
    public final boolean o(RecyclerView recyclerView, fh9 fh9Var, fh9 fh9Var2) {
        ArrayList arrayList;
        int i;
        int i2;
        int i3;
        byte b = this.e;
        Object obj = this.f;
        int i4 = 0;
        switch (b) {
            case 0:
                int b2 = fh9Var.b();
                int b3 = fh9Var2.b();
                p30 p30Var = (p30) obj;
                if (!p30Var.k2) {
                    p30Var.l2.c(b2, b3);
                } else if (b2 <= 0 || b3 <= 0) {
                    break;
                } else {
                    p30Var.l2.c(b2 - 1, b3 - 1);
                }
                p30Var.m2.clear();
                p30Var.m2.addAll(p30Var.l2.c);
                p30Var.p1.j(b2, b3);
                break;
            case 1:
                ks0 ks0Var = ((ps0) obj).w;
                if (!ks0Var.L(fh9Var.b()) || !ks0Var.L(fh9Var2.b())) {
                    break;
                } else {
                    int b4 = fh9Var.b();
                    int b5 = fh9Var2.b();
                    ArrayList arrayList2 = ks0Var.n;
                    pfb pfbVar = ks0Var.e;
                    if (pfbVar != null && b4 >= 0 && b4 < pfbVar.i.size() && b5 >= 0 && b5 < ks0Var.e.i.size()) {
                        if (dt8.B(ks0Var.e)) {
                            arrayList = new ArrayList();
                            for (int i5 = 0; i5 < ks0Var.e.i.size(); i5++) {
                                arrayList.add(Integer.valueOf(((bb7) ks0Var.e.i.get(i5)).f1()));
                            }
                        } else {
                            arrayList = new ArrayList(ks0Var.e.g);
                        }
                        if (!ks0Var.r) {
                            arrayList2.clear();
                            arrayList2.addAll(arrayList);
                            ks0Var.r = true;
                        }
                        bb7 bb7Var = (bb7) ks0Var.e.i.get(b4);
                        arrayList.remove(Integer.valueOf(bb7Var.f1()));
                        arrayList.add(Utilities.j(b5, arrayList.size(), 0), Integer.valueOf(bb7Var.f1()));
                        ks0Var.e.C(arrayList, false);
                        ks0Var.j(b4, b5);
                        break;
                    }
                }
                break;
            case 2:
                if (fh9Var.f == fh9Var2.f) {
                    View view = fh9Var2.a;
                    if (!(view instanceof eg1) || ((eg1) view).H) {
                        bg1 bg1Var = ((ig1) obj).c;
                        int b6 = fh9Var.b();
                        int b7 = fh9Var2.b();
                        int i6 = b6 - 4;
                        int i7 = b7 - 4;
                        ig1 ig1Var = bg1Var.c;
                        ArrayList arrayList3 = ig1Var.w;
                        if (i6 < arrayList3.size() && i7 < arrayList3.size()) {
                            if (b6 != b7) {
                                ig1Var.d = true;
                            }
                            arrayList3.add(i7, (TLRPC.TL_username) arrayList3.remove(i6));
                            bg1Var.j(b6, b7);
                            int size = arrayList3.size();
                            int i8 = size + 3;
                            if (b6 == i8 || b7 == i8) {
                                bg1Var.h(b7, 3);
                                if (b7 == i8) {
                                    i8 = size + 2;
                                }
                                bg1Var.h(i8, 3);
                                break;
                            }
                        }
                    }
                }
                break;
            case 3:
                if (fh9Var.f != fh9Var2.f) {
                    break;
                } else {
                    t82 t82Var = ((v82) obj).K;
                    int b8 = fh9Var.b();
                    int b9 = fh9Var2.b();
                    v82 v82Var = (v82) t82Var.e;
                    int i9 = v82Var.F0;
                    dq8 dq8Var = v82Var.z1;
                    int i10 = b8 - i9;
                    int i11 = b9 - i9;
                    if (i10 >= 0 && i11 >= 0 && i10 < (i = v82Var.b0) && i11 < i) {
                        up8 b10 = dq8Var.b(i10);
                        SparseArray sparseArray = dq8Var.a;
                        sparseArray.put(i10, dq8Var.b(i11));
                        sparseArray.put(i11, b10);
                        CharSequence[] charSequenceArr = v82Var.W;
                        CharSequence charSequence = charSequenceArr[i10];
                        charSequenceArr[i10] = charSequenceArr[i11];
                        charSequenceArr[i11] = charSequence;
                        boolean[] zArr = v82Var.a0;
                        boolean z = zArr[i10];
                        zArr[i10] = zArr[i11];
                        zArr[i11] = z;
                        t82Var.j(b8, b9);
                        break;
                    }
                }
                break;
            case 4:
                if (fh9Var.f == fh9Var2.f) {
                    View view2 = fh9Var2.a;
                    if (!(view2 instanceof eg1) || ((eg1) view2).H) {
                        sb2 sb2Var = ((tb2) obj).g3;
                        int b11 = fh9Var.b();
                        int b12 = fh9Var2.b();
                        int i12 = b11 - 1;
                        int i13 = b12 - 1;
                        tb2 tb2Var = sb2Var.c;
                        ub2 ub2Var = tb2Var.j3;
                        ArrayList arrayList4 = ub2Var.O;
                        if (i12 < ub2Var.O.size() && i13 < arrayList4.size()) {
                            if (b11 != b12) {
                                tb2Var.h3 = true;
                            }
                            TLRPC.TL_username tL_username = (TLRPC.TL_username) arrayList4.get(i12);
                            arrayList4.set(i12, (TLRPC.TL_username) arrayList4.get(i13));
                            arrayList4.set(i13, tL_username);
                            sb2Var.j(b11, b12);
                            int size2 = arrayList4.size();
                            if (b11 == size2 || b12 == size2) {
                                sb2Var.h(b11, 3);
                                sb2Var.h(b12, 3);
                                break;
                            }
                        }
                    }
                }
                break;
            case 5:
                if (fh9Var.f != fh9Var2.f || !u(fh9Var.b()) || !u(fh9Var2.b())) {
                    break;
                } else {
                    pq8 pq8Var = ((rq8) obj).b;
                    int b13 = fh9Var.b();
                    int b14 = fh9Var2.b();
                    rq8 rq8Var = pq8Var.d;
                    int i14 = rq8Var.o0;
                    int i15 = b13 - i14;
                    int i16 = b14 - i14;
                    if (i15 >= 0 && i16 >= 0 && i15 < (i2 = rq8Var.E) && i16 < i2) {
                        CharSequence[] charSequenceArr2 = rq8Var.w;
                        CharSequence charSequence2 = charSequenceArr2[i15];
                        charSequenceArr2[i15] = charSequenceArr2[i16];
                        charSequenceArr2[i16] = charSequence2;
                        int[] iArr = rq8Var.r;
                        if (iArr != null) {
                            int i17 = iArr[i15];
                            iArr[i15] = iArr[i16];
                            iArr[i16] = i17;
                        }
                        boolean[] zArr2 = rq8Var.x;
                        boolean z2 = zArr2[i15];
                        zArr2[i15] = zArr2[i16];
                        zArr2[i16] = z2;
                        pq8Var.j(b13, b14);
                        break;
                    }
                }
                break;
            case 6:
                int b15 = fh9Var2.b();
                y4a y4aVar = (y4a) obj;
                ArrayList arrayList5 = y4aVar.e;
                if (b15 >= y4aVar.w && fh9Var2.b() < y4aVar.x) {
                    int b16 = fh9Var.b();
                    int b17 = fh9Var2.b();
                    int i18 = y4aVar.w;
                    int i19 = b16 - i18;
                    int i20 = b17 - i18;
                    arrayList5.indexOf(Integer.valueOf(i19));
                    arrayList5.get(b16 - y4aVar.w);
                    bb7 bb7Var2 = (bb7) arrayList5.get(i19);
                    bb7 bb7Var3 = (bb7) arrayList5.get(i20);
                    arrayList5.set(i19, bb7Var3);
                    arrayList5.set(i20, bb7Var2);
                    lt3 q = lt3.q(y4aVar.d);
                    ArrayList arrayList6 = q.H;
                    int indexOf = arrayList6.indexOf(bb7Var2);
                    int indexOf2 = arrayList6.indexOf(bb7Var3);
                    if (indexOf >= 0 && indexOf2 >= 0) {
                        arrayList6.set(indexOf, bb7Var3);
                        arrayList6.set(indexOf2, bb7Var2);
                    }
                    q.y();
                    y4aVar.c.j(b16, b17);
                    break;
                }
                break;
            case 7:
                csa csaVar = (csa) obj;
                ArrayList arrayList7 = csaVar.f;
                rsa rsaVar = csaVar.y;
                if (rsaVar.F1 && recyclerView.getAdapter() != rsaVar.V) {
                    k2a v = v(fh9Var);
                    k2a v2 = v(fh9Var2);
                    if (v != null && v2 != null && v.b && v2.b) {
                        int b18 = fh9Var.b();
                        int b19 = fh9Var2.b();
                        arrayList7.remove(b18);
                        arrayList7.add(b19, v);
                        csaVar.j(b18, b19);
                        csaVar.h = true;
                        break;
                    }
                }
                break;
            case 8:
                yjc yjcVar = (yjc) obj;
                tjc tjcVar = yjcVar.h3;
                if (tjcVar.H(fh9Var.b()) < 0 || tjcVar.H(fh9Var.b()) != tjcVar.H(fh9Var2.b())) {
                    break;
                } else {
                    int b20 = fh9Var.b();
                    int b21 = fh9Var2.b();
                    ArrayList arrayList8 = tjcVar.E;
                    if (tjcVar.N != null) {
                        int H = tjcVar.H(b20);
                        int H2 = tjcVar.H(b21);
                        if (H >= 0 && H == H2) {
                            boolean J = tjcVar.J(b20);
                            boolean J2 = tjcVar.J(b21);
                            arrayList8.add(b21, (iic) arrayList8.remove(b20));
                            tjcVar.j(b20, b21);
                            if (tjcVar.J(b21) != J) {
                                tjcVar.h(b21, 3);
                            }
                            if (tjcVar.J(b20) != J2) {
                                tjcVar.h(b20, 3);
                            }
                            if (tjcVar.M && (i3 = tjcVar.L) != H) {
                                tjcVar.F(i3);
                            }
                            tjcVar.M = true;
                            tjcVar.L = H;
                        }
                    }
                    yjcVar.R1();
                    break;
                }
                break;
            default:
                int b22 = fh9Var.b();
                int b23 = fh9Var2.b();
                etc etcVar = (etc) obj;
                ArrayList arrayList9 = etcVar.h;
                if (!etcVar.E.s(b22) || !etcVar.E.s(b23)) {
                    break;
                } else {
                    Pattern pattern = Utilities.a;
                    Object obj2 = arrayList9.get(b22);
                    arrayList9.set(b22, arrayList9.get(b23));
                    arrayList9.set(b23, obj2);
                    etcVar.y.j(b22, b23);
                    ArrayList arrayList10 = new ArrayList();
                    int size3 = arrayList9.size();
                    while (i4 < size3) {
                        Object obj3 = arrayList9.get(i4);
                        i4++;
                        arrayList10.add(Integer.valueOf(((btc) obj3).a));
                    }
                    etcVar.E.z(arrayList10);
                    break;
                }
                break;
        }
        return false;
    }

    @Override // w06
    public final void p(RecyclerView recyclerView, fh9 fh9Var, fh9 fh9Var2, int i, int i2, int i3) {
        switch (this.e) {
            case 2:
            case 8:
                break;
            default:
                super.p(recyclerView, fh9Var, fh9Var2, i, i2, i3);
                break;
        }
    }

    @Override // w06
    public final void q(fh9 fh9Var, int i) {
        upa upaVar;
        byte b = this.e;
        Object obj = this.f;
        byte b2 = 0;
        switch (b) {
            case 0:
                x20 x20Var = ((p30) obj).n1;
                if (fh9Var != null) {
                    x20Var.i1(false);
                }
                if (i != 0) {
                    x20Var.O0(false);
                    if (fh9Var != null) {
                        fh9Var.a.setPressed(true);
                    }
                }
                if (fh9Var != null) {
                    fh9Var.a.setTag(R.id.dragging, i == 2 ? Boolean.TRUE : null);
                    break;
                }
                break;
            case 1:
                ps0 ps0Var = (ps0) obj;
                hs0 hs0Var = ps0Var.f;
                if (fh9Var != null) {
                    hs0Var.i1(false);
                }
                if (i == 0) {
                    ks0 ks0Var = ps0Var.w;
                    ArrayList arrayList = ks0Var.n;
                    if (ks0Var.e != null && ks0Var.r) {
                        ArrayList arrayList2 = new ArrayList();
                        for (int i2 = 0; i2 < ks0Var.e.i.size(); i2++) {
                            arrayList2.add(Integer.valueOf(((bb7) ks0Var.e.i.get(i2)).f1()));
                        }
                        boolean z = arrayList.size() != arrayList2.size();
                        if (!z) {
                            int i3 = 0;
                            while (true) {
                                if (i3 < arrayList.size()) {
                                    if (arrayList.get(i3) != arrayList2.get(i3)) {
                                        z = true;
                                    } else {
                                        i3++;
                                    }
                                }
                            }
                        }
                        if (z) {
                            ks0Var.e.C(arrayList2, true);
                        }
                        ks0Var.r = false;
                    }
                    hs0Var.setItemAnimator(null);
                    break;
                } else {
                    hs0Var.O0(false);
                    if (fh9Var != null) {
                        fh9Var.a.setPressed(true);
                        break;
                    }
                }
                break;
            case 2:
                ig1 ig1Var = (ig1) obj;
                if (i == 0) {
                    ig1Var.m0();
                } else {
                    ig1Var.b.O0(false);
                    fh9Var.a.setPressed(true);
                }
                if (fh9Var != null) {
                    fh9Var.a.setTag(R.id.dragging, i == 2 ? Boolean.TRUE : null);
                    break;
                }
                break;
            case 3:
                v82 v82Var = (v82) obj;
                uyb uybVar = v82Var.L;
                if (i != 0) {
                    uybVar.setItemAnimator(v82Var.M);
                    uybVar.O0(false);
                    fh9Var.a.setPressed(true);
                    gzb.h(eyb.b5, v82Var.c, fh9Var.a);
                    break;
                }
                break;
            case 4:
                tb2 tb2Var = (tb2) obj;
                ub2 ub2Var = tb2Var.j3;
                if (i == 0) {
                    ub2Var.M = false;
                    if (tb2Var.h3) {
                        TLRPC.Chat chat = ub2Var.Y;
                        ArrayList arrayList3 = ub2Var.O;
                        ArrayList arrayList4 = ub2Var.N;
                        if (chat != null) {
                            tb2Var.h3 = false;
                            TLRPC.TL_channels_reorderUsernames tL_channels_reorderUsernames = new TLRPC.TL_channels_reorderUsernames();
                            TLRPC.TL_inputChannel tL_inputChannel = new TLRPC.TL_inputChannel();
                            TLRPC.Chat chat2 = ub2Var.Y;
                            tL_inputChannel.channel_id = chat2.id;
                            tL_inputChannel.access_hash = chat2.access_hash;
                            tL_channels_reorderUsernames.channel = tL_inputChannel;
                            ArrayList<String> arrayList5 = new ArrayList<>();
                            for (int i4 = 0; i4 < arrayList4.size(); i4++) {
                                if (((TLRPC.TL_username) arrayList4.get(i4)).active) {
                                    arrayList5.add(((TLRPC.TL_username) arrayList4.get(i4)).username);
                                }
                            }
                            for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                                if (((TLRPC.TL_username) arrayList3.get(i5)).active) {
                                    arrayList5.add(((TLRPC.TL_username) arrayList3.get(i5)).username);
                                }
                            }
                            tL_channels_reorderUsernames.order = arrayList5;
                            ub2Var.getConnectionsManager().sendRequest(tL_channels_reorderUsernames, new eh2(b2));
                            ub2Var.Y.usernames.clear();
                            ub2Var.Y.usernames.addAll(arrayList4);
                            ub2Var.Y.usernames.addAll(arrayList3);
                            ub2Var.getMessagesController().b4(ub2Var.Y, true);
                            break;
                        }
                    }
                } else {
                    ub2Var.M = true;
                    tb2Var.O0(false);
                    fh9Var.a.setPressed(true);
                    break;
                }
                break;
            case 5:
                if (i != 0) {
                    ((rq8) obj).c.O0(false);
                    fh9Var.a.setPressed(true);
                    break;
                }
                break;
            case 6:
                if (i != 0) {
                    ((y4a) obj).b.O0(false);
                    fh9Var.a.setPressed(true);
                    break;
                }
                break;
            case 7:
                csa csaVar = (csa) obj;
                afa afaVar = csaVar.n;
                if (fh9Var != null && (upaVar = csaVar.s) != null) {
                    upaVar.i1(false);
                }
                if (i == 0) {
                    bm.r(afaVar);
                    bm.g3(afaVar, 300L);
                    break;
                }
                break;
            case 8:
                yjc yjcVar = (yjc) obj;
                if (fh9Var != null) {
                    yjcVar.i1(false);
                }
                if (i == 0) {
                    tjc tjcVar = yjcVar.h3;
                    if (tjcVar.M) {
                        tjcVar.F(tjcVar.L);
                    }
                    if (yjcVar.m3 != null) {
                        yjcVar.N1();
                        yjcVar.m3 = null;
                        break;
                    }
                } else {
                    yjcVar.O0(false);
                    if (fh9Var != null) {
                        View view = fh9Var.a;
                        view.setPressed(true);
                        if (view.getBackground() instanceof rp9) {
                            rp9 rp9Var = (rp9) view.getBackground();
                            if (!rp9Var.c) {
                                rp9Var.c = true;
                                rp9Var.invalidateSelf();
                            }
                        }
                        if (i == 2) {
                            yjcVar.m3 = fh9Var;
                            yjcVar.Q1(fh9Var);
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // w06
    public final void r(fh9 fh9Var) {
        byte b = this.e;
    }

    public final boolean u(int i) {
        rq8 rq8Var = (rq8) this.f;
        return !rq8Var.J || i - rq8Var.o0 >= rq8Var.y;
    }

    public final k2a v(fh9 fh9Var) {
        int b;
        ArrayList arrayList = ((csa) this.f).f;
        if (fh9Var == null || (b = fh9Var.b()) < 0 || b >= arrayList.size()) {
            return null;
        }
        return (k2a) arrayList.get(b);
    }

    private final void A(fh9 fh9Var) {
    }

    private final void B(fh9 fh9Var) {
    }

    private final void C(fh9 fh9Var) {
    }

    private final void D(fh9 fh9Var) {
    }

    private final void E(fh9 fh9Var) {
    }

    private final void F(fh9 fh9Var) {
    }

    private final void G(fh9 fh9Var) {
    }

    private final void H(fh9 fh9Var) {
    }

    private final void y(fh9 fh9Var) {
    }

    private final void z(fh9 fh9Var) {
    }

    private final void w(RecyclerView recyclerView, fh9 fh9Var, fh9 fh9Var2, int i, int i2, int i3) {
    }

    private final void x(RecyclerView recyclerView, fh9 fh9Var, fh9 fh9Var2, int i, int i2, int i3) {
    }
}
