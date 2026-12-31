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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class x32 extends mb9 {
    public yj4 H;
    public long I;
    public long J;
    public int K;
    public String M;
    public String N;
    public String O;
    public boolean W;
    public int X;
    public boolean Z;
    public final /* synthetic */ y32 b0;
    public final Context r;
    public s32 w;
    public ay1 x;
    public long y;
    public ArrayList s = new ArrayList();
    public final bj4 L = new bj4(0, 0);
    public final ArrayList P = new ArrayList();
    public final ArrayList Q = new ArrayList();
    public final ArrayList R = new ArrayList();
    public final SparseArray S = new SparseArray();
    public final ArrayList T = new ArrayList();
    public final HashMap U = new HashMap();
    public final ArrayList V = new ArrayList();
    public final ep Y = new ep((int[]) null);
    public final o1 a0 = new o1(this, 18);

    public x32(y32 y32Var, Context context) {
        this.b0 = y32Var;
        this.r = context;
    }

    @Override // za9
    public final String F(int i) {
        return null;
    }

    @Override // za9
    public final void G(rb9 rb9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override // mb9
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

    @Override // mb9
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

    @Override // mb9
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

    @Override // mb9
    public final int R() {
        ArrayList arrayList = this.T;
        if (arrayList.isEmpty()) {
            return 2;
        }
        return arrayList.size() + (!this.Z ? 1 : 0) + 2;
    }

    @Override // mb9
    public final View T(int i, View view) {
        wue wueVar = this.b0.c;
        qa5 qa5Var = (qa5) view;
        if (qa5Var == null) {
            qa5Var = new qa5(this.r, wueVar);
            qa5Var.setBackgroundColor(ave.u0(ave.Y6, wueVar) & (-218103809));
        }
        if (i == 0 || (i == 1 && this.s.isEmpty())) {
            qa5Var.setAlpha(0.0f);
            return qa5Var;
        }
        int i2 = i - 1;
        ArrayList arrayList = this.T;
        if (i2 < arrayList.size()) {
            qa5Var.setAlpha(1.0f);
            if (((ArrayList) this.U.get((String) arrayList.get(i2))) != null) {
                qa5Var.setText((i2 != 0 || this.s.isEmpty()) ? rf6.e0(((z77) r0.get(0)).k.date, false) : rf6.M0(2131749194, null));
            }
        }
        return view;
    }

    @Override // mb9
    public final void W(int i, int i2, rc9 rc9Var) {
        int i3 = i2;
        int i4 = rc9Var.f;
        View view = rc9Var.a;
        if (i4 == 2 || i4 == 3) {
            return;
        }
        HashMap hashMap = this.U;
        ArrayList arrayList = this.T;
        boolean z = false;
        if (i4 == 0) {
            int i5 = i - 1;
            if (((ArrayList) hashMap.get((String) arrayList.get(i5))) != null) {
                ((qa5) view).setText((i5 != 0 || this.s.isEmpty()) ? rf6.e0(((z77) r3.get(0)).k.date, false) : rf6.M0(2131749194, null));
                return;
            }
            return;
        }
        if (i4 == 1 || i4 == 4) {
            qia qiaVar = (qia) view;
            if (i == 0) {
                r32 r32Var = (r32) O(S(i3), Q(i3));
                int i6 = r32Var.a;
                if (i6 != 0) {
                    qiaVar.d(r32Var.b, r32Var.c, null, null, i6, false);
                } else {
                    qiaVar.d(r32Var.b, r32Var.c, r32Var.d.toUpperCase().substring(0, Math.min(r32Var.d.length(), 4)), r32Var.e, 0, false);
                }
                File file = r32Var.f;
                y32 y32Var = this.b0;
                if (file != null) {
                    qiaVar.b(y32Var.j0.containsKey(file.toString()), !y32Var.m0);
                    return;
                } else {
                    qiaVar.b(false, !y32Var.m0);
                    return;
                }
            }
            int i7 = i - 1;
            if (i7 != 0 || !this.s.isEmpty()) {
                i3--;
            }
            ArrayList arrayList2 = (ArrayList) hashMap.get((String) arrayList.get(i7));
            if (arrayList2 != null) {
                z77 z77Var = (z77) arrayList2.get(i3);
                boolean z2 = qiaVar.getMessage() != null && qiaVar.getMessage().j1() == z77Var.j1();
                if (i3 != arrayList2.size() - 1 || (i7 == arrayList.size() - 1 && this.W)) {
                    z = true;
                }
                qiaVar.c(z77Var, z);
                qiaVar.getViewTreeObserver().addOnPreDrawListener(new w32(this, qiaVar, z77Var, z2, (byte) 0));
            }
        }
    }

    public final void Y(String str, boolean z) {
        long j;
        y32 y32Var = this.b0;
        q32 q32Var = y32Var.P;
        m32 m32Var = y32Var.N;
        ay1 ay1Var = this.x;
        if (ay1Var != null) {
            pm.r(ay1Var);
            this.x = null;
        }
        if (TextUtils.isEmpty(str)) {
            if (!this.s.isEmpty()) {
                this.s.clear();
            }
            if (m32Var.getAdapter() != q32Var) {
                m32Var.setAdapter(q32Var);
            }
            f();
        } else {
            ay1 ay1Var2 = new ay1(this, str, (byte) 15);
            this.x = ay1Var2;
            pm.i3(ay1Var2, 300L);
        }
        if (y32Var.o0 || !q32Var.f.isEmpty()) {
            return;
        }
        int i = 0;
        long j2 = 0;
        long j3 = 0;
        long j4 = 0;
        while (true) {
            ArrayList arrayList = this.V;
            if (i >= arrayList.size()) {
                Z(j2, j3, j4, ak4.n3[2], str, z);
                return;
            }
            yj4 yj4Var = (yj4) arrayList.get(i);
            byte b = yj4Var.d;
            if (b == 4) {
                TLObject tLObject = yj4Var.f;
                if (tLObject instanceof s8d) {
                    j = ((s8d) tLObject).id;
                } else if (tLObject instanceof iqb) {
                    j = -((iqb) tLObject).id;
                }
                j2 = j;
            } else if (b == 6) {
                wj4 wj4Var = yj4Var.g;
                j3 = wj4Var.b;
                j4 = wj4Var.c;
            }
            i++;
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Runnable, s32] */
    public final void Z(final long j, final long j2, final long j3, yj4 yj4Var, final String str, boolean z) {
        y32 y32Var = this.b0;
        m32 m32Var = y32Var.N;
        l32 l32Var = y32Var.d0;
        Locale locale = Locale.ENGLISH;
        final String str2 = j + j2 + j3 + ((int) yj4Var.d) + str;
        String str3 = this.M;
        final boolean z2 = str3 != null && str3.equals(str2);
        boolean z3 = !z2 && z;
        this.H = yj4Var;
        this.y = j;
        this.I = j2;
        this.J = j3;
        s32 s32Var = this.w;
        if (s32Var != null) {
            pm.r(s32Var);
        }
        o1 o1Var = this.a0;
        pm.r(o1Var);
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
            l32Var.setVisibility(0);
            f();
            this.X++;
            if (m32Var.getPinnedHeader() != null) {
                m32Var.getPinnedHeader().setAlpha(0.0f);
            }
            arrayList2.clear();
            arrayList.clear();
        }
        this.W = true;
        f();
        if (!z2) {
            o1Var.run();
            l32Var.e(true, !z);
        }
        if (TextUtils.isEmpty(str)) {
            arrayList.clear();
            arrayList2.clear();
            a0(null, null, false);
            return;
        }
        final int i = 1 + this.X;
        this.X = i;
        final l5 a = l5.a(zhf.w0);
        ?? r0 = new Runnable() { // from class: s32
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                l5 l5Var;
                int i2;
                long j4;
                final ArrayList arrayList4;
                long j5;
                oee oeeVar;
                l5 l5Var2 = a;
                int i3 = l5Var2.a;
                final x32 x32Var = x32.this;
                ArrayList arrayList5 = x32Var.R;
                final long j6 = j;
                final String str4 = str;
                final long j7 = j2;
                long j8 = j3;
                final boolean z4 = z2;
                if (j6 != 0) {
                    lee leeVar = new lee();
                    leeVar.q = str4;
                    leeVar.limit = 20;
                    leeVar.filter = x32Var.H.e;
                    leeVar.peer = gg7.w1(i3).n1(j6);
                    if (j7 > 0) {
                        leeVar.min_date = (int) (j7 / 1000);
                    }
                    if (j8 > 0) {
                        leeVar.max_date = (int) (j8 / 1000);
                    }
                    if (z4 && str4.equals(x32Var.N) && !arrayList5.isEmpty()) {
                        leeVar.offset_id = ((z77) c50.g(1, arrayList5)).j1();
                    } else {
                        leeVar.offset_id = 0;
                    }
                    l5Var = l5Var2;
                    arrayList4 = null;
                    oeeVar = leeVar;
                } else {
                    if (TextUtils.isEmpty(str4)) {
                        l5Var = l5Var2;
                        i2 = 20;
                        j4 = j8;
                        arrayList4 = null;
                    } else {
                        ArrayList arrayList6 = new ArrayList();
                        j4 = j8;
                        l5Var = l5Var2;
                        i2 = 20;
                        wi7.c0(i3).R0(0, str4, arrayList6, new ArrayList(), new ArrayList(), null, -1);
                        arrayList4 = arrayList6;
                    }
                    oee oeeVar2 = new oee();
                    oeeVar2.limit = i2;
                    oeeVar2.q = str4;
                    oeeVar2.filter = x32Var.H.e;
                    if (j7 > 0) {
                        oeeVar2.min_date = (int) (j7 / 1000);
                    }
                    if (j4 > 0) {
                        oeeVar2.max_date = (int) (j4 / 1000);
                    }
                    if (z4 && str4.equals(x32Var.N) && !arrayList5.isEmpty()) {
                        z77 z77Var = (z77) c50.g(1, arrayList5);
                        oeeVar2.offset_id = z77Var.j1();
                        oeeVar2.offset_rate = x32Var.K;
                        bnc bncVar = z77Var.k.peer_id;
                        long j9 = bncVar.channel_id;
                        if (j9 == 0) {
                            j9 = bncVar.chat_id;
                            if (j9 == 0) {
                                j5 = bncVar.user_id;
                                oeeVar2.offset_peer = gg7.w1(i3).n1(j5);
                                oeeVar = oeeVar2;
                            }
                        }
                        j5 = -j9;
                        oeeVar2.offset_peer = gg7.w1(i3).n1(j5);
                        oeeVar = oeeVar2;
                    } else {
                        oeeVar2.offset_rate = 0;
                        oeeVar2.offset_id = 0;
                        oeeVar2.offset_peer = new p4c();
                        oeeVar = oeeVar2;
                    }
                }
                x32Var.N = str4;
                x32Var.M = str2;
                final ArrayList arrayList7 = new ArrayList();
                ak4.K1(x32Var.N, arrayList7);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                final int i4 = i;
                final l5 l5Var3 = l5Var;
                connectionsManager.sendRequest(oeeVar, new RequestDelegate() { // from class: t32
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(TLObject tLObject, jxb jxbVar) {
                        ArrayList arrayList8 = new ArrayList();
                        l5 l5Var4 = l5Var3;
                        String str5 = str4;
                        if (jxbVar == null) {
                            pnd pndVar = (pnd) tLObject;
                            int size = pndVar.messages.size();
                            for (int i5 = 0; i5 < size; i5++) {
                                z77 z77Var2 = new z77(l5Var4.a, pndVar.messages.get(i5), false, true);
                                z77Var2.a6(str5, true);
                                arrayList8.add(z77Var2);
                            }
                        }
                        pm.h3(new ah1(x32.this, i4, jxbVar, tLObject, l5Var4, z4, str5, arrayList8, j6, j7, arrayList4, arrayList7));
                    }
                });
            }
        };
        this.w = r0;
        pm.i3(r0, (!z2 || arrayList3.isEmpty()) ? 350L : 0L);
        y32Var.b0.setViewType(3);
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
        y32 y32Var = this.b0;
        ak4 ak4Var = y32Var.W;
        int i = 0;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        while (true) {
            ArrayList arrayList3 = this.V;
            if (i >= arrayList3.size()) {
                break;
            }
            if (((yj4) arrayList3.get(i)).a()) {
                z3 = true;
            } else if (((yj4) arrayList3.get(i)).d == 4) {
                z4 = true;
            } else if (((yj4) arrayList3.get(i)).d == 6) {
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
                ak4Var.M1(arrayList, arrayList2, false);
                z2 = true;
                if (!z2) {
                    ak4Var.M1(null, null, false);
                }
                ak4Var.setEnabled(z2);
                Object tag = ak4Var.getTag();
                if (z2) {
                    if (tag == null) {
                        return;
                    }
                } else if (tag != null) {
                    return;
                }
                ak4Var.setTag(z2 ? 1 : null);
                animatorSet = y32Var.a0;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                if (z2) {
                    ak4Var.setVisibility(0);
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                y32Var.a0 = animatorSet2;
                m32 m32Var = y32Var.N;
                Property property = View.TRANSLATION_Y;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(m32Var, (Property<m32, Float>) property, !z2 ? pm.M(44.0f) : 0.0f), ObjectAnimator.ofFloat(ak4Var, (Property<ak4, Float>) property, !z2 ? 0.0f : -pm.M(44.0f)), ObjectAnimator.ofFloat(y32Var.b0, (Property<zm4, Float>) property, !z2 ? pm.M(44.0f) : 0.0f), ObjectAnimator.ofFloat(y32Var.d0, (Property<l32, Float>) property, z2 ? pm.M(44.0f) : 0.0f));
                y32Var.a0.addListener(new hz0(this, (byte) 19));
                y32Var.a0.setInterpolator(t43.g);
                y32Var.a0.setDuration(180L);
                y32Var.a0.start();
            }
        }
        z2 = false;
        if (!z2) {
        }
        ak4Var.setEnabled(z2);
        Object tag2 = ak4Var.getTag();
        if (z2) {
        }
        ak4Var.setTag(z2 ? 1 : null);
        animatorSet = y32Var.a0;
        if (animatorSet != null) {
        }
        if (z2) {
        }
        AnimatorSet animatorSet22 = new AnimatorSet();
        y32Var.a0 = animatorSet22;
        m32 m32Var2 = y32Var.N;
        Property property2 = View.TRANSLATION_Y;
        animatorSet22.playTogether(ObjectAnimator.ofFloat(m32Var2, (Property<m32, Float>) property2, !z2 ? pm.M(44.0f) : 0.0f), ObjectAnimator.ofFloat(ak4Var, (Property<ak4, Float>) property2, !z2 ? 0.0f : -pm.M(44.0f)), ObjectAnimator.ofFloat(y32Var.b0, (Property<zm4, Float>) property2, !z2 ? pm.M(44.0f) : 0.0f), ObjectAnimator.ofFloat(y32Var.d0, (Property<l32, Float>) property2, z2 ? pm.M(44.0f) : 0.0f));
        y32Var.a0.addListener(new hz0(this, (byte) 19));
        y32Var.a0.setInterpolator(t43.g);
        y32Var.a0.setDuration(180L);
        y32Var.a0.start();
    }

    @Override // mb9, vb9
    public final void f() {
        X(false);
        this.b0.l0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        qa5 qa5Var;
        View view;
        wue wueVar = this.b0.c;
        Context context = this.r;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    zm4 zm4Var = new zm4(context, wueVar);
                    zm4Var.setViewType(3);
                    zm4Var.setIsSingleCell(true);
                    qa5Var = zm4Var;
                } else if (i != 4) {
                    view = new View(context);
                    view.setTag(-33024);
                    return zo6.j(view, view, -1, -2);
                }
            }
            qia qiaVar = new qia(i == 1 ? 1 : 2, wueVar, context);
            qiaVar.setDrawDownloadIcon(false);
            view = qiaVar;
            return zo6.j(view, view, -1, -2);
        }
        qa5Var = new qa5(context, wueVar);
        view = qa5Var;
        return zo6.j(view, view, -1, -2);
    }
}
