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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class y32 extends ma9 {
    public ti4 E;
    public long F;
    public long G;
    public int H;
    public String J;
    public String K;
    public String L;
    public boolean T;
    public int U;
    public boolean W;
    public final /* synthetic */ z32 Y;
    public final Context r;
    public t32 w;
    public gy1 x;
    public long y;
    public ArrayList s = new ArrayList();
    public final th4 I = new th4(0, 0);
    public final ArrayList M = new ArrayList();
    public final ArrayList N = new ArrayList();
    public final ArrayList O = new ArrayList();
    public final SparseArray P = new SparseArray();
    public final ArrayList Q = new ArrayList();
    public final HashMap R = new HashMap();
    public final ArrayList S = new ArrayList();
    public final pn V = new pn((int[]) null);
    public final p1 X = new p1(this, 15);

    public y32(z32 z32Var, Context context) {
        this.Y = z32Var;
        this.r = context;
    }

    @Override // z99
    public final String F(int i) {
        return null;
    }

    @Override // z99
    public final void G(ra9 ra9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override // ma9
    public final int M(int i) {
        if (i == 0) {
            return this.s.size();
        }
        int i2 = i - 1;
        ArrayList arrayList = this.Q;
        int i3 = 1;
        if (i2 >= arrayList.size()) {
            return 1;
        }
        ArrayList arrayList2 = (ArrayList) this.R.get(arrayList.get(i2));
        if (arrayList2 == null) {
            return 0;
        }
        int size = arrayList2.size();
        if (i2 == 0 && this.s.isEmpty()) {
            i3 = 0;
        }
        return size + i3;
    }

    @Override // ma9
    public final Object O(int i, int i2) {
        ArrayList arrayList;
        if (i == 0) {
            if (i2 < this.s.size()) {
                return this.s.get(i2);
            }
            return null;
        }
        int i3 = i - 1;
        ArrayList arrayList2 = this.Q;
        if (i3 >= arrayList2.size() || (arrayList = (ArrayList) this.R.get(arrayList2.get(i3))) == null) {
            return null;
        }
        int i4 = i2 - ((i3 == 0 && this.s.isEmpty()) ? 0 : 1);
        if (i4 < 0 || i4 >= arrayList.size()) {
            return null;
        }
        return arrayList.get(i4);
    }

    @Override // ma9
    public final int P(int i, int i2) {
        if (i == 0) {
            return 1;
        }
        if (i == R() - 1) {
            return 3;
        }
        int i3 = i - 1;
        if (i3 < this.Q.size()) {
            return (!(i3 == 0 && this.s.isEmpty()) && i2 == 0) ? 0 : 4;
        }
        return 2;
    }

    @Override // ma9
    public final int R() {
        ArrayList arrayList = this.Q;
        if (arrayList.isEmpty()) {
            return 2;
        }
        return arrayList.size() + (!this.W ? 1 : 0) + 2;
    }

    @Override // ma9
    public final View T(int i, View view) {
        trb trbVar = this.Y.a;
        p75 p75Var = (p75) view;
        if (p75Var == null) {
            p75Var = new p75(this.r, trbVar);
            p75Var.setBackgroundColor(xrb.v0(xrb.e7, trbVar) & (-218103809));
        }
        if (i == 0 || (i == 1 && this.s.isEmpty())) {
            p75Var.setAlpha(0.0f);
            return p75Var;
        }
        int i2 = i - 1;
        ArrayList arrayList = this.Q;
        if (i2 < arrayList.size()) {
            p75Var.setAlpha(1.0f);
            if (((ArrayList) this.R.get((String) arrayList.get(i2))) != null) {
                p75Var.setText((i2 != 0 || this.s.isEmpty()) ? xd6.e0(((a77) r0.get(0)).k.date, false) : xd6.M0(2131749298, null));
            }
        }
        return view;
    }

    @Override // ma9
    public final void W(int i, int i2, ub9 ub9Var) {
        int i3 = i2;
        int i4 = ub9Var.f;
        View view = ub9Var.a;
        if (i4 == 2 || i4 == 3) {
            return;
        }
        HashMap hashMap = this.R;
        ArrayList arrayList = this.Q;
        boolean z = false;
        if (i4 == 0) {
            int i5 = i - 1;
            if (((ArrayList) hashMap.get((String) arrayList.get(i5))) != null) {
                ((p75) view).setText((i5 != 0 || this.s.isEmpty()) ? xd6.e0(((a77) r3.get(0)).k.date, false) : xd6.M0(2131749298, null));
                return;
            }
            return;
        }
        if (i4 == 1 || i4 == 4) {
            sia siaVar = (sia) view;
            if (i == 0) {
                s32 s32Var = (s32) O(S(i3), Q(i3));
                int i6 = s32Var.a;
                if (i6 != 0) {
                    siaVar.d(s32Var.b, s32Var.c, null, null, i6, false);
                } else {
                    siaVar.d(s32Var.b, s32Var.c, s32Var.d.toUpperCase().substring(0, Math.min(s32Var.d.length(), 4)), s32Var.e, 0, false);
                }
                File file = s32Var.f;
                z32 z32Var = this.Y;
                if (file != null) {
                    siaVar.b(z32Var.S.containsKey(file.toString()), !z32Var.V);
                    return;
                } else {
                    siaVar.b(false, !z32Var.V);
                    return;
                }
            }
            int i7 = i - 1;
            if (i7 != 0 || !this.s.isEmpty()) {
                i3--;
            }
            ArrayList arrayList2 = (ArrayList) hashMap.get((String) arrayList.get(i7));
            if (arrayList2 != null) {
                a77 a77Var = (a77) arrayList2.get(i3);
                boolean z2 = siaVar.getMessage() != null && siaVar.getMessage().e1() == a77Var.e1();
                if (i3 != arrayList2.size() - 1 || (i7 == arrayList.size() - 1 && this.T)) {
                    z = true;
                }
                siaVar.c(a77Var, z);
                siaVar.getViewTreeObserver().addOnPreDrawListener(new x32(this, siaVar, a77Var, z2, (byte) 0));
            }
        }
    }

    public final void Y(String str, boolean z) {
        long j;
        z32 z32Var = this.Y;
        r32 r32Var = z32Var.w;
        n32 n32Var = z32Var.r;
        gy1 gy1Var = this.x;
        if (gy1Var != null) {
            hl.r(gy1Var);
            this.x = null;
        }
        if (TextUtils.isEmpty(str)) {
            if (!this.s.isEmpty()) {
                this.s.clear();
            }
            if (n32Var.getAdapter() != r32Var) {
                n32Var.setAdapter(r32Var);
            }
            f();
        } else {
            gy1 gy1Var2 = new gy1(this, str, (byte) 14);
            this.x = gy1Var2;
            hl.e3(gy1Var2, 300L);
        }
        if (z32Var.a0 || !r32Var.f.isEmpty()) {
            return;
        }
        int i = 0;
        long j2 = 0;
        long j3 = 0;
        long j4 = 0;
        while (true) {
            ArrayList arrayList = this.S;
            if (i >= arrayList.size()) {
                Z(j2, j3, j4, vi4.k3[2], str, z);
                return;
            }
            ti4 ti4Var = (ti4) arrayList.get(i);
            byte b = ti4Var.d;
            if (b == 4) {
                TLObject tLObject = ti4Var.f;
                if (tLObject instanceof TLRPC.User) {
                    j = ((TLRPC.User) tLObject).id;
                } else if (tLObject instanceof TLRPC.Chat) {
                    j = -((TLRPC.Chat) tLObject).id;
                }
                j2 = j;
            } else if (b == 6) {
                ri4 ri4Var = ti4Var.g;
                j3 = ri4Var.b;
                j4 = ri4Var.c;
            }
            i++;
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Runnable, t32] */
    public final void Z(final long j, final long j2, final long j3, ti4 ti4Var, final String str, boolean z) {
        z32 z32Var = this.Y;
        n32 n32Var = z32Var.r;
        m32 m32Var = z32Var.M;
        Locale locale = Locale.ENGLISH;
        final String str2 = j + j2 + j3 + ((int) ti4Var.d) + str;
        String str3 = this.J;
        final boolean z2 = str3 != null && str3.equals(str2);
        boolean z3 = !z2 && z;
        this.E = ti4Var;
        this.y = j;
        this.F = j2;
        this.G = j3;
        t32 t32Var = this.w;
        if (t32Var != null) {
            hl.r(t32Var);
        }
        p1 p1Var = this.X;
        hl.r(p1Var);
        if (z2 && z) {
            return;
        }
        ArrayList arrayList = this.N;
        ArrayList arrayList2 = this.M;
        ArrayList arrayList3 = this.O;
        if (z3) {
            arrayList3.clear();
            this.Q.clear();
            this.R.clear();
            this.T = true;
            m32Var.setVisibility(0);
            f();
            this.U++;
            if (n32Var.getPinnedHeader() != null) {
                n32Var.getPinnedHeader().setAlpha(0.0f);
            }
            arrayList2.clear();
            arrayList.clear();
        }
        this.T = true;
        f();
        if (!z2) {
            p1Var.run();
            m32Var.e(true, !z);
        }
        if (TextUtils.isEmpty(str)) {
            arrayList.clear();
            arrayList2.clear();
            a0(null, null, false);
            return;
        }
        final int i = 1 + this.U;
        this.U = i;
        final k5 a = k5.a(wec.t0);
        ?? r0 = new Runnable() { // from class: t32
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                k5 k5Var;
                int i2;
                long j4;
                final ArrayList arrayList4;
                long j5;
                TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal;
                k5 k5Var2 = a;
                int i3 = k5Var2.a;
                final y32 y32Var = y32.this;
                ArrayList arrayList5 = y32Var.O;
                final long j6 = j;
                final String str4 = str;
                final long j7 = j2;
                long j8 = j3;
                final boolean z4 = z2;
                if (j6 != 0) {
                    TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
                    tL_messages_search.q = str4;
                    tL_messages_search.limit = 20;
                    tL_messages_search.filter = y32Var.E.e;
                    tL_messages_search.peer = ef7.s1(i3).j1(j6);
                    if (j7 > 0) {
                        tL_messages_search.min_date = (int) (j7 / 1000);
                    }
                    if (j8 > 0) {
                        tL_messages_search.max_date = (int) (j8 / 1000);
                    }
                    if (z4 && str4.equals(y32Var.K) && !arrayList5.isEmpty()) {
                        tL_messages_search.offset_id = ((a77) b00.g(1, arrayList5)).e1();
                    } else {
                        tL_messages_search.offset_id = 0;
                    }
                    k5Var = k5Var2;
                    arrayList4 = null;
                    tL_messages_searchGlobal = tL_messages_search;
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
                        uh7.a0(i3).M0(0, str4, arrayList6, new ArrayList(), new ArrayList(), null, -1);
                        arrayList4 = arrayList6;
                    }
                    TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal2 = new TLRPC.TL_messages_searchGlobal();
                    tL_messages_searchGlobal2.limit = i2;
                    tL_messages_searchGlobal2.q = str4;
                    tL_messages_searchGlobal2.filter = y32Var.E.e;
                    if (j7 > 0) {
                        tL_messages_searchGlobal2.min_date = (int) (j7 / 1000);
                    }
                    if (j4 > 0) {
                        tL_messages_searchGlobal2.max_date = (int) (j4 / 1000);
                    }
                    if (z4 && str4.equals(y32Var.K) && !arrayList5.isEmpty()) {
                        a77 a77Var = (a77) b00.g(1, arrayList5);
                        tL_messages_searchGlobal2.offset_id = a77Var.e1();
                        tL_messages_searchGlobal2.offset_rate = y32Var.H;
                        TLRPC.Peer peer = a77Var.k.peer_id;
                        long j9 = peer.channel_id;
                        if (j9 == 0) {
                            j9 = peer.chat_id;
                            if (j9 == 0) {
                                j5 = peer.user_id;
                                tL_messages_searchGlobal2.offset_peer = ef7.s1(i3).j1(j5);
                                tL_messages_searchGlobal = tL_messages_searchGlobal2;
                            }
                        }
                        j5 = -j9;
                        tL_messages_searchGlobal2.offset_peer = ef7.s1(i3).j1(j5);
                        tL_messages_searchGlobal = tL_messages_searchGlobal2;
                    } else {
                        tL_messages_searchGlobal2.offset_rate = 0;
                        tL_messages_searchGlobal2.offset_id = 0;
                        tL_messages_searchGlobal2.offset_peer = new TLRPC.TL_inputPeerEmpty();
                        tL_messages_searchGlobal = tL_messages_searchGlobal2;
                    }
                }
                y32Var.K = str4;
                y32Var.J = str2;
                final ArrayList arrayList7 = new ArrayList();
                vi4.E1(y32Var.K, arrayList7);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                final int i4 = i;
                final k5 k5Var3 = k5Var;
                connectionsManager.sendRequest(tL_messages_searchGlobal, new RequestDelegate() { // from class: u32
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        ArrayList arrayList8 = new ArrayList();
                        k5 k5Var4 = k5Var3;
                        String str5 = str4;
                        if (tL_error == null) {
                            TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                            int size = messages_messages.messages.size();
                            for (int i5 = 0; i5 < size; i5++) {
                                a77 a77Var2 = new a77(k5Var4.a, messages_messages.messages.get(i5), false, true);
                                a77Var2.J5(str5, true);
                                arrayList8.add(a77Var2);
                            }
                        }
                        hl.d3(new gg1(y32.this, i4, tL_error, tLObject, k5Var4, z4, str5, arrayList8, j6, j7, arrayList4, arrayList7));
                    }
                });
            }
        };
        this.w = r0;
        hl.e3(r0, (!z2 || arrayList3.isEmpty()) ? 350L : 0L);
        z32Var.K.setViewType(3);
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
        z32 z32Var = this.Y;
        vi4 vi4Var = z32Var.I;
        int i = 0;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        while (true) {
            ArrayList arrayList3 = this.S;
            if (i >= arrayList3.size()) {
                break;
            }
            if (((ti4) arrayList3.get(i)).a()) {
                z3 = true;
            } else if (((ti4) arrayList3.get(i)).d == 4) {
                z4 = true;
            } else if (((ti4) arrayList3.get(i)).d == 6) {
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
                vi4Var.G1(arrayList, arrayList2, false);
                z2 = true;
                if (!z2) {
                    vi4Var.G1(null, null, false);
                }
                vi4Var.setEnabled(z2);
                Object tag = vi4Var.getTag();
                if (z2) {
                    if (tag == null) {
                        return;
                    }
                } else if (tag != null) {
                    return;
                }
                vi4Var.setTag(z2 ? 1 : null);
                animatorSet = z32Var.J;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                if (z2) {
                    vi4Var.setVisibility(0);
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                z32Var.J = animatorSet2;
                n32 n32Var = z32Var.r;
                Property property = View.TRANSLATION_Y;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(n32Var, (Property<n32, Float>) property, !z2 ? hl.M(44.0f) : 0.0f), ObjectAnimator.ofFloat(vi4Var, (Property<vi4, Float>) property, !z2 ? 0.0f : -hl.M(44.0f)), ObjectAnimator.ofFloat(z32Var.K, (Property<ul4, Float>) property, !z2 ? hl.M(44.0f) : 0.0f), ObjectAnimator.ofFloat(z32Var.M, (Property<m32, Float>) property, z2 ? hl.M(44.0f) : 0.0f));
                z32Var.J.addListener(new lb1((Object) this, (byte) 16));
                z32Var.J.setInterpolator(v43.g);
                z32Var.J.setDuration(180L);
                z32Var.J.start();
            }
        }
        z2 = false;
        if (!z2) {
        }
        vi4Var.setEnabled(z2);
        Object tag2 = vi4Var.getTag();
        if (z2) {
        }
        vi4Var.setTag(z2 ? 1 : null);
        animatorSet = z32Var.J;
        if (animatorSet != null) {
        }
        if (z2) {
        }
        AnimatorSet animatorSet22 = new AnimatorSet();
        z32Var.J = animatorSet22;
        n32 n32Var2 = z32Var.r;
        Property property2 = View.TRANSLATION_Y;
        animatorSet22.playTogether(ObjectAnimator.ofFloat(n32Var2, (Property<n32, Float>) property2, !z2 ? hl.M(44.0f) : 0.0f), ObjectAnimator.ofFloat(vi4Var, (Property<vi4, Float>) property2, !z2 ? 0.0f : -hl.M(44.0f)), ObjectAnimator.ofFloat(z32Var.K, (Property<ul4, Float>) property2, !z2 ? hl.M(44.0f) : 0.0f), ObjectAnimator.ofFloat(z32Var.M, (Property<m32, Float>) property2, z2 ? hl.M(44.0f) : 0.0f));
        z32Var.J.addListener(new lb1((Object) this, (byte) 16));
        z32Var.J.setInterpolator(v43.g);
        z32Var.J.setDuration(180L);
        z32Var.J.start();
    }

    @Override // ma9, xa9
    public final void f() {
        X(false);
        this.Y.Y();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        p75 p75Var;
        View view;
        trb trbVar = this.Y.a;
        Context context = this.r;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ul4 ul4Var = new ul4(context, trbVar);
                    ul4Var.setViewType(3);
                    ul4Var.setIsSingleCell(true);
                    p75Var = ul4Var;
                } else if (i != 4) {
                    view = new View(context);
                    view.setTag(-33024);
                    return uv6.h(view, view, -1, -2);
                }
            }
            sia siaVar = new sia(i == 1 ? 1 : 2, trbVar, context);
            siaVar.setDrawDownloadIcon(false);
            view = siaVar;
            return uv6.h(view, view, -1, -2);
        }
        p75Var = new p75(context, trbVar);
        view = p75Var;
        return uv6.h(view, view, -1, -2);
    }
}
