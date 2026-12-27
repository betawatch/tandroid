// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class yv1 extends sm9 {
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public boolean P;
    public final ArrayList Q;
    public boolean R;
    public boolean S;
    public final ArrayList T;
    public final /* synthetic */ qx1 U;
    public final Context h;
    public final boolean n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public yv1(qx1 qx1Var, Context context) {
        this.U = qx1Var;
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.s = -5;
        this.w = -5;
        this.x = -5;
        this.y = -5;
        this.H = -5;
        this.I = -5;
        this.J = -5;
        this.K = -5;
        this.L = -5;
        this.M = -5;
        this.Q = new ArrayList();
        this.T = new ArrayList();
        this.h = context;
        TLRPC.User user = qx1Var.f;
        this.n = user != null && user.bot;
        C(true);
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        return false;
    }

    public final void F(boolean z) {
        qx1 qx1Var = this.U;
        if (nee.w(qx1Var.f)) {
            if (z) {
                qx1Var.Dd = true;
            }
            if (this.M < 0 || I()) {
                return;
            }
            super.s(this.M);
            N();
        }
    }

    public final ArrayList G() {
        return this.P ? this.Q : this.R ? this.T : this.U.R6;
    }

    public final void H(hh7 hh7Var) {
        qx1 qx1Var = this.U;
        int childCount = qx1Var.E0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = qx1Var.E0.getChildAt(i);
            if (childAt instanceof vf2) {
                vf2 vf2Var = (vf2) childAt;
                if (vf2Var.getMessageObject() == hh7Var) {
                    vf2Var.invalidate();
                    return;
                }
            }
        }
    }

    public final boolean I() {
        qx1 qx1Var = this.U;
        return nee.x(qx1Var.f) && qx1Var.c() == 0 && !qx1Var.Dd && qx1Var.k4 == 0;
    }

    public final void J(boolean z) {
        boolean z2;
        boolean z3;
        qx1 qx1Var = this.U;
        ArrayList arrayList = qx1Var.R6;
        if (z31.a) {
            lk4.b("notify data set changed fragmentOpened=" + qx1Var.l6);
        }
        if (z && qx1Var.l6) {
            zn9 itemAnimator = qx1Var.E0.getItemAnimator();
            qt1 qt1Var = qx1Var.F0;
            if (itemAnimator != qt1Var) {
                qx1Var.E0.setItemAnimator(qt1Var);
            }
        } else {
            qx1Var.E0.setItemAnimator(null);
        }
        N();
        try {
            super.f();
        } catch (Exception e) {
            lk4.g(e, true);
        }
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                break;
            }
            hh7 hh7Var = (hh7) arrayList.get(size);
            if (hh7Var.l0) {
                size--;
            } else {
                TLRPC.Message message = hh7Var.k;
                if (message != null) {
                    TLRPC.MessageAction messageAction = message.action;
                    if ((messageAction instanceof TLRPC.TL_messageActionTopicCreate) || (messageAction instanceof TLRPC.TL_messageActionChannelCreate)) {
                        z2 = true;
                    }
                }
            }
        }
        z2 = false;
        boolean[] zArr = qx1Var.Z6;
        if ((zArr[0] && (qx1Var.i7 == 0 || zArr[1])) || z2) {
            z3 = ((e) qx1Var).fragmentBeginToShow;
            qx1Var.e5(z3);
        }
    }

    public final void K(int i, boolean z) {
        boolean z2;
        hh7 messageObject;
        if (z31.a) {
            StringBuilder sb = new StringBuilder("notify item removed ");
            sb.append(i);
            dd9.r(z ? " with thanos effect" : "", sb);
        }
        qx1 qx1Var = this.U;
        z2 = ((e) qx1Var).fragmentBeginToShow;
        ot1 ot1Var = qx1Var.E0;
        if (z2) {
            zn9 itemAnimator = ot1Var.getItemAnimator();
            qt1 qt1Var = qx1Var.F0;
            if (itemAnimator != qt1Var) {
                qx1Var.E0.setItemAnimator(qt1Var);
            }
        } else {
            ot1Var.setItemAnimator(null);
        }
        if (z && qx1Var.F0 != null) {
            zn9 itemAnimator2 = qx1Var.E0.getItemAnimator();
            qt1 qt1Var2 = qx1Var.F0;
            if (itemAnimator2 == qt1Var2) {
                qo9 N = qx1Var.E0.N(i);
                if (N == null) {
                    qt1Var2.getClass();
                } else {
                    qt1Var2.S.add(N);
                    View view = N.a;
                    if ((view instanceof vf2) && (messageObject = ((vf2) view).getMessageObject()) != null) {
                        messageObject.a0 = true;
                    }
                }
            }
        }
        N();
        try {
            super.s(i);
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    public final void L(int i) {
        int i2;
        qx1 qx1Var = this.U;
        ArrayList arrayList = qx1Var.R6;
        if (qx1Var.G0 == null || this.P || this.R) {
            return;
        }
        int i3 = 0;
        if (!qx1Var.W4 && qx1Var.i8 != null) {
            int childCount = qx1Var.E0.getChildCount();
            int i4 = 0;
            while (true) {
                if (i4 >= childCount) {
                    break;
                }
                View childAt = qx1Var.E0.getChildAt(i4);
                if (childAt instanceof vf2) {
                    hh7 messageObject = ((vf2) childAt).getMessageObject();
                    hh7 hh7Var = qx1Var.i8;
                    if (messageObject == hh7Var) {
                        if (arrayList.indexOf(hh7Var) >= 0) {
                            i2 = arrayList.indexOf(qx1Var.i8) + this.N;
                            i3 = qx1Var.r7(childAt);
                        }
                    }
                }
                i4++;
            }
        }
        i2 = -1;
        g(i);
        if (i2 != -1) {
            qx1Var.G0.g1(i2, i3);
        }
    }

    public final vf2 M(hh7 hh7Var, boolean z, boolean z2) {
        qx1 qx1Var = this.U;
        if (z) {
            int childCount = qx1Var.E0.getChildCount();
            int i = 0;
            while (i < childCount) {
                View childAt = qx1Var.E0.getChildAt(i);
                if (childAt instanceof vf2) {
                    vf2 vf2Var = (vf2) childAt;
                    if (vf2Var.getMessageObject() == hh7Var && TextUtils.equals(vf2Var.F5, vf2Var.W5.k.post_author)) {
                        vf2Var.N3(hh7Var, vf2Var.getCurrentMessagesGroup(), vf2Var.V2(), vf2Var.W2(), vf2Var.M2(), vf2Var.Q2());
                        return vf2Var;
                    }
                }
                i++;
                hh7Var = hh7Var;
            }
        }
        hh7 hh7Var2 = hh7Var;
        int indexOf = (this.P ? this.Q : this.R ? this.T : qx1Var.R6).indexOf(hh7Var2);
        if (indexOf == -1) {
            return null;
        }
        if (!z2) {
            L(this.N + indexOf);
            return null;
        }
        int i2 = qx1.ae;
        qx1.ae = i2 + 1;
        hh7Var2.m1 = i2;
        J(true);
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00ef  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void N() {
        TLRPC.User user;
        TLRPC.User user2;
        TLRPC.User user3;
        int i;
        TLRPC.PeerSettings F1;
        TLRPC.PeerSettings F12;
        int i2;
        qx1 qx1Var = this.U;
        boolean[] zArr = qx1Var.Z6;
        this.r = 0;
        ArrayList arrayList = this.P ? this.Q : this.R ? this.T : qx1Var.R6;
        if (qx1Var.k4 == 3 && qx1Var.yb) {
            this.r = 1;
            this.s = 0;
        } else {
            this.s = -5;
        }
        this.w = -5;
        this.x = -5;
        this.H = -5;
        this.K = -5;
        this.L = -5;
        this.M = -5;
        if (I()) {
            int i3 = this.r;
            this.r = i3 + 1;
            this.M = i3;
        }
        if (arrayList.isEmpty()) {
            this.I = -5;
            this.J = -5;
            this.N = 0;
            this.O = 0;
            TLRPC.User user4 = qx1Var.f;
            if (user4 != null && !nee.v(user4) && !nee.B(qx1Var.f)) {
                TLRPC.PeerSettings F13 = qx1Var.getMessagesController().F1(qx1Var.f.id);
                int i4 = iee.U;
                if (F13 != null && ((F13.phone_country != null || F13.registration_month != null) && !wp7.O2(qx1Var.f) && qx1Var.k4 == 0)) {
                    int i5 = this.r;
                    this.r = i5 + 1;
                    this.H = i5;
                    return;
                }
            }
            if (nee.B(qx1Var.f) || ((user = qx1Var.f) != null && user.bot && !wp7.O2(user) && qx1Var.k4 == 0)) {
                int i6 = this.r;
                this.r = i6 + 1;
                this.x = i6;
                return;
            }
            return;
        }
        if (!this.R) {
            boolean[] zArr2 = qx1Var.b7;
            if (((!zArr2[0] || (qx1Var.i7 != 0 && !zArr2[1])) && !qx1Var.c7) || qx1Var.Lb) {
                int i7 = this.r;
                this.r = i7 + 1;
                this.J = i7;
                int i8 = this.r;
                this.N = i8;
                int size = arrayList.size() + i8;
                this.r = size;
                this.O = size;
                user2 = qx1Var.f;
                if (user2 != null && !nee.v(user2) && !nee.B(qx1Var.f)) {
                    F1 = qx1Var.getMessagesController().F1(qx1Var.f.id);
                    int i9 = iee.U;
                    if (F1 != null && ((F1.phone_country != null || F1.registration_month != null) && !wp7.O2(qx1Var.f) && qx1Var.k4 == 0 && zArr[0])) {
                        F12 = qx1Var.getMessagesController().F1(qx1Var.f.id);
                        i2 = F12.name_change_date;
                        if (i2 != 0) {
                            int i10 = F12.photo_change_date;
                            int i11 = this.r;
                            if (i10 != 0) {
                                int i12 = i11 + 1;
                                if (i2 < i10) {
                                    this.L = i11;
                                    this.r = i11 + 2;
                                    this.K = i12;
                                } else {
                                    this.K = i11;
                                    this.r = i11 + 2;
                                    this.L = i12;
                                }
                                int i13 = this.r;
                                this.r = i13 + 1;
                                this.H = i13;
                                i = qx1Var.k4;
                                if (i == 9) {
                                    int i14 = this.r;
                                    this.s = i14;
                                    this.r = i14 + 2;
                                    this.w = i14 + 1;
                                }
                                if (i == 5 && !qh9.g(qx1Var.j4)) {
                                    int i15 = this.r;
                                    this.r = i15 + 1;
                                    this.s = i15;
                                }
                                if (!this.R ? !(zArr[0] && (qx1Var.i7 == 0 || zArr[1])) && (an.S1() || qx1Var.z4 || qx1Var.f != null) : !this.S) {
                                    this.I = -5;
                                    return;
                                }
                                int i16 = this.r;
                                this.r = i16 + 1;
                                this.I = i16;
                                return;
                            }
                            this.r = i11 + 1;
                            this.L = i11;
                        }
                        if (F12.photo_change_date != 0) {
                            int i17 = this.r;
                            this.r = i17 + 1;
                            this.K = i17;
                        }
                        int i132 = this.r;
                        this.r = i132 + 1;
                        this.H = i132;
                        i = qx1Var.k4;
                        if (i == 9) {
                        }
                        if (i == 5) {
                            int i152 = this.r;
                            this.r = i152 + 1;
                            this.s = i152;
                        }
                        if (this.R) {
                            int i162 = this.r;
                            this.r = i162 + 1;
                            this.I = i162;
                            return;
                        } else {
                            int i1622 = this.r;
                            this.r = i1622 + 1;
                            this.I = i1622;
                            return;
                        }
                    }
                }
                if ((!nee.B(qx1Var.f) || ((user3 = qx1Var.f) != null && user3.bot && !wp7.O2(user3) && qx1Var.k4 == 0)) && zArr[0]) {
                    int i18 = this.r;
                    this.r = i18 + 1;
                    this.x = i18;
                }
                i = qx1Var.k4;
                if (i == 9) {
                }
                if (i == 5) {
                }
                if (this.R) {
                }
            }
        }
        this.J = -5;
        int i82 = this.r;
        this.N = i82;
        int size2 = arrayList.size() + i82;
        this.r = size2;
        this.O = size2;
        user2 = qx1Var.f;
        if (user2 != null) {
            F1 = qx1Var.getMessagesController().F1(qx1Var.f.id);
            int i92 = iee.U;
            if (F1 != null) {
                F12 = qx1Var.getMessagesController().F1(qx1Var.f.id);
                i2 = F12.name_change_date;
                if (i2 != 0) {
                }
                if (F12.photo_change_date != 0) {
                }
                int i1322 = this.r;
                this.r = i1322 + 1;
                this.H = i1322;
                i = qx1Var.k4;
                if (i == 9) {
                }
                if (i == 5) {
                }
                if (this.R) {
                }
            }
        }
        if (!nee.B(qx1Var.f)) {
        }
        int i182 = this.r;
        this.r = i182 + 1;
        this.x = i182;
        i = qx1Var.k4;
        if (i == 9) {
        }
        if (i == 5) {
        }
        if (this.R) {
        }
    }

    public final void O() {
        int i = this.r;
        int i2 = this.x;
        int i3 = this.H;
        int i4 = this.s;
        int i5 = this.w;
        int i6 = this.I;
        int i7 = this.J;
        int i8 = this.N;
        int i9 = this.O;
        int i10 = this.K;
        int i11 = this.L;
        int i12 = this.M;
        N();
        if (i == this.r && i2 == this.x && i6 == this.I && i7 == this.J && i8 == this.N && i9 == this.O && i4 == this.s && i5 == this.w && i3 == this.H && i10 == this.K && i11 == this.L && i12 == this.M) {
            return;
        }
        J(false);
    }

    @Override // un9
    public final int b() {
        this.y = -5;
        qx1 qx1Var = this.U;
        dv6 dv6Var = qx1Var.C8;
        if (qx1Var.j6.get(qx1Var.w4, 0) == 0) {
            return this.r;
        }
        TLRPC.User user = qx1Var.f;
        if (user == null || !user.bot || qx1Var.k4 != 0 || ((dv6Var.m() <= 0 || (((TL_bots.BotInfo) dv6Var.f(qx1Var.f.id)).description == null && ((TL_bots.BotInfo) dv6Var.f(qx1Var.f.id)).description_photo == null && ((TL_bots.BotInfo) dv6Var.f(qx1Var.f.id)).description_document == null)) && !nee.B(qx1Var.f) && !nee.w(qx1Var.f))) {
            return 0;
        }
        this.y = 0;
        return 1;
    }

    @Override // un9
    public final long c(int i) {
        qx1 qx1Var = this.U;
        if (qx1Var.j6.get(qx1Var.w4, 0) != 0 && i == this.y) {
            return 1L;
        }
        ArrayList arrayList = this.P ? this.Q : this.R ? this.T : qx1Var.R6;
        if (i >= this.N && i < this.O) {
            return ((hh7) arrayList.get(i - r1)).m1;
        }
        if (i == this.x || i == this.y) {
            return 1L;
        }
        if (i == this.I) {
            return 2L;
        }
        if (i == this.J) {
            return 3L;
        }
        if (i == this.s) {
            return 4L;
        }
        if (i == this.H) {
            return 6L;
        }
        if (i == this.K) {
            return 7L;
        }
        if (i == this.L) {
            return 8L;
        }
        if (i == this.M) {
            return 9L;
        }
        return i == this.w ? 10L : 5L;
    }

    @Override // un9
    public final int d(int i) {
        qx1 qx1Var = this.U;
        if (qx1Var.j6.get(qx1Var.w4, 0) != 0 && i == this.y) {
            wd2 wd2Var = wd2.a;
            return 3;
        }
        if (i == this.s || i == this.w) {
            wd2 wd2Var2 = wd2.a;
            return 1;
        }
        int i2 = this.N;
        if (i >= i2 && i < this.O) {
            return wd2.c((hh7) (this.P ? this.Q : this.R ? this.T : qx1Var.R6).get(i - i2)).ordinal();
        }
        if (i == this.x) {
            wd2 wd2Var3 = wd2.a;
            return 3;
        }
        if (i == this.H) {
            wd2 wd2Var4 = wd2.a;
            return 6;
        }
        if (i == this.L || i == this.K) {
            wd2 wd2Var5 = wd2.a;
            return 7;
        }
        if (i == this.M) {
            wd2 wd2Var6 = wd2.a;
            return 8;
        }
        wd2 wd2Var7 = wd2.a;
        return 4;
    }

    @Override // sm9, un9
    public final void f() {
        J(false);
    }

    @Override // sm9, un9
    public final void g(int i) {
        boolean z;
        if (z31.a) {
            lk4.b("notify item changed " + i);
        }
        qx1 qx1Var = this.U;
        z = ((e) qx1Var).fragmentBeginToShow;
        if (!z || qx1Var.g1) {
            qx1Var.E0.setItemAnimator(null);
        } else {
            zn9 itemAnimator = qx1Var.E0.getItemAnimator();
            qt1 qt1Var = qx1Var.F0;
            if (itemAnimator != qt1Var) {
                qx1Var.E0.setItemAnimator(qt1Var);
            }
        }
        N();
        try {
            super.g(i);
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // sm9, un9
    public final void i(int i) {
        boolean z;
        if (z31.a) {
            lk4.b("notify item inserted " + i);
        }
        qx1 qx1Var = this.U;
        z = ((e) qx1Var).fragmentBeginToShow;
        ot1 ot1Var = qx1Var.E0;
        if (z) {
            zn9 itemAnimator = ot1Var.getItemAnimator();
            qt1 qt1Var = qx1Var.F0;
            if (itemAnimator != qt1Var) {
                qx1Var.E0.setItemAnimator(qt1Var);
            }
        } else {
            ot1Var.setItemAnimator(null);
        }
        N();
        try {
            super.i(i);
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // un9
    public final void j(int i, int i2) {
        boolean z;
        if (z31.a) {
            lk4.b("notify item moved" + i + ":" + i2);
        }
        qx1 qx1Var = this.U;
        z = ((e) qx1Var).fragmentBeginToShow;
        ot1 ot1Var = qx1Var.E0;
        if (z) {
            zn9 itemAnimator = ot1Var.getItemAnimator();
            qt1 qt1Var = qx1Var.F0;
            if (itemAnimator != qt1Var) {
                qx1Var.E0.setItemAnimator(qt1Var);
            }
        } else {
            ot1Var.setItemAnimator(null);
        }
        N();
        try {
            super.j(i, i2);
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // sm9, un9
    public final void m(int i, int i2) {
        boolean z;
        if (z31.a) {
            lk4.b("notify item range changed " + i + ":" + i2);
        }
        qx1 qx1Var = this.U;
        z = ((e) qx1Var).fragmentBeginToShow;
        ot1 ot1Var = qx1Var.E0;
        if (z) {
            zn9 itemAnimator = ot1Var.getItemAnimator();
            qt1 qt1Var = qx1Var.F0;
            if (itemAnimator != qt1Var) {
                qx1Var.E0.setItemAnimator(qt1Var);
            }
        } else {
            ot1Var.setItemAnimator(null);
        }
        N();
        try {
            super.m(i, i2);
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // sm9, un9
    public final void p(int i, int i2) {
        boolean z;
        int i3;
        int i4;
        qx1 qx1Var = this.U;
        ArrayList arrayList = qx1Var.R6;
        if (z31.a) {
            lk4.b("notify item range inserted " + i + ":" + i2);
        }
        z = ((e) qx1Var).fragmentBeginToShow;
        ot1 ot1Var = qx1Var.E0;
        if (z) {
            zn9 itemAnimator = ot1Var.getItemAnimator();
            qt1 qt1Var = qx1Var.F0;
            if (itemAnimator != qt1Var) {
                qx1Var.E0.setItemAnimator(qt1Var);
            }
        } else {
            ot1Var.setItemAnimator(null);
        }
        N();
        if (i == 1 && i2 > 0 && (i3 = i + i2) >= (i4 = this.N) && i3 < this.O) {
            hh7 hh7Var = (hh7) arrayList.get(i3 - i4);
            hh7 hh7Var2 = (hh7) arrayList.get((i3 - this.N) - 1);
            if ((qx1Var.e != null && hh7Var.d1() == hh7Var2.d1()) || (qx1Var.f != null && hh7Var.a4() == hh7Var2.a4())) {
                g(i);
            }
        }
        try {
            super.p(i, i2);
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // sm9, un9
    public final void q(int i, int i2) {
        boolean z;
        if (z31.a) {
            lk4.b("notify item range removed" + i + ":" + i2);
        }
        qx1 qx1Var = this.U;
        z = ((e) qx1Var).fragmentBeginToShow;
        ot1 ot1Var = qx1Var.E0;
        if (z) {
            zn9 itemAnimator = ot1Var.getItemAnimator();
            qt1 qt1Var = qx1Var.F0;
            if (itemAnimator != qt1Var) {
                qx1Var.E0.setItemAnimator(qt1Var);
            }
        } else {
            ot1Var.setItemAnimator(null);
        }
        N();
        try {
            super.q(i, i2);
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // sm9, un9
    public final void s(int i) {
        boolean z;
        if (z31.a) {
            lk4.b("notify item removed " + i);
        }
        qx1 qx1Var = this.U;
        z = ((e) qx1Var).fragmentBeginToShow;
        ot1 ot1Var = qx1Var.E0;
        if (z) {
            zn9 itemAnimator = ot1Var.getItemAnimator();
            qt1 qt1Var = qx1Var.F0;
            if (itemAnimator != qt1Var) {
                qx1Var.E0.setItemAnimator(qt1Var);
            }
        } else {
            ot1Var.setItemAnimator(null);
        }
        N();
        try {
            super.s(i);
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:125:0x024a, code lost:
    
        if (r4.c5.containsKey(java.lang.Integer.valueOf(((hh7) r8.get(0)).i1())) != false) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x03a3, code lost:
    
        if (r4.k4 != 9) goto L204;
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x0565, code lost:
    
        if (r4.k4 != 9) goto L329;
     */
    /* JADX WARN: Code restructure failed: missing block: B:262:0x0600, code lost:
    
        if (r9 != r18) goto L415;
     */
    /* JADX WARN: Code restructure failed: missing block: B:280:0x0631, code lost:
    
        if (hh7.F1(r5.k.peer_id) == hh7.F1(r8.k.peer_id)) goto L414;
     */
    /* JADX WARN: Code restructure failed: missing block: B:281:0x06a4, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:287:0x064b, code lost:
    
        if (r8.Y1() == r5.Y1()) goto L414;
     */
    /* JADX WARN: Code restructure failed: missing block: B:305:0x06a2, code lost:
    
        if (hh7.F1(r2) == hh7.F1(r5.k.fwd_from.from_id)) goto L414;
     */
    /* JADX WARN: Code restructure failed: missing block: B:448:0x0966, code lost:
    
        if (r4.F0 == null) goto L570;
     */
    /* JADX WARN: Code restructure failed: missing block: B:500:0x0401, code lost:
    
        if (r4.k4 != 9) goto L275;
     */
    /* JADX WARN: Code restructure failed: missing block: B:509:0x042c, code lost:
    
        if (hh7.F1(r5.k.peer_id) == hh7.F1(r8.k.peer_id)) goto L273;
     */
    /* JADX WARN: Code restructure failed: missing block: B:510:0x04a1, code lost:
    
        r9 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:512:0x049e, code lost:
    
        r9 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:518:0x0446, code lost:
    
        if (r8.Y1() == r5.Y1()) goto L273;
     */
    /* JADX WARN: Code restructure failed: missing block: B:535:0x049c, code lost:
    
        if (hh7.F1(r9) == hh7.F1(r5.k.fwd_from.from_id)) goto L273;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:119:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0255 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x04b8  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x04c9  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0513  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x051c  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x056d  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0585  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x06be  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x06c8  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x06e4  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x06e8  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x06eb  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x06fd  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x0717  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x073e  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x074b  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x075d  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x07b1  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x07bb  */
    /* JADX WARN: Removed duplicated region for block: B:451:0x098c  */
    /* JADX WARN: Removed duplicated region for block: B:455:0x09a1  */
    /* JADX WARN: Removed duplicated region for block: B:458:0x09b0  */
    /* JADX WARN: Removed duplicated region for block: B:471:0x07a2  */
    /* JADX WARN: Removed duplicated region for block: B:477:0x0740  */
    /* JADX WARN: Removed duplicated region for block: B:480:0x0725  */
    /* JADX WARN: Removed duplicated region for block: B:481:0x0516  */
    /* JADX WARN: Removed duplicated region for block: B:536:0x04ba  */
    /* JADX WARN: Removed duplicated region for block: B:562:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:563:0x0289  */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v13 */
    @Override // un9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(qo9 qo9Var, int i) {
        TLRPC.UserFull userFull;
        TLObject tLObject;
        String str;
        ys0 ys0Var;
        int i2;
        int i3;
        int i4;
        hh7 hh7Var;
        boolean z;
        boolean z2;
        boolean z3;
        int i5;
        ArrayList arrayList;
        long j;
        int i6;
        boolean z4;
        boolean z5;
        boolean z6;
        int i7;
        boolean z7;
        int d;
        int i8;
        ArrayList arrayList2;
        boolean z8;
        int i9;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        String str2;
        int indexOf;
        ?? r13;
        qt1 qt1Var;
        dh7 dh7Var;
        du1 du1Var;
        a aVar;
        int i10;
        byte b;
        a aVar2;
        a aVar3;
        boolean z13;
        boolean z14;
        s sVar;
        TLRPC.Message message;
        TLRPC.MessageFwdHeader messageFwdHeader;
        boolean z15;
        String str3;
        boolean equals;
        boolean z16;
        boolean z17;
        boolean z18;
        long j2;
        long j3;
        int i11;
        int i12;
        int i13;
        boolean z19;
        String str4;
        boolean z20;
        int i14;
        TLRPC.ChatFull chatFull;
        int i15 = i;
        View view = qo9Var.a;
        qx1 qx1Var = this.U;
        dv6 dv6Var = qx1Var.C8;
        ArrayList arrayList3 = qx1Var.P4;
        HashMap hashMap = qx1Var.Q4;
        if (i15 == this.x || i15 == this.y) {
            ys0 ys0Var2 = (ys0) view;
            if (nee.B(qx1Var.f)) {
                ys0Var = ys0Var2;
                ys0Var.b(false, 0L, oo6.M0(2131745829, null), null, null, null);
            } else {
                TLRPC.User user = qx1Var.f;
                if (user == null || user.id != 489000) {
                    TL_bots.BotInfo botInfo = dv6Var.m() != 0 ? (TL_bots.BotInfo) dv6Var.f(qx1Var.f.id) : null;
                    boolean z21 = (botInfo == null || (TextUtils.isEmpty(botInfo.description) && botInfo.description_photo == null && botInfo.description_document == null)) && nee.v(qx1Var.f) && (userFull = qx1Var.z8) != null && userFull.bot_manager_id != 0 && qx1Var.f.bot_can_edit;
                    TLRPC.User user2 = qx1Var.f;
                    long j4 = user2 == null ? 0L : user2.id;
                    String str5 = botInfo != null ? botInfo.description : null;
                    if (botInfo != null) {
                        TLObject tLObject2 = botInfo.description_document;
                        if (tLObject2 == null) {
                            tLObject2 = botInfo.description_photo;
                        }
                        tLObject = tLObject2;
                    } else {
                        tLObject = null;
                    }
                    if (z21) {
                        i2 = ((e) qx1Var).currentAccount;
                        str = cm3.k(i2, qx1Var.z8.bot_manager_id);
                    } else {
                        str = null;
                    }
                    ys0Var = ys0Var2;
                    ys0Var.b(true, j4, str5, tLObject, botInfo, str);
                } else {
                    ys0Var = ys0Var2;
                    ys0Var.b(false, 0L, oo6.M0(2131743066, null), null, null, null);
                }
            }
            qx1Var.dd(ys0Var);
            return;
        }
        if (i15 == this.M) {
            ((ir0) view).setDialogId(qx1Var.a());
            return;
        }
        if (i15 == this.H) {
            iee ieeVar = (iee) view;
            TLRPC.EncryptedChat encryptedChat = qx1Var.h;
            long a = encryptedChat != null ? encryptedChat.user_id : qx1Var.a();
            ieeVar.b(a, qx1Var.getMessagesController().F1(a));
            return;
        }
        if (i15 == this.J || i15 == this.I) {
            ((ye2) view).setProgressVisible(qx1Var.g7 > 1);
            return;
        }
        if (i15 == this.L) {
            if (qx1Var.getMessagesController().F1(qx1Var.a()) != null) {
                ((yn1) view).setCustomText(oo6.a0(null, null, 2131751717, oo6.N(qx1Var.getConnectionsManager().getCurrentTime() - r0.name_change_date)));
                return;
            }
            return;
        }
        if (i15 == this.K) {
            if (qx1Var.getMessagesController().F1(qx1Var.a()) != null) {
                ((yn1) view).setCustomText(oo6.a0(null, null, 2131751716, oo6.N(qx1Var.getConnectionsManager().getCurrentTime() - r0.photo_change_date)));
                return;
            }
            return;
        }
        if (i15 == this.s) {
            yn1 yn1Var = (yn1) view;
            qx1Var.d6();
            yn1Var.setMessageObject(qx1Var.b4);
            int i16 = qx1Var.k4;
            if (i16 == 3) {
                yn1Var.setCustomText(oo6.M0(2131745456, null));
            } else if (i16 == 5) {
                yn1Var.setCustomText(oo6.M0(2131752614, null));
            } else if (i16 == 9) {
                yn1Var.setCustomText(oo6.M0(2131742239, null));
            }
            yn1Var.setAlpha(1.0f);
            yn1Var.setSpoilersSuppressed(qx1Var.E0.getScrollState() != 0);
            return;
        }
        if (i15 == this.w) {
            yn1 yn1Var2 = (yn1) view;
            qx1Var.e6();
            yn1Var2.setMessageObject(qx1Var.c4);
            yn1Var2.setCustomText(oo6.M0(2131742240, null));
            yn1Var2.setAlpha(1.0f);
            yn1Var2.setSpoilersSuppressed(qx1Var.E0.getScrollState() != 0);
            return;
        }
        int i17 = this.N;
        if (i15 < i17 || i15 >= this.O) {
            return;
        }
        ArrayList arrayList4 = this.P ? this.Q : this.R ? this.T : qx1Var.R6;
        hh7 hh7Var2 = (hh7) arrayList4.get(i15 - i17);
        if (!(view instanceof vf2)) {
            ArrayList arrayList5 = arrayList4;
            if (!(view instanceof yn1)) {
                if (view instanceof gj2) {
                    gj2 gj2Var = (gj2) view;
                    gj2Var.setText(oo6.M0(2131743287, null));
                    gj2Var.getTextView().setTranslationX(qx1Var.x7() / 2.0f);
                    if (qx1Var.c8 != 0) {
                        qx1Var.c8 = 0;
                        return;
                    }
                    return;
                }
                return;
            }
            if ((hh7Var2 == null || !hh7Var2.l0) && (i4 = (i3 = i15 + 1) - this.N) >= 0 && i4 < arrayList5.size()) {
                hh7 hh7Var3 = (hh7) arrayList5.get(i3 - this.N);
                if (hh7Var3 == null || !hh7Var3.l0) {
                    hh7Var = hh7Var3;
                } else {
                    int i18 = i15 + 2;
                    int i19 = i18 - this.N;
                    hh7Var = (i19 < 0 || i19 >= arrayList5.size()) ? null : (hh7) arrayList5.get(i18 - this.N);
                }
                z = hh7Var == null || !(hh7Var2 == null || hh7Var.f2() == hh7Var2.f2());
            } else {
                z = false;
            }
            yn1 yn1Var3 = (yn1) view;
            yn1Var3.H = qx1Var.a8();
            yn1Var3.L = qx1Var.p8();
            yn1Var3.M = qx1Var.x7();
            yn1Var3.I = xg2.c0(qx1Var.e);
            yn1Var3.J = xg2.p0(qx1Var.e);
            yn1Var3.K = nee.w(qx1Var.f);
            boolean z22 = yn1Var3.N != z;
            yn1Var3.N = z;
            yn1Var3.c0(hh7Var2, z22);
            yn1Var3.setAlpha(1.0f);
            yn1Var3.setShowTopic(true);
            yn1Var3.setSpoilersSuppressed(qx1Var.E0.getScrollState() != 0);
            return;
        }
        vf2 vf2Var = (vf2) view;
        ch7 D7 = qx1Var.D7(hh7Var2);
        vf2Var.l6 = qx1Var.e != null || nee.D(qx1Var.f) || nee.B(qx1Var.f) || qx1Var.k4 == 7;
        vf2Var.y.a(false, false);
        vf2Var.m6 = nee.w(qx1Var.f);
        vf2Var.y6 = qx1Var.m8();
        int i20 = qx1Var.k4;
        vf2Var.n6 = i20 == 3;
        vf2Var.o6 = i20 == 3 && qx1Var.yb;
        TLRPC.User user3 = qx1Var.f;
        vf2Var.p6 = user3 != null && user3.bot;
        vf2Var.q6 = xg2.T(qx1Var.e) && qx1Var.e.megagroup;
        vf2Var.r6 = xg2.c0(qx1Var.e);
        vf2Var.s6 = xg2.p0(qx1Var.e);
        vf2Var.t6 = xg2.c0(qx1Var.e) && qx1Var.B4 && qx1Var.c() == 1;
        vf2Var.u6 = (qx1Var.w4 != 0 || (vf2Var.r6 && qx1Var.B4)) && !vf2Var.s6;
        int i21 = qx1Var.k4;
        if (i21 != 1 && i21 != 9 && xg2.T(qx1Var.e)) {
            TLRPC.Chat chat = qx1Var.e;
            if (chat.has_link && !chat.megagroup) {
                z2 = true;
                vf2Var.v6 = z2;
                if (qx1Var.k4 == 0) {
                    if (!qx1Var.c5.containsKey(Integer.valueOf(hh7Var2.i1()))) {
                        if (D7 != null) {
                            ArrayList arrayList6 = D7.d;
                            if (!arrayList6.isEmpty()) {
                            }
                        }
                    }
                    z3 = true;
                    vf2Var.w6 = z3;
                    i5 = qx1Var.k4;
                    if (i5 != 1 || i5 == 9 || (chatFull = qx1Var.y8) == null) {
                        arrayList = arrayList4;
                        j = 0;
                    } else {
                        arrayList = arrayList4;
                        j = chatFull.linked_chat_id;
                    }
                    vf2Var.z6 = j;
                    if (i5 == 7 || qx1Var.h4 != 1) {
                        vf2Var.A6 = nee.B(qx1Var.f);
                    } else {
                        vf2Var.A6 = nee.A(hh7.E0(hh7Var2.k));
                    }
                    vf2Var.B6 = qx1Var.k4 == 2;
                    vf2Var.e7 = qx1Var.a8();
                    vf2Var.f7 = qx1Var.p8();
                    vf2Var.g7 = qx1Var.o8();
                    vf2Var.h7 = qx1Var.w7();
                    vf2Var.i7 = qx1Var.x7();
                    if (hh7Var2.C4()) {
                        an.L(vf2Var, new wd((byte) 10));
                    }
                    int i22 = i15 + 2;
                    if (D7 != null) {
                        ArrayList arrayList7 = D7.e;
                        zg7 e = D7.e(hh7Var2);
                        int i23 = -100;
                        if (e == null) {
                            z4 = false;
                            z5 = false;
                            z20 = false;
                            z6 = false;
                            i6 = -100;
                        } else if (D7.i) {
                            i23 = arrayList7.indexOf(e) + i15 + 1;
                            i6 = arrayList7.indexOf(e) + (i15 - arrayList7.size());
                            z4 = false;
                            z5 = false;
                            z20 = false;
                            z6 = false;
                        } else {
                            if ((e.l & 4) != 0) {
                                i14 = D7.n ? arrayList7.indexOf(e) + (i15 - arrayList7.size()) : arrayList7.indexOf(e) + i15 + 1;
                                z20 = false;
                                z6 = false;
                            } else {
                                z20 = true;
                                z6 = true;
                                i14 = -100;
                            }
                            if ((e.l & 8) != 0) {
                                i23 = D7.n ? arrayList7.indexOf(e) + i15 + 1 : arrayList7.indexOf(e) + (i15 - arrayList7.size());
                                z4 = false;
                            } else {
                                z4 = true;
                            }
                            z5 = z4;
                            i6 = i23;
                            i23 = i14;
                        }
                        int i24 = i23;
                        z7 = z20;
                        i7 = i24;
                    } else {
                        i6 = i15 - 1;
                        z4 = false;
                        z5 = false;
                        z6 = false;
                        i7 = i15 + 1;
                        z7 = false;
                    }
                    int d2 = d(i6);
                    d = d(i7);
                    d(i22);
                    if ((hh7Var2.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && d2 == qo9Var.f) {
                        arrayList2 = arrayList;
                        hh7 hh7Var4 = (hh7) arrayList2.get(i6 - this.N);
                        z8 = z4;
                        if (hh7Var4.a4() == hh7Var2.a4()) {
                            if (pwa.B0) {
                                i13 = i7;
                                z19 = true;
                                z5 = (z19 || (!qx1Var.zb ? qx1Var.j8(hh7Var2, hh7Var4) : qx1Var.j8(hh7Var4, hh7Var2))) ? z19 : false;
                                if (z5) {
                                    TLRPC.Message message2 = hh7Var4.k;
                                    i8 = i13;
                                    if (message2 == null || message2.paid_message_stars <= 0) {
                                        if (hh7Var2.K3() || hh7Var4.K3()) {
                                            if (hh7Var2.K3() && hh7Var4.K3() && Math.abs(hh7Var4.k.fwd_from.date - hh7Var2.k.fwd_from.date) <= 300) {
                                                TLRPC.MessageFwdHeader messageFwdHeader2 = hh7Var4.k.fwd_from;
                                                String str6 = messageFwdHeader2.from_name;
                                                if (str6 == null || (str4 = hh7Var2.k.fwd_from.from_name) == null) {
                                                    TLRPC.Peer peer = messageFwdHeader2.from_id;
                                                    if (peer != null && hh7Var2.k.fwd_from.from_id != null) {
                                                    }
                                                } else {
                                                    boolean equals2 = str6.equals(str4);
                                                    z5 = equals2;
                                                    if (cm3.n(hh7Var4.k.guestchat_via_from) != cm3.n(hh7Var2.k.guestchat_via_from)) {
                                                        z5 = false;
                                                    }
                                                }
                                            }
                                        } else if (qx1Var.e != null) {
                                            long d1 = hh7Var4.d1();
                                            z5 = d1 == hh7Var2.d1();
                                            if (!z8) {
                                                if (z5) {
                                                    if (d1 < 0) {
                                                        if (qx1Var.e.megagroup) {
                                                        }
                                                    }
                                                }
                                            }
                                            if (cm3.n(hh7Var4.k.guestchat_via_from) != cm3.n(hh7Var2.k.guestchat_via_from)) {
                                            }
                                        } else {
                                            if (!nee.D(qx1Var.f) && !nee.B(qx1Var.f)) {
                                                if (qx1Var.k4 == 7) {
                                                }
                                                if (cm3.n(hh7Var4.k.guestchat_via_from) != cm3.n(hh7Var2.k.guestchat_via_from)) {
                                                }
                                            } else if (!hh7Var2.j4() && !hh7Var4.j4()) {
                                            }
                                            z5 = equals2;
                                            if (cm3.n(hh7Var4.k.guestchat_via_from) != cm3.n(hh7Var2.k.guestchat_via_from)) {
                                            }
                                        }
                                    }
                                    z5 = false;
                                    if (cm3.n(hh7Var4.k.guestchat_via_from) != cm3.n(hh7Var2.k.guestchat_via_from)) {
                                    }
                                } else {
                                    i8 = i13;
                                }
                            } else {
                                i13 = i7;
                                z19 = true;
                                if (z19) {
                                }
                                if (z5) {
                                }
                            }
                        }
                        i13 = i7;
                        z19 = false;
                        if (z19) {
                        }
                        if (z5) {
                        }
                    } else {
                        i8 = i7;
                        arrayList2 = arrayList;
                        z8 = z4;
                    }
                    i9 = i8 - this.N;
                    if (i9 >= 0 || i9 >= arrayList2.size()) {
                        z9 = true;
                    } else {
                        hh7 hh7Var5 = (hh7) arrayList2.get(i8 - this.N);
                        if (hh7Var5 != null && hh7Var5.l0) {
                            int i25 = i8 + 1;
                            int i26 = i25 - this.N;
                            hh7Var5 = (i26 < 0 || i26 >= arrayList2.size()) ? null : (hh7) arrayList2.get(i25 - this.N);
                        }
                        z9 = hh7Var5 == null || hh7Var5.f2() != hh7Var2.f2();
                    }
                    int i27 = this.N;
                    boolean z23 = i15 == i27;
                    if (d == qo9Var.f) {
                        hh7 hh7Var6 = (hh7) arrayList2.get(i8 - i27);
                        if (D7 != null && !D7.i && !D7.n) {
                            i15 = i8 - 1;
                        }
                        if (!(hh7Var6.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && hh7Var6.a4() == hh7Var2.a4()) {
                            if (pwa.B0) {
                                z15 = true;
                                z7 = (z15 || (!qx1Var.zb ? qx1Var.j8(hh7Var6, hh7Var2) : qx1Var.j8(hh7Var2, hh7Var6))) ? z15 : false;
                                if (z7) {
                                    if (hh7Var2.K3() || hh7Var6.K3()) {
                                        if (hh7Var2.K3() && hh7Var6.K3() && Math.abs(hh7Var2.k.fwd_from.date - hh7Var6.k.fwd_from.date) <= 300) {
                                            TLRPC.MessageFwdHeader messageFwdHeader3 = hh7Var6.k.fwd_from;
                                            String str7 = messageFwdHeader3.from_name;
                                            if (str7 == null || (str3 = hh7Var2.k.fwd_from.from_name) == null) {
                                                TLRPC.Peer peer2 = messageFwdHeader3.from_id;
                                                if (peer2 != null && hh7Var2.k.fwd_from.from_id != null) {
                                                }
                                            } else {
                                                equals = str7.equals(str3);
                                                z7 = equals;
                                                if (cm3.n(hh7Var6.k.guestchat_via_from) != cm3.n(hh7Var2.k.guestchat_via_from)) {
                                                    z7 = false;
                                                }
                                            }
                                        }
                                        z7 = false;
                                        if (cm3.n(hh7Var6.k.guestchat_via_from) != cm3.n(hh7Var2.k.guestchat_via_from)) {
                                        }
                                    } else {
                                        if (qx1Var.e != null) {
                                            long d12 = hh7Var6.d1();
                                            boolean z24 = (d12 != hh7Var2.d1() || hh7Var2.K3() || hh7Var6.K3()) ? false : true;
                                            if (!z6 && z24 && d12 < 0 && qx1Var.e.megagroup && qx1Var.k4 != 9) {
                                                z24 = false;
                                            }
                                            if (z24 && qx1Var.d8()) {
                                                TLRPC.TL_forumTopic tL_forumTopic = hh7Var2.j1;
                                                if (tL_forumTopic == null) {
                                                    i12 = ((e) qx1Var).currentAccount;
                                                    z17 = true;
                                                    z18 = false;
                                                    j2 = hh7.i2(i12, hh7Var2.k, true, false);
                                                } else {
                                                    z17 = true;
                                                    z18 = false;
                                                    j2 = tL_forumTopic.id;
                                                }
                                                TLRPC.TL_forumTopic tL_forumTopic2 = hh7Var6.j1;
                                                if (tL_forumTopic2 == null) {
                                                    i11 = ((e) qx1Var).currentAccount;
                                                    z16 = z24;
                                                    j3 = hh7.i2(i11, hh7Var6.k, z17, z18);
                                                } else {
                                                    z16 = z24;
                                                    j3 = tL_forumTopic2.id;
                                                }
                                            } else {
                                                z16 = z24;
                                            }
                                            equals = z16;
                                            z7 = equals;
                                            if (cm3.n(hh7Var6.k.guestchat_via_from) != cm3.n(hh7Var2.k.guestchat_via_from)) {
                                            }
                                        } else {
                                            if (nee.D(qx1Var.f) || nee.B(qx1Var.f)) {
                                                if (!hh7Var2.j4() && !hh7Var6.j4()) {
                                                }
                                                z7 = false;
                                                if (cm3.n(hh7Var6.k.guestchat_via_from) != cm3.n(hh7Var2.k.guestchat_via_from)) {
                                                }
                                            } else {
                                                if (qx1Var.k4 == 7) {
                                                }
                                                if (cm3.n(hh7Var6.k.guestchat_via_from) != cm3.n(hh7Var2.k.guestchat_via_from)) {
                                                }
                                            }
                                            z7 = equals;
                                            if (cm3.n(hh7Var6.k.guestchat_via_from) != cm3.n(hh7Var2.k.guestchat_via_from)) {
                                            }
                                        }
                                        equals = false;
                                        z7 = equals;
                                        if (cm3.n(hh7Var6.k.guestchat_via_from) != cm3.n(hh7Var2.k.guestchat_via_from)) {
                                        }
                                    }
                                }
                            } else {
                                z15 = true;
                                if (z15) {
                                }
                                if (z7) {
                                }
                            }
                        }
                        z15 = false;
                        if (z15) {
                        }
                        if (z7) {
                        }
                    }
                    if (xg2.T(qx1Var.e) && qx1Var.e.megagroup && hh7Var2.d1() <= 0 && (messageFwdHeader = hh7Var2.k.fwd_from) != null && (messageFwdHeader.saved_from_peer instanceof TLRPC.TL_peerChannel)) {
                        if (!z6) {
                            z7 = false;
                        }
                        if (!z8) {
                            z5 = false;
                        }
                    }
                    if (!z6 && (message = hh7Var2.k) != null && message.paid_message_stars > 0) {
                        z7 = false;
                    }
                    boolean z25 = false;
                    hh7Var2.u6(false);
                    if (D7 != null) {
                        ArrayList arrayList8 = D7.d;
                        int i28 = 0;
                        while (i28 < arrayList8.size()) {
                            ((hh7) arrayList8.get(i28)).u6(z25);
                            i28++;
                            z25 = false;
                        }
                    }
                    if (!qx1Var.zb) {
                        z10 = z5;
                        z11 = z7;
                    } else {
                        if (D7 != null) {
                            z12 = true;
                            z10 = false;
                            z11 = false;
                            vf2Var.setShowTopic(z12);
                            vf2Var.N3(hh7Var2, D7, z10, z11, z9, z23);
                            vf2Var.setSpoilersSuppressed(qx1Var.E0.getScrollState() == 0);
                            vf2Var.setHighlighted(qx1Var.k8 == Integer.MAX_VALUE && hh7Var2.i1() == qx1Var.k8);
                            if (vf2Var.D6) {
                                if (qx1Var.o8 != null) {
                                    long currentTimeMillis = System.currentTimeMillis();
                                    vf2Var.J3(true, qx1Var.r8, qx1Var.o8, qx1Var.m8 || currentTimeMillis - qx1Var.n8 < 200);
                                    if (qx1Var.m8) {
                                        qx1Var.n8 = currentTimeMillis;
                                    }
                                    qx1Var.m8 = false;
                                } else {
                                    Integer num = qx1Var.p8;
                                    if (num != null) {
                                        vf2Var.H3(num.intValue());
                                    } else {
                                        byte[] bArr = qx1Var.q8;
                                        if (bArr != null) {
                                            vf2Var.F3(bArr);
                                        }
                                    }
                                }
                                if (qx1Var.k8 != Integer.MAX_VALUE) {
                                    qx1Var.Uc();
                                }
                                indexOf = arrayList3.indexOf(hh7Var2);
                                if (indexOf != -1) {
                                    if (hh7Var2.D == 5 && (sVar = qx1Var.u3) != null && sVar.getTextureView() != null) {
                                        qo1 qo1Var = qx1Var.N7;
                                        if (qo1Var != null) {
                                            an.r(qo1Var);
                                            qx1Var.N7 = null;
                                        }
                                        vf2Var.getViewTreeObserver().addOnPreDrawListener(new wv1(this, vf2Var, (byte) 0));
                                    } else if ((hh7Var2.W2() && !hh7Var2.S2()) || ((dh7Var = hh7Var2.N1) != null && dh7Var.h)) {
                                        if (!hh7Var2.N1.h || (du1Var = qx1Var.e0) == null || du1Var.P0 == null) {
                                            vf2Var.getViewTreeObserver().addOnPreDrawListener(new wv1(this, vf2Var, (byte) 1));
                                        } else {
                                            aVar = ((e) qx1Var).actionBar;
                                            if (aVar.getVisibility() == 0) {
                                                aVar2 = ((e) qx1Var).actionBar;
                                                int translationY = (int) aVar2.getTranslationY();
                                                aVar3 = ((e) qx1Var).actionBar;
                                                int measuredHeight = aVar3.getMeasuredHeight() + translationY;
                                                ou1 ou1Var = qx1Var.H1;
                                                int currentHeight = measuredHeight + (ou1Var != null ? ou1Var.getCurrentHeight() : 0);
                                                bu1 bu1Var = qx1Var.I1;
                                                int currentHeight2 = currentHeight + (bu1Var != null ? bu1Var.getCurrentHeight() : 0);
                                                z13 = ((e) qx1Var).inPreviewMode;
                                                i10 = (z13 ? an.m : 0) + currentHeight2;
                                            } else {
                                                i10 = 0;
                                            }
                                            float f = i10 + qx1Var.Z9;
                                            float height = qx1Var.fragmentView == null ? 0.0f : r8.getHeight();
                                            hj7 hj7Var = qx1Var.e0.P0;
                                            Rect rect = hj7Var.B0;
                                            if (!hj7Var.x0) {
                                                hj7Var.r = true;
                                                hj7Var.x0 = true;
                                                yi7 yi7Var = hj7Var.a0;
                                                if (yi7Var != null) {
                                                    yi7Var.invalidate();
                                                }
                                                y12 y12Var = hj7Var.Z;
                                                if (y12Var != null) {
                                                    y12Var.invalidate();
                                                }
                                                if (hj7Var.T != null) {
                                                    hj7Var.y0 = vf2Var;
                                                    vf2Var.setVisibility(4);
                                                    hj7Var.z0 = f;
                                                    hj7Var.A0 = height;
                                                    vf2 vf2Var2 = hj7Var.T;
                                                    vf2 vf2Var3 = hj7Var.y0;
                                                    vf2Var2.l6 = vf2Var3.l6;
                                                    vf2Var2.u6 = vf2Var3.u6;
                                                    vf2Var2.n6 = vf2Var3.n6;
                                                    vf2Var2.p6 = vf2Var3.p6;
                                                    vf2Var2.r6 = vf2Var3.r6;
                                                    vf2Var2.t6 = vf2Var3.t6;
                                                    vf2Var2.M3(vf2Var.getMessageObject(), null, vf2Var.V2(), vf2Var.W2(), vf2Var.M2());
                                                    cg2 transitionParams = hj7Var.T.getTransitionParams();
                                                    transitionParams.h = hj7Var.T.getTransitionParams().a();
                                                    Rect rect2 = transitionParams.E0;
                                                    transitionParams.N1 = 0.0f;
                                                    if (hj7Var.T.getTransitionParams().E0.left == hj7Var.T.getBackgroundDrawableLeft() && rect2.top == hj7Var.T.getBackgroundDrawableTop() && rect2.bottom == hj7Var.T.getBackgroundDrawableBottom()) {
                                                        b = 1;
                                                    } else {
                                                        rect.bottom = -(hj7Var.T.getBackgroundDrawableBottom() - rect2.bottom);
                                                        rect.top = -(hj7Var.T.getBackgroundDrawableTop() - rect2.top);
                                                        if (vf2Var.getMessageObject().a4()) {
                                                            rect.left = -(hj7Var.T.getBackgroundDrawableLeft() - rect2.left);
                                                            rect.right = 0;
                                                        } else {
                                                            rect.left = 0;
                                                            rect.right = hj7Var.T.getBackgroundDrawableRight() - rect2.right;
                                                        }
                                                        b = 1;
                                                        transitionParams.x0 = true;
                                                    }
                                                    int i29 = hj7Var.T.ad;
                                                } else {
                                                    b = 1;
                                                }
                                                hj7Var.c(new si7(hj7Var, b), false);
                                                hj7Var.I.invalidate();
                                                q28.f(hj7Var.c).n(hj7Var, q28.A3);
                                            }
                                            qx1Var.e0.P0 = null;
                                        }
                                    }
                                    arrayList3.remove(indexOf);
                                    du1 du1Var2 = qx1Var.e0;
                                    Runnable runnable = du1Var2.j0;
                                    if (runnable != null) {
                                        an.r(runnable);
                                        z14 = true;
                                        du1Var2.k0 = true;
                                        du1Var2.j0.run();
                                        du1Var2.j0 = null;
                                    } else {
                                        z14 = true;
                                    }
                                    qx1Var.e0.U0(z14);
                                }
                                if (!hashMap.isEmpty() && hashMap.containsKey(hh7Var2.I0())) {
                                    hashMap.remove(hh7Var2.I0());
                                    qt1Var = qx1Var.F0;
                                    if (qt1Var != null) {
                                        ud2 ud2Var = qx1Var.l1;
                                        qt1Var.O = qo9Var;
                                        qt1Var.P = ud2Var;
                                        r13 = 0;
                                        qt1Var.N = false;
                                        if (vf2Var.Nb) {
                                            vf2Var.Nb = r13;
                                            vf2Var.setVisibility(r13);
                                        }
                                        qx1Var.kc(vf2Var);
                                    }
                                }
                                r13 = 0;
                                if (vf2Var.Nb) {
                                }
                                qx1Var.kc(vf2Var);
                            }
                            if (qx1Var.k4 == 7 && qx1Var.N3 != null && (str2 = qx1Var.M3) != null) {
                                vf2Var.I3(str2);
                            }
                            if (qx1Var.k8 != Integer.MAX_VALUE) {
                            }
                            indexOf = arrayList3.indexOf(hh7Var2);
                            if (indexOf != -1) {
                            }
                            if (!hashMap.isEmpty()) {
                                hashMap.remove(hh7Var2.I0());
                                qt1Var = qx1Var.F0;
                                if (qt1Var != null) {
                                }
                            }
                            r13 = 0;
                            if (vf2Var.Nb) {
                            }
                            qx1Var.kc(vf2Var);
                        }
                        z11 = z5;
                        z10 = z7;
                    }
                    z12 = true;
                    vf2Var.setShowTopic(z12);
                    vf2Var.N3(hh7Var2, D7, z10, z11, z9, z23);
                    vf2Var.setSpoilersSuppressed(qx1Var.E0.getScrollState() == 0);
                    vf2Var.setHighlighted(qx1Var.k8 == Integer.MAX_VALUE && hh7Var2.i1() == qx1Var.k8);
                    if (vf2Var.D6) {
                    }
                    if (qx1Var.k4 == 7) {
                        vf2Var.I3(str2);
                    }
                    if (qx1Var.k8 != Integer.MAX_VALUE) {
                    }
                    indexOf = arrayList3.indexOf(hh7Var2);
                    if (indexOf != -1) {
                    }
                    if (!hashMap.isEmpty()) {
                    }
                    r13 = 0;
                    if (vf2Var.Nb) {
                    }
                    qx1Var.kc(vf2Var);
                }
                z3 = false;
                vf2Var.w6 = z3;
                i5 = qx1Var.k4;
                if (i5 != 1) {
                }
                arrayList = arrayList4;
                j = 0;
                vf2Var.z6 = j;
                if (i5 == 7) {
                }
                vf2Var.A6 = nee.B(qx1Var.f);
                vf2Var.B6 = qx1Var.k4 == 2;
                vf2Var.e7 = qx1Var.a8();
                vf2Var.f7 = qx1Var.p8();
                vf2Var.g7 = qx1Var.o8();
                vf2Var.h7 = qx1Var.w7();
                vf2Var.i7 = qx1Var.x7();
                if (hh7Var2.C4()) {
                }
                int i222 = i15 + 2;
                if (D7 != null) {
                }
                int d22 = d(i6);
                d = d(i7);
                d(i222);
                if (hh7Var2.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) {
                }
                i8 = i7;
                arrayList2 = arrayList;
                z8 = z4;
                i9 = i8 - this.N;
                if (i9 >= 0) {
                }
                z9 = true;
                int i272 = this.N;
                if (i15 == i272) {
                }
                if (d == qo9Var.f) {
                }
                if (xg2.T(qx1Var.e)) {
                    if (!z6) {
                    }
                    if (!z8) {
                    }
                }
                if (!z6) {
                    z7 = false;
                }
                boolean z252 = false;
                hh7Var2.u6(false);
                if (D7 != null) {
                }
                if (!qx1Var.zb) {
                }
                z12 = true;
                vf2Var.setShowTopic(z12);
                vf2Var.N3(hh7Var2, D7, z10, z11, z9, z23);
                vf2Var.setSpoilersSuppressed(qx1Var.E0.getScrollState() == 0);
                vf2Var.setHighlighted(qx1Var.k8 == Integer.MAX_VALUE && hh7Var2.i1() == qx1Var.k8);
                if (vf2Var.D6) {
                }
                if (qx1Var.k4 == 7) {
                }
                if (qx1Var.k8 != Integer.MAX_VALUE) {
                }
                indexOf = arrayList3.indexOf(hh7Var2);
                if (indexOf != -1) {
                }
                if (!hashMap.isEmpty()) {
                }
                r13 = 0;
                if (vf2Var.Nb) {
                }
                qx1Var.kc(vf2Var);
            }
        }
        z2 = false;
        vf2Var.v6 = z2;
        if (qx1Var.k4 == 0) {
        }
        z3 = false;
        vf2Var.w6 = z3;
        i5 = qx1Var.k4;
        if (i5 != 1) {
        }
        arrayList = arrayList4;
        j = 0;
        vf2Var.z6 = j;
        if (i5 == 7) {
        }
        vf2Var.A6 = nee.B(qx1Var.f);
        vf2Var.B6 = qx1Var.k4 == 2;
        vf2Var.e7 = qx1Var.a8();
        vf2Var.f7 = qx1Var.p8();
        vf2Var.g7 = qx1Var.o8();
        vf2Var.h7 = qx1Var.w7();
        vf2Var.i7 = qx1Var.x7();
        if (hh7Var2.C4()) {
        }
        int i2222 = i15 + 2;
        if (D7 != null) {
        }
        int d222 = d(i6);
        d = d(i7);
        d(i2222);
        if (hh7Var2.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) {
        }
        i8 = i7;
        arrayList2 = arrayList;
        z8 = z4;
        i9 = i8 - this.N;
        if (i9 >= 0) {
        }
        z9 = true;
        int i2722 = this.N;
        if (i15 == i2722) {
        }
        if (d == qo9Var.f) {
        }
        if (xg2.T(qx1Var.e)) {
        }
        if (!z6) {
        }
        boolean z2522 = false;
        hh7Var2.u6(false);
        if (D7 != null) {
        }
        if (!qx1Var.zb) {
        }
        z12 = true;
        vf2Var.setShowTopic(z12);
        vf2Var.N3(hh7Var2, D7, z10, z11, z9, z23);
        vf2Var.setSpoilersSuppressed(qx1Var.E0.getScrollState() == 0);
        vf2Var.setHighlighted(qx1Var.k8 == Integer.MAX_VALUE && hh7Var2.i1() == qx1Var.k8);
        if (vf2Var.D6) {
        }
        if (qx1Var.k4 == 7) {
        }
        if (qx1Var.k8 != Integer.MAX_VALUE) {
        }
        indexOf = arrayList3.indexOf(hh7Var2);
        if (indexOf != -1) {
        }
        if (!hashMap.isEmpty()) {
        }
        r13 = 0;
        if (vf2Var.Nb) {
        }
        qx1Var.kc(vf2Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v12, types: [tv1, ys0] */
    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        int i3;
        uv1 uv1Var;
        int i4;
        View view2;
        int i5;
        wd2 wd2Var = wd2.P[i];
        wd2 wd2Var2 = wd2.a;
        qx1 qx1Var = this.U;
        if (wd2Var == wd2Var2) {
            i5 = ((e) qx1Var).currentAccount;
            vf2 vf2Var = new vf2(this.h, i5, true, qx1Var.lb, qx1Var.Na);
            vf2Var.setResourcesProvider(qx1Var.Na);
            ax1 ax1Var = qx1Var.Fd;
            if (ax1Var == null) {
                ax1Var = new ax1(qx1Var);
                qx1Var.Fd = ax1Var;
            }
            vf2Var.setDelegate(ax1Var);
            vf2Var.vc = qx1Var.Zc;
            view = vf2Var;
            if (qx1Var.h == null) {
                vf2Var.setAllowAssistant(true);
                view = vf2Var;
            }
        } else {
            boolean b = wd2Var.b();
            Context context = this.h;
            if (b) {
                yn1 x = yn1.x(context, wd2Var, true, qx1Var.Na);
                x.setAlwaysVisibleToUser(true);
                x.setInvalidateColors(true);
                x.setDelegate(new sv1(this));
                view = x;
            } else {
                if (wd2Var == wd2.c) {
                    gj2 gj2Var = new gj2(context, qx1Var.Na);
                    view2 = gj2Var;
                    if (!pwa.B0) {
                        hrd.X(gj2Var.getTextView(), fqd.qf, qx1Var.Na);
                        hrd.x(gj2Var.getBackgroundLayout(), gj2Var.getBackgroundLayout().getBackground(), fqd.rf, qx1Var.Na, PorterDuff.Mode.MULTIPLY);
                        view2 = gj2Var;
                    }
                } else {
                    if (wd2Var == wd2.d) {
                        i4 = ((e) qx1Var).currentAccount;
                        ?? tv1Var = new tv1(this, context, i4, qx1Var.Na);
                        tv1Var.setDelegate(new te1((Object) this, (byte) 12));
                        uv1Var = tv1Var;
                    } else if (wd2Var == wd2.e) {
                        view2 = new ye2(context, qx1Var.Na);
                    } else if (wd2Var == wd2.h) {
                        i3 = ((e) qx1Var).currentAccount;
                        view2 = new iee(i3, qx1Var.Na, context);
                    } else if (wd2Var == wd2.n) {
                        view2 = new yn1(qx1Var.Na, context, false);
                    } else if (wd2Var == wd2.r) {
                        i2 = ((e) qx1Var).currentAccount;
                        uv1Var = new uv1(this, context, i2, qx1Var.Na);
                    } else if (wd2Var == wd2.s) {
                        dg2 dg2Var = new dg2(context, qx1Var.Na);
                        ax1 ax1Var2 = qx1Var.Fd;
                        if (ax1Var2 == null) {
                            ax1Var2 = new ax1(qx1Var);
                            qx1Var.Fd = ax1Var2;
                        }
                        dg2Var.setDelegate(ax1Var2);
                        view2 = dg2Var;
                    } else {
                        view = null;
                    }
                    view = uv1Var;
                }
                view = view2;
            }
        }
        return cz6.h(view, view, -1, -2);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x023d  */
    @Override // un9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y(qo9 qo9Var) {
        TLRPC.Message message;
        boolean z;
        boolean z2;
        a aVar;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        String str;
        String c2;
        hp7 hp7Var;
        qx1 qx1Var = this.U;
        View view = qo9Var.a;
        if (p2g.c(view)) {
            qx1Var.Y7();
        }
        boolean z8 = view instanceof vf2;
        boolean z9 = true;
        if (z8) {
            vf2 vf2Var = (vf2) view;
            hh7 messageObject = vf2Var.getMessageObject();
            vf2Var.e7 = qx1Var.a8();
            vf2Var.f7 = qx1Var.p8();
            vf2Var.g7 = qx1Var.o8();
            vf2Var.h7 = qx1Var.w7();
            vf2Var.i7 = qx1Var.x7();
            vf2Var.a4(-1, true, false);
            hh7 hh7Var = qx1Var.Z3;
            if (hh7Var != null && hh7Var.U(messageObject)) {
                vf2Var.a4(qx1Var.a4 ? 1 : 0, false, false);
            }
            if (messageObject.Q2() && (c2 = messageObject.c2()) != null && (hp7Var = (hp7) qx1Var.getMessagesController().H3.get(c2.replace("️", ""))) != null) {
                MediaController mediaController = qx1Var.getMediaController();
                k5 accountInstance = qx1Var.getAccountInstance();
                mediaController.getClass();
                Utilities.d.b(new fi((Object) mediaController, (Object) hp7Var, (Object) accountInstance, z9, (byte) 23));
            }
            if (messageObject.u6(false)) {
                vf2Var.N3(messageObject, vf2Var.getCurrentMessagesGroup(), vf2Var.V2(), vf2Var.W2(), vf2Var.M2(), vf2Var.Q2());
            } else {
                ch7 currentMessagesGroup = vf2Var.getCurrentMessagesGroup();
                if (currentMessagesGroup != null) {
                    ArrayList arrayList = currentMessagesGroup.d;
                    for (int i = 0; i < arrayList.size(); i++) {
                        ((hh7) arrayList.get(i)).u6(false);
                    }
                }
            }
            aVar = ((e) qx1Var).actionBar;
            if (aVar.D() || qx1Var.m8()) {
                qx1Var.m8 = false;
                qx1Var.n8 = 0L;
                qx1Var.o8 = null;
                ArrayList arrayList2 = qx1Var.t4;
                vf2Var.z3(arrayList2 == null || !arrayList2.contains(messageObject), false);
                int i2 = hh7.E0(messageObject.k) == qx1Var.q6 ? 0 : 1;
                if (qx1Var.t6[i2].indexOfKey(messageObject.i1()) >= 0) {
                    qx1Var.Rb(messageObject, vf2Var, i2, false);
                    z3 = true;
                } else {
                    vf2Var.setDrawSelectionBackground(false);
                    vf2Var.B3(false, false, false);
                    z3 = false;
                }
                z4 = true;
                z5 = z3;
            } else {
                vf2Var.setDrawSelectionBackground(false);
                vf2Var.B3(false, false, false);
                vf2Var.z3(false, false);
                z5 = false;
                z4 = false;
            }
            vf2Var.A3(!z4, z4 && z5);
            if (qx1Var.k4 != 7 || qx1Var.N3 == null || (str = qx1Var.M3) == null) {
                gu1 gu1Var = qx1Var.k3;
                if (gu1Var != null && gu1Var.getVisibility() == 0) {
                    if (qx1Var.getMediaDataController().f1[hh7.E0(messageObject.k) == qx1Var.i7 ? (char) 1 : (char) 0].indexOfKey(messageObject.i1()) >= 0 && qx1Var.getMediaDataController().h1 != null) {
                        vf2Var.I3(qx1Var.getMediaDataController().h1);
                    }
                }
                vf2Var.I3(null);
            } else {
                vf2Var.I3(str);
            }
            z6 = ((e) qx1Var).inPreviewMode;
            if (!z6 || !vf2Var.D6) {
                if (qx1Var.k8 != Integer.MAX_VALUE) {
                    if (vf2Var.getMessageObject() == null || vf2Var.getMessageObject().i1() != qx1Var.k8) {
                        if (vf2Var.getCurrentMessagesGroup() != null) {
                            ch7 currentMessagesGroup2 = vf2Var.getCurrentMessagesGroup();
                            int i3 = qx1Var.k8;
                            ArrayList arrayList3 = currentMessagesGroup2.d;
                            for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                                hh7 hh7Var2 = (hh7) arrayList3.get(i4);
                                if (hh7Var2 == null || hh7Var2.i1() != i3) {
                                }
                            }
                        }
                    }
                    z7 = true;
                    vf2Var.setHighlighted(z7);
                    if (vf2Var.D6) {
                        if (qx1Var.o8 != null) {
                            long currentTimeMillis = System.currentTimeMillis();
                            if (!vf2Var.J3(true, qx1Var.r8, qx1Var.o8, qx1Var.m8 || currentTimeMillis - qx1Var.n8 < 200) && qx1Var.l8) {
                                w51.b0(qx1Var).Q(R.raw.error, 36, oo6.M0(2131745999, null)).k(true);
                            }
                            qx1Var.l8 = false;
                            if (qx1Var.m8) {
                                qx1Var.n8 = currentTimeMillis;
                            }
                            qx1Var.m8 = false;
                        } else {
                            Integer num = qx1Var.p8;
                            if (num != null) {
                                vf2Var.H3(num.intValue());
                            } else {
                                byte[] bArr = qx1Var.q8;
                                if (bArr != null) {
                                    vf2Var.F3(bArr);
                                }
                            }
                        }
                    }
                    if (qx1Var.k8 != Integer.MAX_VALUE) {
                        qx1Var.Uc();
                    }
                }
                z7 = false;
                vf2Var.setHighlighted(z7);
                if (vf2Var.D6) {
                }
                if (qx1Var.k8 != Integer.MAX_VALUE) {
                }
            }
        } else if (view instanceof yn1) {
            yn1 yn1Var = (yn1) view;
            yn1Var.H = qx1Var.a8();
            yn1Var.L = qx1Var.p8();
            yn1Var.M = qx1Var.x7();
        } else if (view instanceof gj2) {
            ((gj2) view).getTextView().setTranslationX(qx1Var.x7() / 2.0f);
        }
        int b = qo9Var.b();
        int i5 = this.N;
        if (b < i5 || b >= this.O) {
            return;
        }
        hh7 hh7Var3 = (hh7) (this.P ? this.Q : this.R ? this.T : qx1Var.R6).get(b - i5);
        if (hh7Var3 == null || (message = hh7Var3.k) == null || !message.media_unread || !message.mentioned) {
            return;
        }
        z = ((e) qx1Var).inPreviewMode;
        if (!z && qx1Var.k4 == 0 && !hh7.d5(hh7Var3.k) && !hh7Var3.s4()) {
            int i6 = qx1Var.I6 - 1;
            qx1Var.I6 = i6;
            if (i6 <= 0) {
                qx1Var.I6 = 0;
                qx1Var.J6 = true;
                qx1Var.Bc(false);
            } else {
                qx1Var.C1.c(2, i6, true);
            }
            qx1Var.getMessagesController().A3(xg2.T(qx1Var.e) ? qx1Var.e.id : 0L, hh7Var3.i1(), qx1Var.q6);
            hh7Var3.k.media_unread = false;
        }
        if (z8) {
            vf2 vf2Var2 = (vf2) view;
            z2 = ((e) qx1Var).inPreviewMode;
            if (z2) {
                vf2Var2.setHighlighted(true);
            } else {
                vf2Var2.E3();
            }
        }
    }
}
