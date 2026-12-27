// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.util.Property;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class x62 extends kn9 {
    public dq4 H;
    public long I;
    public long J;
    public int K;
    public String M;
    public String N;
    public String O;
    public boolean W;
    public int X;
    public boolean Z;
    public final /* synthetic */ y62 b0;
    public final Context r;
    public s62 w;
    public u02 x;
    public long y;
    public ArrayList s = new ArrayList();
    public final fp4 L = new fp4(0, 0);
    public final ArrayList P = new ArrayList();
    public final ArrayList Q = new ArrayList();
    public final ArrayList R = new ArrayList();
    public final SparseArray S = new SparseArray();
    public final ArrayList T = new ArrayList();
    public final HashMap U = new HashMap();
    public final ArrayList V = new ArrayList();
    public final pp Y = new pp((int[]) null);
    public final o1 a0 = new o1(this, 17);

    public x62(y62 y62Var, Context context) {
        this.b0 = y62Var;
        this.r = context;
    }

    @Override // xm9
    public final String F(int i) {
        return null;
    }

    @Override // xm9
    public final void G(pn9 pn9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override // kn9
    public final int M(int i) {
        if (i == 0) {
            return this.s.size();
        }
        int i2 = i - 1;
        ArrayList arrayList = this.T;
        int i3 = 1;
        if (i2 >= arrayList.size()) {
            return 1;
        }
        ArrayList arrayList2 = (ArrayList) this.U.get(arrayList.get(i2));
        if (arrayList2 == null) {
            return 0;
        }
        int size = arrayList2.size();
        if (i2 == 0 && this.s.isEmpty()) {
            i3 = 0;
        }
        return size + i3;
    }

    @Override // kn9
    public final Object O(int i, int i2) {
        ArrayList arrayList;
        if (i == 0) {
            if (i2 < this.s.size()) {
                return this.s.get(i2);
            }
            return null;
        }
        int i3 = i - 1;
        ArrayList arrayList2 = this.T;
        if (i3 >= arrayList2.size() || (arrayList = (ArrayList) this.U.get(arrayList2.get(i3))) == null) {
            return null;
        }
        int i4 = i2 - ((i3 == 0 && this.s.isEmpty()) ? 0 : 1);
        if (i4 < 0 || i4 >= arrayList.size()) {
            return null;
        }
        return arrayList.get(i4);
    }

    @Override // kn9
    public final int P(int i, int i2) {
        if (i == 0) {
            return 1;
        }
        if (i == R() - 1) {
            return 3;
        }
        int i3 = i - 1;
        if (i3 < this.T.size()) {
            return (!(i3 == 0 && this.s.isEmpty()) && i2 == 0) ? 0 : 4;
        }
        return 2;
    }

    @Override // kn9
    public final int R() {
        ArrayList arrayList = this.T;
        if (arrayList.isEmpty()) {
            return 2;
        }
        return arrayList.size() + (!this.Z ? 1 : 0) + 2;
    }

    @Override // kn9
    public final View T(int i, View view) {
        bqd bqdVar = this.b0.c;
        kh5 kh5Var = (kh5) view;
        if (kh5Var == null) {
            kh5Var = new kh5(this.r, bqdVar);
            kh5Var.setBackgroundColor(fqd.u0(fqd.Y6, bqdVar) & (-218103809));
        }
        if (i == 0 || (i == 1 && this.s.isEmpty())) {
            kh5Var.setAlpha(0.0f);
            return kh5Var;
        }
        int i2 = i - 1;
        ArrayList arrayList = this.T;
        if (i2 < arrayList.size()) {
            kh5Var.setAlpha(1.0f);
            if (((ArrayList) this.U.get((String) arrayList.get(i2))) != null) {
                kh5Var.setText((i2 != 0 || this.s.isEmpty()) ? oo6.e0(((hh7) r0.get(0)).k.date, false) : oo6.M0(2131749194, null));
            }
        }
        return view;
    }

    @Override // kn9
    public final void W(int i, int i2, qo9 qo9Var) {
        int i3 = i2;
        int i4 = qo9Var.f;
        View view = qo9Var.a;
        if (i4 == 2 || i4 == 3) {
            return;
        }
        HashMap hashMap = this.U;
        ArrayList arrayList = this.T;
        boolean z = false;
        if (i4 == 0) {
            int i5 = i - 1;
            if (((ArrayList) hashMap.get((String) arrayList.get(i5))) != null) {
                ((kh5) view).setText((i5 != 0 || this.s.isEmpty()) ? oo6.e0(((hh7) r3.get(0)).k.date, false) : oo6.M0(2131749194, null));
                return;
            }
            return;
        }
        if (i4 == 1 || i4 == 4) {
            rwa rwaVar = (rwa) view;
            if (i == 0) {
                r62 r62Var = (r62) O(S(i3), Q(i3));
                int i6 = r62Var.a;
                if (i6 != 0) {
                    rwaVar.d(r62Var.b, r62Var.c, null, null, i6, false);
                } else {
                    rwaVar.d(r62Var.b, r62Var.c, r62Var.d.toUpperCase().substring(0, Math.min(r62Var.d.length(), 4)), r62Var.e, 0, false);
                }
                File file = r62Var.f;
                y62 y62Var = this.b0;
                if (file != null) {
                    rwaVar.b(y62Var.j0.containsKey(file.toString()), !y62Var.m0);
                    return;
                } else {
                    rwaVar.b(false, !y62Var.m0);
                    return;
                }
            }
            int i7 = i - 1;
            if (i7 != 0 || !this.s.isEmpty()) {
                i3--;
            }
            ArrayList arrayList2 = (ArrayList) hashMap.get((String) arrayList.get(i7));
            if (arrayList2 != null) {
                hh7 hh7Var = (hh7) arrayList2.get(i3);
                boolean z2 = rwaVar.getMessage() != null && rwaVar.getMessage().i1() == hh7Var.i1();
                if (i3 != arrayList2.size() - 1 || (i7 == arrayList.size() - 1 && this.W)) {
                    z = true;
                }
                rwaVar.c(hh7Var, z);
                rwaVar.getViewTreeObserver().addOnPreDrawListener(new w62(this, rwaVar, hh7Var, z2, (byte) 0));
            }
        }
    }

    public final void Y(String str, boolean z) {
        long j;
        y62 y62Var = this.b0;
        q62 q62Var = y62Var.P;
        m62 m62Var = y62Var.N;
        u02 u02Var = this.x;
        if (u02Var != null) {
            an.r(u02Var);
            this.x = null;
        }
        if (TextUtils.isEmpty(str)) {
            if (!this.s.isEmpty()) {
                this.s.clear();
            }
            if (m62Var.getAdapter() != q62Var) {
                m62Var.setAdapter(q62Var);
            }
            f();
        } else {
            u02 u02Var2 = new u02(this, str, (byte) 15);
            this.x = u02Var2;
            an.i3(u02Var2, 300L);
        }
        if (y62Var.o0 || !q62Var.f.isEmpty()) {
            return;
        }
        int i = 0;
        long j2 = 0;
        long j3 = 0;
        long j4 = 0;
        while (true) {
            ArrayList arrayList = this.V;
            if (i >= arrayList.size()) {
                Z(j2, j3, j4, fq4.n3[2], str, z);
                return;
            }
            dq4 dq4Var = (dq4) arrayList.get(i);
            byte b = dq4Var.d;
            if (b == 4) {
                TLObject tLObject = dq4Var.f;
                if (tLObject instanceof TLRPC.User) {
                    j = ((TLRPC.User) tLObject).id;
                } else if (tLObject instanceof TLRPC.Chat) {
                    j = -((TLRPC.Chat) tLObject).id;
                }
                j2 = j;
            } else if (b == 6) {
                bq4 bq4Var = dq4Var.g;
                j3 = bq4Var.b;
                j4 = bq4Var.c;
            }
            i++;
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Runnable, s62] */
    public final void Z(final long j, final long j2, final long j3, dq4 dq4Var, final String str, boolean z) {
        y62 y62Var = this.b0;
        m62 m62Var = y62Var.N;
        l62 l62Var = y62Var.d0;
        Locale locale = Locale.ENGLISH;
        final String str2 = j + j2 + j3 + ((int) dq4Var.d) + str;
        String str3 = this.M;
        final boolean z2 = str3 != null && str3.equals(str2);
        boolean z3 = !z2 && z;
        this.H = dq4Var;
        this.y = j;
        this.I = j2;
        this.J = j3;
        s62 s62Var = this.w;
        if (s62Var != null) {
            an.r(s62Var);
        }
        o1 o1Var = this.a0;
        an.r(o1Var);
        if (z2 && z) {
            return;
        }
        ArrayList arrayList = this.Q;
        ArrayList arrayList2 = this.P;
        ArrayList arrayList3 = this.R;
        if (z3) {
            arrayList3.clear();
            this.T.clear();
            this.U.clear();
            this.W = true;
            l62Var.setVisibility(0);
            f();
            this.X++;
            if (m62Var.getPinnedHeader() != null) {
                m62Var.getPinnedHeader().setAlpha(0.0f);
            }
            arrayList2.clear();
            arrayList.clear();
        }
        this.W = true;
        f();
        if (!z2) {
            o1Var.run();
            l62Var.e(true, !z);
        }
        if (TextUtils.isEmpty(str)) {
            arrayList.clear();
            arrayList2.clear();
            a0(null, null, false);
            return;
        }
        final int i = 1 + this.X;
        this.X = i;
        final k5 a = k5.a(aee.w0);
        ?? r0 = new Runnable() { // from class: s62
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                k5 k5Var;
                int i2;
                long j4;
                final ArrayList arrayList4;
                long j5;
                i9d i9dVar;
                k5 k5Var2 = a;
                int i3 = k5Var2.a;
                final x62 x62Var = x62.this;
                ArrayList arrayList5 = x62Var.R;
                final long j6 = j;
                final String str4 = str;
                final long j7 = j2;
                long j8 = j3;
                final boolean z4 = z2;
                if (j6 != 0) {
                    f9d f9dVar = new f9d();
                    f9dVar.q = str4;
                    f9dVar.limit = 20;
                    f9dVar.filter = x62Var.H.e;
                    f9dVar.peer = wp7.w1(i3).n1(j6);
                    if (j7 > 0) {
                        f9dVar.min_date = (int) (j7 / 1000);
                    }
                    if (j8 > 0) {
                        f9dVar.max_date = (int) (j8 / 1000);
                    }
                    if (z4 && str4.equals(x62Var.N) && !arrayList5.isEmpty()) {
                        f9dVar.offset_id = ((hh7) w50.g(1, arrayList5)).i1();
                    } else {
                        f9dVar.offset_id = 0;
                    }
                    k5Var = k5Var2;
                    arrayList4 = null;
                    i9dVar = f9dVar;
                } else {
                    if (TextUtils.isEmpty(str4)) {
                        k5Var = k5Var2;
                        i2 = 20;
                        j4 = j8;
                        arrayList4 = null;
                    } else {
                        ArrayList arrayList6 = new ArrayList();
                        j4 = j8;
                        k5Var = k5Var2;
                        i2 = 20;
                        ms7.b0(i3).Q0(0, str4, arrayList6, new ArrayList(), new ArrayList(), null, -1);
                        arrayList4 = arrayList6;
                    }
                    i9d i9dVar2 = new i9d();
                    i9dVar2.limit = i2;
                    i9dVar2.q = str4;
                    i9dVar2.filter = x62Var.H.e;
                    if (j7 > 0) {
                        i9dVar2.min_date = (int) (j7 / 1000);
                    }
                    if (j4 > 0) {
                        i9dVar2.max_date = (int) (j4 / 1000);
                    }
                    if (z4 && str4.equals(x62Var.N) && !arrayList5.isEmpty()) {
                        hh7 hh7Var = (hh7) w50.g(1, arrayList5);
                        i9dVar2.offset_id = hh7Var.i1();
                        i9dVar2.offset_rate = x62Var.K;
                        TLRPC.Peer peer = hh7Var.k.peer_id;
                        long j9 = peer.channel_id;
                        if (j9 == 0) {
                            j9 = peer.chat_id;
                            if (j9 == 0) {
                                j5 = peer.user_id;
                                i9dVar2.offset_peer = wp7.w1(i3).n1(j5);
                                i9dVar = i9dVar2;
                            }
                        }
                        j5 = -j9;
                        i9dVar2.offset_peer = wp7.w1(i3).n1(j5);
                        i9dVar = i9dVar2;
                    } else {
                        i9dVar2.offset_rate = 0;
                        i9dVar2.offset_id = 0;
                        i9dVar2.offset_peer = new TLRPC.TL_inputPeerEmpty();
                        i9dVar = i9dVar2;
                    }
                }
                x62Var.N = str4;
                x62Var.M = str2;
                final ArrayList arrayList7 = new ArrayList();
                fq4.K1(x62Var.N, arrayList7);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                final int i4 = i;
                final k5 k5Var3 = k5Var;
                connectionsManager.sendRequest(i9dVar, new RequestDelegate() { // from class: t62
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        ArrayList arrayList8 = new ArrayList();
                        k5 k5Var4 = k5Var3;
                        String str5 = str4;
                        if (tL_error == null) {
                            TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                            int size = messages_messages.messages.size();
                            for (int i5 = 0; i5 < size; i5++) {
                                hh7 hh7Var2 = new hh7(k5Var4.a, messages_messages.messages.get(i5), false, true);
                                hh7Var2.Y5(str5, true);
                                arrayList8.add(hh7Var2);
                            }
                        }
                        an.h3(new aj1(x62.this, i4, tL_error, tLObject, k5Var4, z4, str5, arrayList8, j6, j7, arrayList4, arrayList7));
                    }
                });
            }
        };
        this.w = r0;
        an.i3(r0, (!z2 || arrayList3.isEmpty()) ? 350L : 0L);
        y62Var.b0.setViewType(3);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a0(ArrayList arrayList, ArrayList arrayList2, boolean z) {
        boolean z2;
        AnimatorSet animatorSet;
        y62 y62Var = this.b0;
        fq4 fq4Var = y62Var.W;
        int i = 0;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        while (true) {
            ArrayList arrayList3 = this.V;
            if (i >= arrayList3.size()) {
                break;
            }
            if (((dq4) arrayList3.get(i)).a()) {
                z3 = true;
            } else if (((dq4) arrayList3.get(i)).d == 4) {
                z4 = true;
            } else if (((dq4) arrayList3.get(i)).d == 6) {
                z5 = true;
            }
            i++;
        }
        boolean z6 = ((arrayList == null || arrayList.isEmpty()) && (arrayList2 == null || arrayList2.isEmpty())) ? false : true;
        if ((z3 || z6 || !z) && z6) {
            if (arrayList == null || arrayList.isEmpty() || z4) {
                arrayList = null;
            }
            if (arrayList2 == null || arrayList2.isEmpty() || z5) {
                arrayList2 = null;
            }
            if (arrayList != null || arrayList2 != null) {
                fq4Var.M1(arrayList, arrayList2, false);
                z2 = true;
                if (!z2) {
                    fq4Var.M1(null, null, false);
                }
                fq4Var.setEnabled(z2);
                Object tag = fq4Var.getTag();
                if (z2) {
                    if (tag == null) {
                        return;
                    }
                } else if (tag != null) {
                    return;
                }
                fq4Var.setTag(z2 ? 1 : null);
                animatorSet = y62Var.a0;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                if (z2) {
                    fq4Var.setVisibility(0);
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                y62Var.a0 = animatorSet2;
                m62 m62Var = y62Var.N;
                Property property = View.TRANSLATION_Y;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(m62Var, (Property<m62, Float>) property, !z2 ? an.M(44.0f) : 0.0f), ObjectAnimator.ofFloat(fq4Var, (Property<fq4, Float>) property, !z2 ? 0.0f : -an.M(44.0f)), ObjectAnimator.ofFloat(y62Var.b0, (Property<ht4, Float>) property, !z2 ? an.M(44.0f) : 0.0f), ObjectAnimator.ofFloat(y62Var.d0, (Property<l62, Float>) property, z2 ? an.M(44.0f) : 0.0f));
                y62Var.a0.addListener(new k01(this, (byte) 20));
                y62Var.a0.setInterpolator(c93.g);
                y62Var.a0.setDuration(180L);
                y62Var.a0.start();
            }
        }
        z2 = false;
        if (!z2) {
        }
        fq4Var.setEnabled(z2);
        Object tag2 = fq4Var.getTag();
        if (z2) {
        }
        fq4Var.setTag(z2 ? 1 : null);
        animatorSet = y62Var.a0;
        if (animatorSet != null) {
        }
        if (z2) {
        }
        AnimatorSet animatorSet22 = new AnimatorSet();
        y62Var.a0 = animatorSet22;
        m62 m62Var2 = y62Var.N;
        Property property2 = View.TRANSLATION_Y;
        animatorSet22.playTogether(ObjectAnimator.ofFloat(m62Var2, (Property<m62, Float>) property2, !z2 ? an.M(44.0f) : 0.0f), ObjectAnimator.ofFloat(fq4Var, (Property<fq4, Float>) property2, !z2 ? 0.0f : -an.M(44.0f)), ObjectAnimator.ofFloat(y62Var.b0, (Property<ht4, Float>) property2, !z2 ? an.M(44.0f) : 0.0f), ObjectAnimator.ofFloat(y62Var.d0, (Property<l62, Float>) property2, z2 ? an.M(44.0f) : 0.0f));
        y62Var.a0.addListener(new k01(this, (byte) 20));
        y62Var.a0.setInterpolator(c93.g);
        y62Var.a0.setDuration(180L);
        y62Var.a0.start();
    }

    @Override // kn9, un9
    public final void f() {
        X(false);
        this.b0.m0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        kh5 kh5Var;
        View view;
        bqd bqdVar = this.b0.c;
        Context context = this.r;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ht4 ht4Var = new ht4(context, bqdVar);
                    ht4Var.setViewType(3);
                    ht4Var.setIsSingleCell(true);
                    kh5Var = ht4Var;
                } else if (i != 4) {
                    view = new View(context);
                    view.setTag(-33024);
                    return cz6.h(view, view, -1, -2);
                }
            }
            rwa rwaVar = new rwa(i == 1 ? 1 : 2, bqdVar, context);
            rwaVar.setDrawDownloadIcon(false);
            view = rwaVar;
            return cz6.h(view, view, -1, -2);
        }
        kh5Var = new kh5(context, bqdVar);
        view = kh5Var;
        return cz6.h(view, view, -1, -2);
    }
}
