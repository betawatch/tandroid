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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class zv1 extends rn9 {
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
    public final /* synthetic */ rx1 U;
    public final Context h;
    public final boolean n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public zv1(rx1 rx1Var, Context context) {
        this.U = rx1Var;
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
        TLRPC.User user = rx1Var.f;
        this.n = user != null && user.bot;
        C(true);
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        return false;
    }

    public final void F(boolean z) {
        rx1 rx1Var = this.U;
        if (zfe.w(rx1Var.f)) {
            if (z) {
                rx1Var.Dd = true;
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

    public final void H(vh7 vh7Var) {
        rx1 rx1Var = this.U;
        int childCount = rx1Var.E0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = rx1Var.E0.getChildAt(i);
            if (childAt instanceof wf2) {
                wf2 wf2Var = (wf2) childAt;
                if (wf2Var.getMessageObject() == vh7Var) {
                    wf2Var.invalidate();
                    return;
                }
            }
        }
    }

    public final boolean I() {
        rx1 rx1Var = this.U;
        return zfe.x(rx1Var.f) && rx1Var.c() == 0 && !rx1Var.Dd && rx1Var.k4 == 0;
    }

    public final void J(boolean z) {
        boolean z2;
        boolean z3;
        rx1 rx1Var = this.U;
        ArrayList arrayList = rx1Var.R6;
        if (a41.a) {
            mk4.b("notify data set changed fragmentOpened=" + rx1Var.l6);
        }
        if (z && rx1Var.l6) {
            yo9 itemAnimator = rx1Var.E0.getItemAnimator();
            rt1 rt1Var = rx1Var.F0;
            if (itemAnimator != rt1Var) {
                rx1Var.E0.setItemAnimator(rt1Var);
            }
        } else {
            rx1Var.E0.setItemAnimator(null);
        }
        N();
        try {
            super.f();
        } catch (Exception e) {
            mk4.g(e, true);
        }
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                break;
            }
            vh7 vh7Var = (vh7) arrayList.get(size);
            if (vh7Var.l0) {
                size--;
            } else {
                TLRPC.Message message = vh7Var.k;
                if (message != null) {
                    TLRPC.MessageAction messageAction = message.action;
                    if ((messageAction instanceof TLRPC.TL_messageActionTopicCreate) || (messageAction instanceof TLRPC.TL_messageActionChannelCreate)) {
                        z2 = true;
                    }
                }
            }
        }
        z2 = false;
        boolean[] zArr = rx1Var.Z6;
        if ((zArr[0] && (rx1Var.i7 == 0 || zArr[1])) || z2) {
            z3 = ((e) rx1Var).fragmentBeginToShow;
            rx1Var.e5(z3);
        }
    }

    public final void K(int i, boolean z) {
        boolean z2;
        vh7 messageObject;
        if (a41.a) {
            StringBuilder sb = new StringBuilder("notify item removed ");
            sb.append(i);
            de9.r(z ? " with thanos effect" : "", sb);
        }
        rx1 rx1Var = this.U;
        z2 = ((e) rx1Var).fragmentBeginToShow;
        pt1 pt1Var = rx1Var.E0;
        if (z2) {
            yo9 itemAnimator = pt1Var.getItemAnimator();
            rt1 rt1Var = rx1Var.F0;
            if (itemAnimator != rt1Var) {
                rx1Var.E0.setItemAnimator(rt1Var);
            }
        } else {
            pt1Var.setItemAnimator(null);
        }
        if (z && rx1Var.F0 != null) {
            yo9 itemAnimator2 = rx1Var.E0.getItemAnimator();
            rt1 rt1Var2 = rx1Var.F0;
            if (itemAnimator2 == rt1Var2) {
                pp9 N = rx1Var.E0.N(i);
                if (N == null) {
                    rt1Var2.getClass();
                } else {
                    rt1Var2.S.add(N);
                    View view = N.a;
                    if ((view instanceof wf2) && (messageObject = ((wf2) view).getMessageObject()) != null) {
                        messageObject.a0 = true;
                    }
                }
            }
        }
        N();
        try {
            super.s(i);
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    public final void L(int i) {
        int i2;
        rx1 rx1Var = this.U;
        ArrayList arrayList = rx1Var.R6;
        if (rx1Var.G0 == null || this.P || this.R) {
            return;
        }
        int i3 = 0;
        if (!rx1Var.W4 && rx1Var.i8 != null) {
            int childCount = rx1Var.E0.getChildCount();
            int i4 = 0;
            while (true) {
                if (i4 >= childCount) {
                    break;
                }
                View childAt = rx1Var.E0.getChildAt(i4);
                if (childAt instanceof wf2) {
                    vh7 messageObject = ((wf2) childAt).getMessageObject();
                    vh7 vh7Var = rx1Var.i8;
                    if (messageObject == vh7Var) {
                        if (arrayList.indexOf(vh7Var) >= 0) {
                            i2 = arrayList.indexOf(rx1Var.i8) + this.N;
                            i3 = rx1Var.r7(childAt);
                        }
                    }
                }
                i4++;
            }
        }
        i2 = -1;
        g(i);
        if (i2 != -1) {
            rx1Var.G0.g1(i2, i3);
        }
    }

    public final wf2 M(vh7 vh7Var, boolean z, boolean z2) {
        rx1 rx1Var = this.U;
        if (z) {
            int childCount = rx1Var.E0.getChildCount();
            int i = 0;
            while (i < childCount) {
                View childAt = rx1Var.E0.getChildAt(i);
                if (childAt instanceof wf2) {
                    wf2 wf2Var = (wf2) childAt;
                    if (wf2Var.getMessageObject() == vh7Var && TextUtils.equals(wf2Var.F5, wf2Var.W5.k.post_author)) {
                        wf2Var.N3(vh7Var, wf2Var.getCurrentMessagesGroup(), wf2Var.V2(), wf2Var.W2(), wf2Var.M2(), wf2Var.Q2());
                        return wf2Var;
                    }
                }
                i++;
                vh7Var = vh7Var;
            }
        }
        vh7 vh7Var2 = vh7Var;
        int indexOf = (this.P ? this.Q : this.R ? this.T : rx1Var.R6).indexOf(vh7Var2);
        if (indexOf == -1) {
            return null;
        }
        if (!z2) {
            L(this.N + indexOf);
            return null;
        }
        int i2 = rx1.ae;
        rx1.ae = i2 + 1;
        vh7Var2.m1 = i2;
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
        rx1 rx1Var = this.U;
        boolean[] zArr = rx1Var.Z6;
        this.r = 0;
        ArrayList arrayList = this.P ? this.Q : this.R ? this.T : rx1Var.R6;
        if (rx1Var.k4 == 3 && rx1Var.yb) {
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
            TLRPC.User user4 = rx1Var.f;
            if (user4 != null && !zfe.v(user4) && !zfe.B(rx1Var.f)) {
                TLRPC.PeerSettings F13 = rx1Var.getMessagesController().F1(rx1Var.f.id);
                int i4 = ufe.U;
                if (F13 != null && ((F13.phone_country != null || F13.registration_month != null) && !kq7.O2(rx1Var.f) && rx1Var.k4 == 0)) {
                    int i5 = this.r;
                    this.r = i5 + 1;
                    this.H = i5;
                    return;
                }
            }
            if (zfe.B(rx1Var.f) || ((user = rx1Var.f) != null && user.bot && !kq7.O2(user) && rx1Var.k4 == 0)) {
                int i6 = this.r;
                this.r = i6 + 1;
                this.x = i6;
                return;
            }
            return;
        }
        if (!this.R) {
            boolean[] zArr2 = rx1Var.b7;
            if (((!zArr2[0] || (rx1Var.i7 != 0 && !zArr2[1])) && !rx1Var.c7) || rx1Var.Lb) {
                int i7 = this.r;
                this.r = i7 + 1;
                this.J = i7;
                int i8 = this.r;
                this.N = i8;
                int size = arrayList.size() + i8;
                this.r = size;
                this.O = size;
                user2 = rx1Var.f;
                if (user2 != null && !zfe.v(user2) && !zfe.B(rx1Var.f)) {
                    F1 = rx1Var.getMessagesController().F1(rx1Var.f.id);
                    int i9 = ufe.U;
                    if (F1 != null && ((F1.phone_country != null || F1.registration_month != null) && !kq7.O2(rx1Var.f) && rx1Var.k4 == 0 && zArr[0])) {
                        F12 = rx1Var.getMessagesController().F1(rx1Var.f.id);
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
                                i = rx1Var.k4;
                                if (i == 9) {
                                    int i14 = this.r;
                                    this.s = i14;
                                    this.r = i14 + 2;
                                    this.w = i14 + 1;
                                }
                                if (i == 5 && !pi9.g(rx1Var.j4)) {
                                    int i15 = this.r;
                                    this.r = i15 + 1;
                                    this.s = i15;
                                }
                                if (!this.R ? !(zArr[0] && (rx1Var.i7 == 0 || zArr[1])) && (an.S1() || rx1Var.z4 || rx1Var.f != null) : !this.S) {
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
                        i = rx1Var.k4;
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
                if ((!zfe.B(rx1Var.f) || ((user3 = rx1Var.f) != null && user3.bot && !kq7.O2(user3) && rx1Var.k4 == 0)) && zArr[0]) {
                    int i18 = this.r;
                    this.r = i18 + 1;
                    this.x = i18;
                }
                i = rx1Var.k4;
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
        user2 = rx1Var.f;
        if (user2 != null) {
            F1 = rx1Var.getMessagesController().F1(rx1Var.f.id);
            int i92 = ufe.U;
            if (F1 != null) {
                F12 = rx1Var.getMessagesController().F1(rx1Var.f.id);
                i2 = F12.name_change_date;
                if (i2 != 0) {
                }
                if (F12.photo_change_date != 0) {
                }
                int i1322 = this.r;
                this.r = i1322 + 1;
                this.H = i1322;
                i = rx1Var.k4;
                if (i == 9) {
                }
                if (i == 5) {
                }
                if (this.R) {
                }
            }
        }
        if (!zfe.B(rx1Var.f)) {
        }
        int i182 = this.r;
        this.r = i182 + 1;
        this.x = i182;
        i = rx1Var.k4;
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

    @Override // to9
    public final int b() {
        this.y = -5;
        rx1 rx1Var = this.U;
        fv6 fv6Var = rx1Var.C8;
        if (rx1Var.j6.get(rx1Var.w4, 0) == 0) {
            return this.r;
        }
        TLRPC.User user = rx1Var.f;
        if (user == null || !user.bot || rx1Var.k4 != 0 || ((fv6Var.m() <= 0 || (((TL_bots.BotInfo) fv6Var.f(rx1Var.f.id)).description == null && ((TL_bots.BotInfo) fv6Var.f(rx1Var.f.id)).description_photo == null && ((TL_bots.BotInfo) fv6Var.f(rx1Var.f.id)).description_document == null)) && !zfe.B(rx1Var.f) && !zfe.w(rx1Var.f))) {
            return 0;
        }
        this.y = 0;
        return 1;
    }

    @Override // to9
    public final long c(int i) {
        rx1 rx1Var = this.U;
        if (rx1Var.j6.get(rx1Var.w4, 0) != 0 && i == this.y) {
            return 1L;
        }
        ArrayList arrayList = this.P ? this.Q : this.R ? this.T : rx1Var.R6;
        if (i >= this.N && i < this.O) {
            return ((vh7) arrayList.get(i - r1)).m1;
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

    @Override // to9
    public final int d(int i) {
        rx1 rx1Var = this.U;
        if (rx1Var.j6.get(rx1Var.w4, 0) != 0 && i == this.y) {
            xd2 xd2Var = xd2.a;
            return 3;
        }
        if (i == this.s || i == this.w) {
            xd2 xd2Var2 = xd2.a;
            return 1;
        }
        int i2 = this.N;
        if (i >= i2 && i < this.O) {
            return xd2.c((vh7) (this.P ? this.Q : this.R ? this.T : rx1Var.R6).get(i - i2)).ordinal();
        }
        if (i == this.x) {
            xd2 xd2Var3 = xd2.a;
            return 3;
        }
        if (i == this.H) {
            xd2 xd2Var4 = xd2.a;
            return 6;
        }
        if (i == this.L || i == this.K) {
            xd2 xd2Var5 = xd2.a;
            return 7;
        }
        if (i == this.M) {
            xd2 xd2Var6 = xd2.a;
            return 8;
        }
        xd2 xd2Var7 = xd2.a;
        return 4;
    }

    @Override // rn9, to9
    public final void f() {
        J(false);
    }

    @Override // rn9, to9
    public final void g(int i) {
        boolean z;
        if (a41.a) {
            mk4.b("notify item changed " + i);
        }
        rx1 rx1Var = this.U;
        z = ((e) rx1Var).fragmentBeginToShow;
        if (!z || rx1Var.g1) {
            rx1Var.E0.setItemAnimator(null);
        } else {
            yo9 itemAnimator = rx1Var.E0.getItemAnimator();
            rt1 rt1Var = rx1Var.F0;
            if (itemAnimator != rt1Var) {
                rx1Var.E0.setItemAnimator(rt1Var);
            }
        }
        N();
        try {
            super.g(i);
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // rn9, to9
    public final void i(int i) {
        boolean z;
        if (a41.a) {
            mk4.b("notify item inserted " + i);
        }
        rx1 rx1Var = this.U;
        z = ((e) rx1Var).fragmentBeginToShow;
        pt1 pt1Var = rx1Var.E0;
        if (z) {
            yo9 itemAnimator = pt1Var.getItemAnimator();
            rt1 rt1Var = rx1Var.F0;
            if (itemAnimator != rt1Var) {
                rx1Var.E0.setItemAnimator(rt1Var);
            }
        } else {
            pt1Var.setItemAnimator(null);
        }
        N();
        try {
            super.i(i);
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // to9
    public final void j(int i, int i2) {
        boolean z;
        if (a41.a) {
            mk4.b("notify item moved" + i + ":" + i2);
        }
        rx1 rx1Var = this.U;
        z = ((e) rx1Var).fragmentBeginToShow;
        pt1 pt1Var = rx1Var.E0;
        if (z) {
            yo9 itemAnimator = pt1Var.getItemAnimator();
            rt1 rt1Var = rx1Var.F0;
            if (itemAnimator != rt1Var) {
                rx1Var.E0.setItemAnimator(rt1Var);
            }
        } else {
            pt1Var.setItemAnimator(null);
        }
        N();
        try {
            super.j(i, i2);
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // rn9, to9
    public final void m(int i, int i2) {
        boolean z;
        if (a41.a) {
            mk4.b("notify item range changed " + i + ":" + i2);
        }
        rx1 rx1Var = this.U;
        z = ((e) rx1Var).fragmentBeginToShow;
        pt1 pt1Var = rx1Var.E0;
        if (z) {
            yo9 itemAnimator = pt1Var.getItemAnimator();
            rt1 rt1Var = rx1Var.F0;
            if (itemAnimator != rt1Var) {
                rx1Var.E0.setItemAnimator(rt1Var);
            }
        } else {
            pt1Var.setItemAnimator(null);
        }
        N();
        try {
            super.m(i, i2);
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // rn9, to9
    public final void p(int i, int i2) {
        boolean z;
        int i3;
        int i4;
        rx1 rx1Var = this.U;
        ArrayList arrayList = rx1Var.R6;
        if (a41.a) {
            mk4.b("notify item range inserted " + i + ":" + i2);
        }
        z = ((e) rx1Var).fragmentBeginToShow;
        pt1 pt1Var = rx1Var.E0;
        if (z) {
            yo9 itemAnimator = pt1Var.getItemAnimator();
            rt1 rt1Var = rx1Var.F0;
            if (itemAnimator != rt1Var) {
                rx1Var.E0.setItemAnimator(rt1Var);
            }
        } else {
            pt1Var.setItemAnimator(null);
        }
        N();
        if (i == 1 && i2 > 0 && (i3 = i + i2) >= (i4 = this.N) && i3 < this.O) {
            vh7 vh7Var = (vh7) arrayList.get(i3 - i4);
            vh7 vh7Var2 = (vh7) arrayList.get((i3 - this.N) - 1);
            if ((rx1Var.e != null && vh7Var.d1() == vh7Var2.d1()) || (rx1Var.f != null && vh7Var.a4() == vh7Var2.a4())) {
                g(i);
            }
        }
        try {
            super.p(i, i2);
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // rn9, to9
    public final void q(int i, int i2) {
        boolean z;
        if (a41.a) {
            mk4.b("notify item range removed" + i + ":" + i2);
        }
        rx1 rx1Var = this.U;
        z = ((e) rx1Var).fragmentBeginToShow;
        pt1 pt1Var = rx1Var.E0;
        if (z) {
            yo9 itemAnimator = pt1Var.getItemAnimator();
            rt1 rt1Var = rx1Var.F0;
            if (itemAnimator != rt1Var) {
                rx1Var.E0.setItemAnimator(rt1Var);
            }
        } else {
            pt1Var.setItemAnimator(null);
        }
        N();
        try {
            super.q(i, i2);
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // rn9, to9
    public final void s(int i) {
        boolean z;
        if (a41.a) {
            mk4.b("notify item removed " + i);
        }
        rx1 rx1Var = this.U;
        z = ((e) rx1Var).fragmentBeginToShow;
        pt1 pt1Var = rx1Var.E0;
        if (z) {
            yo9 itemAnimator = pt1Var.getItemAnimator();
            rt1 rt1Var = rx1Var.F0;
            if (itemAnimator != rt1Var) {
                rx1Var.E0.setItemAnimator(rt1Var);
            }
        } else {
            pt1Var.setItemAnimator(null);
        }
        N();
        try {
            super.s(i);
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:125:0x024a, code lost:
    
        if (r4.c5.containsKey(java.lang.Integer.valueOf(((vh7) r8.get(0)).i1())) != false) goto L138;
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
    
        if (vh7.F1(r5.k.peer_id) == vh7.F1(r8.k.peer_id)) goto L414;
     */
    /* JADX WARN: Code restructure failed: missing block: B:281:0x06a4, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:287:0x064b, code lost:
    
        if (r8.Y1() == r5.Y1()) goto L414;
     */
    /* JADX WARN: Code restructure failed: missing block: B:305:0x06a2, code lost:
    
        if (vh7.F1(r2) == vh7.F1(r5.k.fwd_from.from_id)) goto L414;
     */
    /* JADX WARN: Code restructure failed: missing block: B:448:0x0966, code lost:
    
        if (r4.F0 == null) goto L570;
     */
    /* JADX WARN: Code restructure failed: missing block: B:500:0x0401, code lost:
    
        if (r4.k4 != 9) goto L275;
     */
    /* JADX WARN: Code restructure failed: missing block: B:509:0x042c, code lost:
    
        if (vh7.F1(r5.k.peer_id) == vh7.F1(r8.k.peer_id)) goto L273;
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
    
        if (vh7.F1(r9) == vh7.F1(r5.k.fwd_from.from_id)) goto L273;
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
    @Override // to9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(pp9 pp9Var, int i) {
        TLRPC.UserFull userFull;
        TLObject tLObject;
        String str;
        ys0 ys0Var;
        int i2;
        int i3;
        int i4;
        vh7 vh7Var;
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
        rt1 rt1Var;
        rh7 rh7Var;
        eu1 eu1Var;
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
        View view = pp9Var.a;
        rx1 rx1Var = this.U;
        fv6 fv6Var = rx1Var.C8;
        ArrayList arrayList3 = rx1Var.P4;
        HashMap hashMap = rx1Var.Q4;
        if (i15 == this.x || i15 == this.y) {
            ys0 ys0Var2 = (ys0) view;
            if (zfe.B(rx1Var.f)) {
                ys0Var = ys0Var2;
                ys0Var.b(false, 0L, qo6.M0(2131745829, null), null, null, null);
            } else {
                TLRPC.User user = rx1Var.f;
                if (user == null || user.id != 489000) {
                    TL_bots.BotInfo botInfo = fv6Var.m() != 0 ? (TL_bots.BotInfo) fv6Var.f(rx1Var.f.id) : null;
                    boolean z21 = (botInfo == null || (TextUtils.isEmpty(botInfo.description) && botInfo.description_photo == null && botInfo.description_document == null)) && zfe.v(rx1Var.f) && (userFull = rx1Var.z8) != null && userFull.bot_manager_id != 0 && rx1Var.f.bot_can_edit;
                    TLRPC.User user2 = rx1Var.f;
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
                        i2 = ((e) rx1Var).currentAccount;
                        str = dm3.k(i2, rx1Var.z8.bot_manager_id);
                    } else {
                        str = null;
                    }
                    ys0Var = ys0Var2;
                    ys0Var.b(true, j4, str5, tLObject, botInfo, str);
                } else {
                    ys0Var = ys0Var2;
                    ys0Var.b(false, 0L, qo6.M0(2131743066, null), null, null, null);
                }
            }
            rx1Var.dd(ys0Var);
            return;
        }
        if (i15 == this.M) {
            ((ir0) view).setDialogId(rx1Var.a());
            return;
        }
        if (i15 == this.H) {
            ufe ufeVar = (ufe) view;
            TLRPC.EncryptedChat encryptedChat = rx1Var.h;
            long a = encryptedChat != null ? encryptedChat.user_id : rx1Var.a();
            ufeVar.b(a, rx1Var.getMessagesController().F1(a));
            return;
        }
        if (i15 == this.J || i15 == this.I) {
            ((ze2) view).setProgressVisible(rx1Var.g7 > 1);
            return;
        }
        if (i15 == this.L) {
            if (rx1Var.getMessagesController().F1(rx1Var.a()) != null) {
                ((zn1) view).setCustomText(qo6.a0(null, null, 2131751717, qo6.N(rx1Var.getConnectionsManager().getCurrentTime() - r0.name_change_date)));
                return;
            }
            return;
        }
        if (i15 == this.K) {
            if (rx1Var.getMessagesController().F1(rx1Var.a()) != null) {
                ((zn1) view).setCustomText(qo6.a0(null, null, 2131751716, qo6.N(rx1Var.getConnectionsManager().getCurrentTime() - r0.photo_change_date)));
                return;
            }
            return;
        }
        if (i15 == this.s) {
            zn1 zn1Var = (zn1) view;
            rx1Var.d6();
            zn1Var.setMessageObject(rx1Var.b4);
            int i16 = rx1Var.k4;
            if (i16 == 3) {
                zn1Var.setCustomText(qo6.M0(2131745456, null));
            } else if (i16 == 5) {
                zn1Var.setCustomText(qo6.M0(2131752614, null));
            } else if (i16 == 9) {
                zn1Var.setCustomText(qo6.M0(2131742239, null));
            }
            zn1Var.setAlpha(1.0f);
            zn1Var.setSpoilersSuppressed(rx1Var.E0.getScrollState() != 0);
            return;
        }
        if (i15 == this.w) {
            zn1 zn1Var2 = (zn1) view;
            rx1Var.e6();
            zn1Var2.setMessageObject(rx1Var.c4);
            zn1Var2.setCustomText(qo6.M0(2131742240, null));
            zn1Var2.setAlpha(1.0f);
            zn1Var2.setSpoilersSuppressed(rx1Var.E0.getScrollState() != 0);
            return;
        }
        int i17 = this.N;
        if (i15 < i17 || i15 >= this.O) {
            return;
        }
        ArrayList arrayList4 = this.P ? this.Q : this.R ? this.T : rx1Var.R6;
        vh7 vh7Var2 = (vh7) arrayList4.get(i15 - i17);
        if (!(view instanceof wf2)) {
            ArrayList arrayList5 = arrayList4;
            if (!(view instanceof zn1)) {
                if (view instanceof hj2) {
                    hj2 hj2Var = (hj2) view;
                    hj2Var.setText(qo6.M0(2131743287, null));
                    hj2Var.getTextView().setTranslationX(rx1Var.x7() / 2.0f);
                    if (rx1Var.c8 != 0) {
                        rx1Var.c8 = 0;
                        return;
                    }
                    return;
                }
                return;
            }
            if ((vh7Var2 == null || !vh7Var2.l0) && (i4 = (i3 = i15 + 1) - this.N) >= 0 && i4 < arrayList5.size()) {
                vh7 vh7Var3 = (vh7) arrayList5.get(i3 - this.N);
                if (vh7Var3 == null || !vh7Var3.l0) {
                    vh7Var = vh7Var3;
                } else {
                    int i18 = i15 + 2;
                    int i19 = i18 - this.N;
                    vh7Var = (i19 < 0 || i19 >= arrayList5.size()) ? null : (vh7) arrayList5.get(i18 - this.N);
                }
                z = vh7Var == null || !(vh7Var2 == null || vh7Var.f2() == vh7Var2.f2());
            } else {
                z = false;
            }
            zn1 zn1Var3 = (zn1) view;
            zn1Var3.H = rx1Var.a8();
            zn1Var3.L = rx1Var.p8();
            zn1Var3.M = rx1Var.x7();
            zn1Var3.I = yg2.c0(rx1Var.e);
            zn1Var3.J = yg2.p0(rx1Var.e);
            zn1Var3.K = zfe.w(rx1Var.f);
            boolean z22 = zn1Var3.N != z;
            zn1Var3.N = z;
            zn1Var3.c0(vh7Var2, z22);
            zn1Var3.setAlpha(1.0f);
            zn1Var3.setShowTopic(true);
            zn1Var3.setSpoilersSuppressed(rx1Var.E0.getScrollState() != 0);
            return;
        }
        wf2 wf2Var = (wf2) view;
        qh7 D7 = rx1Var.D7(vh7Var2);
        wf2Var.l6 = rx1Var.e != null || zfe.D(rx1Var.f) || zfe.B(rx1Var.f) || rx1Var.k4 == 7;
        wf2Var.y.a(false, false);
        wf2Var.m6 = zfe.w(rx1Var.f);
        wf2Var.y6 = rx1Var.m8();
        int i20 = rx1Var.k4;
        wf2Var.n6 = i20 == 3;
        wf2Var.o6 = i20 == 3 && rx1Var.yb;
        TLRPC.User user3 = rx1Var.f;
        wf2Var.p6 = user3 != null && user3.bot;
        wf2Var.q6 = yg2.T(rx1Var.e) && rx1Var.e.megagroup;
        wf2Var.r6 = yg2.c0(rx1Var.e);
        wf2Var.s6 = yg2.p0(rx1Var.e);
        wf2Var.t6 = yg2.c0(rx1Var.e) && rx1Var.B4 && rx1Var.c() == 1;
        wf2Var.u6 = (rx1Var.w4 != 0 || (wf2Var.r6 && rx1Var.B4)) && !wf2Var.s6;
        int i21 = rx1Var.k4;
        if (i21 != 1 && i21 != 9 && yg2.T(rx1Var.e)) {
            TLRPC.Chat chat = rx1Var.e;
            if (chat.has_link && !chat.megagroup) {
                z2 = true;
                wf2Var.v6 = z2;
                if (rx1Var.k4 == 0) {
                    if (!rx1Var.c5.containsKey(Integer.valueOf(vh7Var2.i1()))) {
                        if (D7 != null) {
                            ArrayList arrayList6 = D7.d;
                            if (!arrayList6.isEmpty()) {
                            }
                        }
                    }
                    z3 = true;
                    wf2Var.w6 = z3;
                    i5 = rx1Var.k4;
                    if (i5 != 1 || i5 == 9 || (chatFull = rx1Var.y8) == null) {
                        arrayList = arrayList4;
                        j = 0;
                    } else {
                        arrayList = arrayList4;
                        j = chatFull.linked_chat_id;
                    }
                    wf2Var.z6 = j;
                    if (i5 == 7 || rx1Var.h4 != 1) {
                        wf2Var.A6 = zfe.B(rx1Var.f);
                    } else {
                        wf2Var.A6 = zfe.A(vh7.E0(vh7Var2.k));
                    }
                    wf2Var.B6 = rx1Var.k4 == 2;
                    wf2Var.e7 = rx1Var.a8();
                    wf2Var.f7 = rx1Var.p8();
                    wf2Var.g7 = rx1Var.o8();
                    wf2Var.h7 = rx1Var.w7();
                    wf2Var.i7 = rx1Var.x7();
                    if (vh7Var2.C4()) {
                        an.L(wf2Var, new wd((byte) 10));
                    }
                    int i22 = i15 + 2;
                    if (D7 != null) {
                        ArrayList arrayList7 = D7.e;
                        nh7 e = D7.e(vh7Var2);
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
                    if ((vh7Var2.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && d2 == pp9Var.f) {
                        arrayList2 = arrayList;
                        vh7 vh7Var4 = (vh7) arrayList2.get(i6 - this.N);
                        z8 = z4;
                        if (vh7Var4.a4() == vh7Var2.a4()) {
                            if (pxa.B0) {
                                i13 = i7;
                                z19 = true;
                                z5 = (z19 || (!rx1Var.zb ? rx1Var.j8(vh7Var2, vh7Var4) : rx1Var.j8(vh7Var4, vh7Var2))) ? z19 : false;
                                if (z5) {
                                    TLRPC.Message message2 = vh7Var4.k;
                                    i8 = i13;
                                    if (message2 == null || message2.paid_message_stars <= 0) {
                                        if (vh7Var2.K3() || vh7Var4.K3()) {
                                            if (vh7Var2.K3() && vh7Var4.K3() && Math.abs(vh7Var4.k.fwd_from.date - vh7Var2.k.fwd_from.date) <= 300) {
                                                TLRPC.MessageFwdHeader messageFwdHeader2 = vh7Var4.k.fwd_from;
                                                String str6 = messageFwdHeader2.from_name;
                                                if (str6 == null || (str4 = vh7Var2.k.fwd_from.from_name) == null) {
                                                    TLRPC.Peer peer = messageFwdHeader2.from_id;
                                                    if (peer != null && vh7Var2.k.fwd_from.from_id != null) {
                                                    }
                                                } else {
                                                    boolean equals2 = str6.equals(str4);
                                                    z5 = equals2;
                                                    if (dm3.n(vh7Var4.k.guestchat_via_from) != dm3.n(vh7Var2.k.guestchat_via_from)) {
                                                        z5 = false;
                                                    }
                                                }
                                            }
                                        } else if (rx1Var.e != null) {
                                            long d1 = vh7Var4.d1();
                                            z5 = d1 == vh7Var2.d1();
                                            if (!z8) {
                                                if (z5) {
                                                    if (d1 < 0) {
                                                        if (rx1Var.e.megagroup) {
                                                        }
                                                    }
                                                }
                                            }
                                            if (dm3.n(vh7Var4.k.guestchat_via_from) != dm3.n(vh7Var2.k.guestchat_via_from)) {
                                            }
                                        } else {
                                            if (!zfe.D(rx1Var.f) && !zfe.B(rx1Var.f)) {
                                                if (rx1Var.k4 == 7) {
                                                }
                                                if (dm3.n(vh7Var4.k.guestchat_via_from) != dm3.n(vh7Var2.k.guestchat_via_from)) {
                                                }
                                            } else if (!vh7Var2.j4() && !vh7Var4.j4()) {
                                            }
                                            z5 = equals2;
                                            if (dm3.n(vh7Var4.k.guestchat_via_from) != dm3.n(vh7Var2.k.guestchat_via_from)) {
                                            }
                                        }
                                    }
                                    z5 = false;
                                    if (dm3.n(vh7Var4.k.guestchat_via_from) != dm3.n(vh7Var2.k.guestchat_via_from)) {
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
                        vh7 vh7Var5 = (vh7) arrayList2.get(i8 - this.N);
                        if (vh7Var5 != null && vh7Var5.l0) {
                            int i25 = i8 + 1;
                            int i26 = i25 - this.N;
                            vh7Var5 = (i26 < 0 || i26 >= arrayList2.size()) ? null : (vh7) arrayList2.get(i25 - this.N);
                        }
                        z9 = vh7Var5 == null || vh7Var5.f2() != vh7Var2.f2();
                    }
                    int i27 = this.N;
                    boolean z23 = i15 == i27;
                    if (d == pp9Var.f) {
                        vh7 vh7Var6 = (vh7) arrayList2.get(i8 - i27);
                        if (D7 != null && !D7.i && !D7.n) {
                            i15 = i8 - 1;
                        }
                        if (!(vh7Var6.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && vh7Var6.a4() == vh7Var2.a4()) {
                            if (pxa.B0) {
                                z15 = true;
                                z7 = (z15 || (!rx1Var.zb ? rx1Var.j8(vh7Var6, vh7Var2) : rx1Var.j8(vh7Var2, vh7Var6))) ? z15 : false;
                                if (z7) {
                                    if (vh7Var2.K3() || vh7Var6.K3()) {
                                        if (vh7Var2.K3() && vh7Var6.K3() && Math.abs(vh7Var2.k.fwd_from.date - vh7Var6.k.fwd_from.date) <= 300) {
                                            TLRPC.MessageFwdHeader messageFwdHeader3 = vh7Var6.k.fwd_from;
                                            String str7 = messageFwdHeader3.from_name;
                                            if (str7 == null || (str3 = vh7Var2.k.fwd_from.from_name) == null) {
                                                TLRPC.Peer peer2 = messageFwdHeader3.from_id;
                                                if (peer2 != null && vh7Var2.k.fwd_from.from_id != null) {
                                                }
                                            } else {
                                                equals = str7.equals(str3);
                                                z7 = equals;
                                                if (dm3.n(vh7Var6.k.guestchat_via_from) != dm3.n(vh7Var2.k.guestchat_via_from)) {
                                                    z7 = false;
                                                }
                                            }
                                        }
                                        z7 = false;
                                        if (dm3.n(vh7Var6.k.guestchat_via_from) != dm3.n(vh7Var2.k.guestchat_via_from)) {
                                        }
                                    } else {
                                        if (rx1Var.e != null) {
                                            long d12 = vh7Var6.d1();
                                            boolean z24 = (d12 != vh7Var2.d1() || vh7Var2.K3() || vh7Var6.K3()) ? false : true;
                                            if (!z6 && z24 && d12 < 0 && rx1Var.e.megagroup && rx1Var.k4 != 9) {
                                                z24 = false;
                                            }
                                            if (z24 && rx1Var.d8()) {
                                                TLRPC.TL_forumTopic tL_forumTopic = vh7Var2.j1;
                                                if (tL_forumTopic == null) {
                                                    i12 = ((e) rx1Var).currentAccount;
                                                    z17 = true;
                                                    z18 = false;
                                                    j2 = vh7.i2(i12, vh7Var2.k, true, false);
                                                } else {
                                                    z17 = true;
                                                    z18 = false;
                                                    j2 = tL_forumTopic.id;
                                                }
                                                TLRPC.TL_forumTopic tL_forumTopic2 = vh7Var6.j1;
                                                if (tL_forumTopic2 == null) {
                                                    i11 = ((e) rx1Var).currentAccount;
                                                    z16 = z24;
                                                    j3 = vh7.i2(i11, vh7Var6.k, z17, z18);
                                                } else {
                                                    z16 = z24;
                                                    j3 = tL_forumTopic2.id;
                                                }
                                            } else {
                                                z16 = z24;
                                            }
                                            equals = z16;
                                            z7 = equals;
                                            if (dm3.n(vh7Var6.k.guestchat_via_from) != dm3.n(vh7Var2.k.guestchat_via_from)) {
                                            }
                                        } else {
                                            if (zfe.D(rx1Var.f) || zfe.B(rx1Var.f)) {
                                                if (!vh7Var2.j4() && !vh7Var6.j4()) {
                                                }
                                                z7 = false;
                                                if (dm3.n(vh7Var6.k.guestchat_via_from) != dm3.n(vh7Var2.k.guestchat_via_from)) {
                                                }
                                            } else {
                                                if (rx1Var.k4 == 7) {
                                                }
                                                if (dm3.n(vh7Var6.k.guestchat_via_from) != dm3.n(vh7Var2.k.guestchat_via_from)) {
                                                }
                                            }
                                            z7 = equals;
                                            if (dm3.n(vh7Var6.k.guestchat_via_from) != dm3.n(vh7Var2.k.guestchat_via_from)) {
                                            }
                                        }
                                        equals = false;
                                        z7 = equals;
                                        if (dm3.n(vh7Var6.k.guestchat_via_from) != dm3.n(vh7Var2.k.guestchat_via_from)) {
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
                    if (yg2.T(rx1Var.e) && rx1Var.e.megagroup && vh7Var2.d1() <= 0 && (messageFwdHeader = vh7Var2.k.fwd_from) != null && (messageFwdHeader.saved_from_peer instanceof TLRPC.TL_peerChannel)) {
                        if (!z6) {
                            z7 = false;
                        }
                        if (!z8) {
                            z5 = false;
                        }
                    }
                    if (!z6 && (message = vh7Var2.k) != null && message.paid_message_stars > 0) {
                        z7 = false;
                    }
                    boolean z25 = false;
                    vh7Var2.u6(false);
                    if (D7 != null) {
                        ArrayList arrayList8 = D7.d;
                        int i28 = 0;
                        while (i28 < arrayList8.size()) {
                            ((vh7) arrayList8.get(i28)).u6(z25);
                            i28++;
                            z25 = false;
                        }
                    }
                    if (!rx1Var.zb) {
                        z10 = z5;
                        z11 = z7;
                    } else {
                        if (D7 != null) {
                            z12 = true;
                            z10 = false;
                            z11 = false;
                            wf2Var.setShowTopic(z12);
                            wf2Var.N3(vh7Var2, D7, z10, z11, z9, z23);
                            wf2Var.setSpoilersSuppressed(rx1Var.E0.getScrollState() == 0);
                            wf2Var.setHighlighted(rx1Var.k8 == Integer.MAX_VALUE && vh7Var2.i1() == rx1Var.k8);
                            if (wf2Var.D6) {
                                if (rx1Var.o8 != null) {
                                    long currentTimeMillis = System.currentTimeMillis();
                                    wf2Var.J3(true, rx1Var.r8, rx1Var.o8, rx1Var.m8 || currentTimeMillis - rx1Var.n8 < 200);
                                    if (rx1Var.m8) {
                                        rx1Var.n8 = currentTimeMillis;
                                    }
                                    rx1Var.m8 = false;
                                } else {
                                    Integer num = rx1Var.p8;
                                    if (num != null) {
                                        wf2Var.H3(num.intValue());
                                    } else {
                                        byte[] bArr = rx1Var.q8;
                                        if (bArr != null) {
                                            wf2Var.F3(bArr);
                                        }
                                    }
                                }
                                if (rx1Var.k8 != Integer.MAX_VALUE) {
                                    rx1Var.Uc();
                                }
                                indexOf = arrayList3.indexOf(vh7Var2);
                                if (indexOf != -1) {
                                    if (vh7Var2.D == 5 && (sVar = rx1Var.u3) != null && sVar.getTextureView() != null) {
                                        ro1 ro1Var = rx1Var.N7;
                                        if (ro1Var != null) {
                                            an.r(ro1Var);
                                            rx1Var.N7 = null;
                                        }
                                        wf2Var.getViewTreeObserver().addOnPreDrawListener(new xv1(this, wf2Var, (byte) 0));
                                    } else if ((vh7Var2.W2() && !vh7Var2.S2()) || ((rh7Var = vh7Var2.N1) != null && rh7Var.h)) {
                                        if (!vh7Var2.N1.h || (eu1Var = rx1Var.e0) == null || eu1Var.P0 == null) {
                                            wf2Var.getViewTreeObserver().addOnPreDrawListener(new xv1(this, wf2Var, (byte) 1));
                                        } else {
                                            aVar = ((e) rx1Var).actionBar;
                                            if (aVar.getVisibility() == 0) {
                                                aVar2 = ((e) rx1Var).actionBar;
                                                int translationY = (int) aVar2.getTranslationY();
                                                aVar3 = ((e) rx1Var).actionBar;
                                                int measuredHeight = aVar3.getMeasuredHeight() + translationY;
                                                pu1 pu1Var = rx1Var.H1;
                                                int currentHeight = measuredHeight + (pu1Var != null ? pu1Var.getCurrentHeight() : 0);
                                                cu1 cu1Var = rx1Var.I1;
                                                int currentHeight2 = currentHeight + (cu1Var != null ? cu1Var.getCurrentHeight() : 0);
                                                z13 = ((e) rx1Var).inPreviewMode;
                                                i10 = (z13 ? an.m : 0) + currentHeight2;
                                            } else {
                                                i10 = 0;
                                            }
                                            float f = i10 + rx1Var.Z9;
                                            float height = rx1Var.fragmentView == null ? 0.0f : r8.getHeight();
                                            vj7 vj7Var = rx1Var.e0.P0;
                                            Rect rect = vj7Var.B0;
                                            if (!vj7Var.x0) {
                                                vj7Var.r = true;
                                                vj7Var.x0 = true;
                                                mj7 mj7Var = vj7Var.a0;
                                                if (mj7Var != null) {
                                                    mj7Var.invalidate();
                                                }
                                                z12 z12Var = vj7Var.Z;
                                                if (z12Var != null) {
                                                    z12Var.invalidate();
                                                }
                                                if (vj7Var.T != null) {
                                                    vj7Var.y0 = wf2Var;
                                                    wf2Var.setVisibility(4);
                                                    vj7Var.z0 = f;
                                                    vj7Var.A0 = height;
                                                    wf2 wf2Var2 = vj7Var.T;
                                                    wf2 wf2Var3 = vj7Var.y0;
                                                    wf2Var2.l6 = wf2Var3.l6;
                                                    wf2Var2.u6 = wf2Var3.u6;
                                                    wf2Var2.n6 = wf2Var3.n6;
                                                    wf2Var2.p6 = wf2Var3.p6;
                                                    wf2Var2.r6 = wf2Var3.r6;
                                                    wf2Var2.t6 = wf2Var3.t6;
                                                    wf2Var2.M3(wf2Var.getMessageObject(), null, wf2Var.V2(), wf2Var.W2(), wf2Var.M2());
                                                    dg2 transitionParams = vj7Var.T.getTransitionParams();
                                                    transitionParams.h = vj7Var.T.getTransitionParams().a();
                                                    Rect rect2 = transitionParams.E0;
                                                    transitionParams.N1 = 0.0f;
                                                    if (vj7Var.T.getTransitionParams().E0.left == vj7Var.T.getBackgroundDrawableLeft() && rect2.top == vj7Var.T.getBackgroundDrawableTop() && rect2.bottom == vj7Var.T.getBackgroundDrawableBottom()) {
                                                        b = 1;
                                                    } else {
                                                        rect.bottom = -(vj7Var.T.getBackgroundDrawableBottom() - rect2.bottom);
                                                        rect.top = -(vj7Var.T.getBackgroundDrawableTop() - rect2.top);
                                                        if (wf2Var.getMessageObject().a4()) {
                                                            rect.left = -(vj7Var.T.getBackgroundDrawableLeft() - rect2.left);
                                                            rect.right = 0;
                                                        } else {
                                                            rect.left = 0;
                                                            rect.right = vj7Var.T.getBackgroundDrawableRight() - rect2.right;
                                                        }
                                                        b = 1;
                                                        transitionParams.x0 = true;
                                                    }
                                                    int i29 = vj7Var.T.ad;
                                                } else {
                                                    b = 1;
                                                }
                                                vj7Var.c(new gj7(vj7Var, b), false);
                                                vj7Var.I.invalidate();
                                                e38.f(vj7Var.c).n(vj7Var, e38.A3);
                                            }
                                            rx1Var.e0.P0 = null;
                                        }
                                    }
                                    arrayList3.remove(indexOf);
                                    eu1 eu1Var2 = rx1Var.e0;
                                    Runnable runnable = eu1Var2.j0;
                                    if (runnable != null) {
                                        an.r(runnable);
                                        z14 = true;
                                        eu1Var2.k0 = true;
                                        eu1Var2.j0.run();
                                        eu1Var2.j0 = null;
                                    } else {
                                        z14 = true;
                                    }
                                    rx1Var.e0.U0(z14);
                                }
                                if (!hashMap.isEmpty() && hashMap.containsKey(vh7Var2.I0())) {
                                    hashMap.remove(vh7Var2.I0());
                                    rt1Var = rx1Var.F0;
                                    if (rt1Var != null) {
                                        vd2 vd2Var = rx1Var.l1;
                                        rt1Var.O = pp9Var;
                                        rt1Var.P = vd2Var;
                                        r13 = 0;
                                        rt1Var.N = false;
                                        if (wf2Var.Nb) {
                                            wf2Var.Nb = r13;
                                            wf2Var.setVisibility(r13);
                                        }
                                        rx1Var.kc(wf2Var);
                                    }
                                }
                                r13 = 0;
                                if (wf2Var.Nb) {
                                }
                                rx1Var.kc(wf2Var);
                            }
                            if (rx1Var.k4 == 7 && rx1Var.N3 != null && (str2 = rx1Var.M3) != null) {
                                wf2Var.I3(str2);
                            }
                            if (rx1Var.k8 != Integer.MAX_VALUE) {
                            }
                            indexOf = arrayList3.indexOf(vh7Var2);
                            if (indexOf != -1) {
                            }
                            if (!hashMap.isEmpty()) {
                                hashMap.remove(vh7Var2.I0());
                                rt1Var = rx1Var.F0;
                                if (rt1Var != null) {
                                }
                            }
                            r13 = 0;
                            if (wf2Var.Nb) {
                            }
                            rx1Var.kc(wf2Var);
                        }
                        z11 = z5;
                        z10 = z7;
                    }
                    z12 = true;
                    wf2Var.setShowTopic(z12);
                    wf2Var.N3(vh7Var2, D7, z10, z11, z9, z23);
                    wf2Var.setSpoilersSuppressed(rx1Var.E0.getScrollState() == 0);
                    wf2Var.setHighlighted(rx1Var.k8 == Integer.MAX_VALUE && vh7Var2.i1() == rx1Var.k8);
                    if (wf2Var.D6) {
                    }
                    if (rx1Var.k4 == 7) {
                        wf2Var.I3(str2);
                    }
                    if (rx1Var.k8 != Integer.MAX_VALUE) {
                    }
                    indexOf = arrayList3.indexOf(vh7Var2);
                    if (indexOf != -1) {
                    }
                    if (!hashMap.isEmpty()) {
                    }
                    r13 = 0;
                    if (wf2Var.Nb) {
                    }
                    rx1Var.kc(wf2Var);
                }
                z3 = false;
                wf2Var.w6 = z3;
                i5 = rx1Var.k4;
                if (i5 != 1) {
                }
                arrayList = arrayList4;
                j = 0;
                wf2Var.z6 = j;
                if (i5 == 7) {
                }
                wf2Var.A6 = zfe.B(rx1Var.f);
                wf2Var.B6 = rx1Var.k4 == 2;
                wf2Var.e7 = rx1Var.a8();
                wf2Var.f7 = rx1Var.p8();
                wf2Var.g7 = rx1Var.o8();
                wf2Var.h7 = rx1Var.w7();
                wf2Var.i7 = rx1Var.x7();
                if (vh7Var2.C4()) {
                }
                int i222 = i15 + 2;
                if (D7 != null) {
                }
                int d22 = d(i6);
                d = d(i7);
                d(i222);
                if (vh7Var2.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) {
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
                if (d == pp9Var.f) {
                }
                if (yg2.T(rx1Var.e)) {
                    if (!z6) {
                    }
                    if (!z8) {
                    }
                }
                if (!z6) {
                    z7 = false;
                }
                boolean z252 = false;
                vh7Var2.u6(false);
                if (D7 != null) {
                }
                if (!rx1Var.zb) {
                }
                z12 = true;
                wf2Var.setShowTopic(z12);
                wf2Var.N3(vh7Var2, D7, z10, z11, z9, z23);
                wf2Var.setSpoilersSuppressed(rx1Var.E0.getScrollState() == 0);
                wf2Var.setHighlighted(rx1Var.k8 == Integer.MAX_VALUE && vh7Var2.i1() == rx1Var.k8);
                if (wf2Var.D6) {
                }
                if (rx1Var.k4 == 7) {
                }
                if (rx1Var.k8 != Integer.MAX_VALUE) {
                }
                indexOf = arrayList3.indexOf(vh7Var2);
                if (indexOf != -1) {
                }
                if (!hashMap.isEmpty()) {
                }
                r13 = 0;
                if (wf2Var.Nb) {
                }
                rx1Var.kc(wf2Var);
            }
        }
        z2 = false;
        wf2Var.v6 = z2;
        if (rx1Var.k4 == 0) {
        }
        z3 = false;
        wf2Var.w6 = z3;
        i5 = rx1Var.k4;
        if (i5 != 1) {
        }
        arrayList = arrayList4;
        j = 0;
        wf2Var.z6 = j;
        if (i5 == 7) {
        }
        wf2Var.A6 = zfe.B(rx1Var.f);
        wf2Var.B6 = rx1Var.k4 == 2;
        wf2Var.e7 = rx1Var.a8();
        wf2Var.f7 = rx1Var.p8();
        wf2Var.g7 = rx1Var.o8();
        wf2Var.h7 = rx1Var.w7();
        wf2Var.i7 = rx1Var.x7();
        if (vh7Var2.C4()) {
        }
        int i2222 = i15 + 2;
        if (D7 != null) {
        }
        int d222 = d(i6);
        d = d(i7);
        d(i2222);
        if (vh7Var2.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) {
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
        if (d == pp9Var.f) {
        }
        if (yg2.T(rx1Var.e)) {
        }
        if (!z6) {
        }
        boolean z2522 = false;
        vh7Var2.u6(false);
        if (D7 != null) {
        }
        if (!rx1Var.zb) {
        }
        z12 = true;
        wf2Var.setShowTopic(z12);
        wf2Var.N3(vh7Var2, D7, z10, z11, z9, z23);
        wf2Var.setSpoilersSuppressed(rx1Var.E0.getScrollState() == 0);
        wf2Var.setHighlighted(rx1Var.k8 == Integer.MAX_VALUE && vh7Var2.i1() == rx1Var.k8);
        if (wf2Var.D6) {
        }
        if (rx1Var.k4 == 7) {
        }
        if (rx1Var.k8 != Integer.MAX_VALUE) {
        }
        indexOf = arrayList3.indexOf(vh7Var2);
        if (indexOf != -1) {
        }
        if (!hashMap.isEmpty()) {
        }
        r13 = 0;
        if (wf2Var.Nb) {
        }
        rx1Var.kc(wf2Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v12, types: [uv1, ys0] */
    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        int i3;
        vv1 vv1Var;
        int i4;
        View view2;
        int i5;
        xd2 xd2Var = xd2.P[i];
        xd2 xd2Var2 = xd2.a;
        rx1 rx1Var = this.U;
        if (xd2Var == xd2Var2) {
            i5 = ((e) rx1Var).currentAccount;
            wf2 wf2Var = new wf2(this.h, i5, true, rx1Var.lb, rx1Var.Na);
            wf2Var.setResourcesProvider(rx1Var.Na);
            bx1 bx1Var = rx1Var.Fd;
            if (bx1Var == null) {
                bx1Var = new bx1(rx1Var);
                rx1Var.Fd = bx1Var;
            }
            wf2Var.setDelegate(bx1Var);
            wf2Var.vc = rx1Var.Zc;
            view = wf2Var;
            if (rx1Var.h == null) {
                wf2Var.setAllowAssistant(true);
                view = wf2Var;
            }
        } else {
            boolean b = xd2Var.b();
            Context context = this.h;
            if (b) {
                zn1 x = zn1.x(context, xd2Var, true, rx1Var.Na);
                x.setAlwaysVisibleToUser(true);
                x.setInvalidateColors(true);
                x.setDelegate(new tv1(this));
                view = x;
            } else {
                if (xd2Var == xd2.c) {
                    hj2 hj2Var = new hj2(context, rx1Var.Na);
                    view2 = hj2Var;
                    if (!pxa.B0) {
                        qsd.X(hj2Var.getTextView(), ord.qf, rx1Var.Na);
                        qsd.x(hj2Var.getBackgroundLayout(), hj2Var.getBackgroundLayout().getBackground(), ord.rf, rx1Var.Na, PorterDuff.Mode.MULTIPLY);
                        view2 = hj2Var;
                    }
                } else {
                    if (xd2Var == xd2.d) {
                        i4 = ((e) rx1Var).currentAccount;
                        ?? uv1Var = new uv1(this, context, i4, rx1Var.Na);
                        uv1Var.setDelegate(new ue1((Object) this, (byte) 12));
                        vv1Var = uv1Var;
                    } else if (xd2Var == xd2.e) {
                        view2 = new ze2(context, rx1Var.Na);
                    } else if (xd2Var == xd2.h) {
                        i3 = ((e) rx1Var).currentAccount;
                        view2 = new ufe(i3, rx1Var.Na, context);
                    } else if (xd2Var == xd2.n) {
                        view2 = new zn1(rx1Var.Na, context, false);
                    } else if (xd2Var == xd2.r) {
                        i2 = ((e) rx1Var).currentAccount;
                        vv1Var = new vv1(this, context, i2, rx1Var.Na);
                    } else if (xd2Var == xd2.s) {
                        eg2 eg2Var = new eg2(context, rx1Var.Na);
                        bx1 bx1Var2 = rx1Var.Fd;
                        if (bx1Var2 == null) {
                            bx1Var2 = new bx1(rx1Var);
                            rx1Var.Fd = bx1Var2;
                        }
                        eg2Var.setDelegate(bx1Var2);
                        view2 = eg2Var;
                    } else {
                        view = null;
                    }
                    view = vv1Var;
                }
                view = view2;
            }
        }
        return qz6.h(view, view, -1, -2);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x023d  */
    @Override // to9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y(pp9 pp9Var) {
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
        vp7 vp7Var;
        rx1 rx1Var = this.U;
        View view = pp9Var.a;
        if (a4g.c(view)) {
            rx1Var.Y7();
        }
        boolean z8 = view instanceof wf2;
        boolean z9 = true;
        if (z8) {
            wf2 wf2Var = (wf2) view;
            vh7 messageObject = wf2Var.getMessageObject();
            wf2Var.e7 = rx1Var.a8();
            wf2Var.f7 = rx1Var.p8();
            wf2Var.g7 = rx1Var.o8();
            wf2Var.h7 = rx1Var.w7();
            wf2Var.i7 = rx1Var.x7();
            wf2Var.a4(-1, true, false);
            vh7 vh7Var = rx1Var.Z3;
            if (vh7Var != null && vh7Var.U(messageObject)) {
                wf2Var.a4(rx1Var.a4 ? 1 : 0, false, false);
            }
            if (messageObject.Q2() && (c2 = messageObject.c2()) != null && (vp7Var = (vp7) rx1Var.getMessagesController().H3.get(c2.replace("️", ""))) != null) {
                MediaController mediaController = rx1Var.getMediaController();
                k5 accountInstance = rx1Var.getAccountInstance();
                mediaController.getClass();
                Utilities.d.b(new fi((Object) mediaController, (Object) vp7Var, (Object) accountInstance, z9, (byte) 23));
            }
            if (messageObject.u6(false)) {
                wf2Var.N3(messageObject, wf2Var.getCurrentMessagesGroup(), wf2Var.V2(), wf2Var.W2(), wf2Var.M2(), wf2Var.Q2());
            } else {
                qh7 currentMessagesGroup = wf2Var.getCurrentMessagesGroup();
                if (currentMessagesGroup != null) {
                    ArrayList arrayList = currentMessagesGroup.d;
                    for (int i = 0; i < arrayList.size(); i++) {
                        ((vh7) arrayList.get(i)).u6(false);
                    }
                }
            }
            aVar = ((e) rx1Var).actionBar;
            if (aVar.D() || rx1Var.m8()) {
                rx1Var.m8 = false;
                rx1Var.n8 = 0L;
                rx1Var.o8 = null;
                ArrayList arrayList2 = rx1Var.t4;
                wf2Var.z3(arrayList2 == null || !arrayList2.contains(messageObject), false);
                int i2 = vh7.E0(messageObject.k) == rx1Var.q6 ? 0 : 1;
                if (rx1Var.t6[i2].indexOfKey(messageObject.i1()) >= 0) {
                    rx1Var.Rb(messageObject, wf2Var, i2, false);
                    z3 = true;
                } else {
                    wf2Var.setDrawSelectionBackground(false);
                    wf2Var.B3(false, false, false);
                    z3 = false;
                }
                z4 = true;
                z5 = z3;
            } else {
                wf2Var.setDrawSelectionBackground(false);
                wf2Var.B3(false, false, false);
                wf2Var.z3(false, false);
                z5 = false;
                z4 = false;
            }
            wf2Var.A3(!z4, z4 && z5);
            if (rx1Var.k4 != 7 || rx1Var.N3 == null || (str = rx1Var.M3) == null) {
                hu1 hu1Var = rx1Var.k3;
                if (hu1Var != null && hu1Var.getVisibility() == 0) {
                    if (rx1Var.getMediaDataController().f1[vh7.E0(messageObject.k) == rx1Var.i7 ? (char) 1 : (char) 0].indexOfKey(messageObject.i1()) >= 0 && rx1Var.getMediaDataController().h1 != null) {
                        wf2Var.I3(rx1Var.getMediaDataController().h1);
                    }
                }
                wf2Var.I3(null);
            } else {
                wf2Var.I3(str);
            }
            z6 = ((e) rx1Var).inPreviewMode;
            if (!z6 || !wf2Var.D6) {
                if (rx1Var.k8 != Integer.MAX_VALUE) {
                    if (wf2Var.getMessageObject() == null || wf2Var.getMessageObject().i1() != rx1Var.k8) {
                        if (wf2Var.getCurrentMessagesGroup() != null) {
                            qh7 currentMessagesGroup2 = wf2Var.getCurrentMessagesGroup();
                            int i3 = rx1Var.k8;
                            ArrayList arrayList3 = currentMessagesGroup2.d;
                            for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                                vh7 vh7Var2 = (vh7) arrayList3.get(i4);
                                if (vh7Var2 == null || vh7Var2.i1() != i3) {
                                }
                            }
                        }
                    }
                    z7 = true;
                    wf2Var.setHighlighted(z7);
                    if (wf2Var.D6) {
                        if (rx1Var.o8 != null) {
                            long currentTimeMillis = System.currentTimeMillis();
                            if (!wf2Var.J3(true, rx1Var.r8, rx1Var.o8, rx1Var.m8 || currentTimeMillis - rx1Var.n8 < 200) && rx1Var.l8) {
                                x51.b0(rx1Var).Q(R.raw.error, 36, qo6.M0(2131745999, null)).k(true);
                            }
                            rx1Var.l8 = false;
                            if (rx1Var.m8) {
                                rx1Var.n8 = currentTimeMillis;
                            }
                            rx1Var.m8 = false;
                        } else {
                            Integer num = rx1Var.p8;
                            if (num != null) {
                                wf2Var.H3(num.intValue());
                            } else {
                                byte[] bArr = rx1Var.q8;
                                if (bArr != null) {
                                    wf2Var.F3(bArr);
                                }
                            }
                        }
                    }
                    if (rx1Var.k8 != Integer.MAX_VALUE) {
                        rx1Var.Uc();
                    }
                }
                z7 = false;
                wf2Var.setHighlighted(z7);
                if (wf2Var.D6) {
                }
                if (rx1Var.k8 != Integer.MAX_VALUE) {
                }
            }
        } else if (view instanceof zn1) {
            zn1 zn1Var = (zn1) view;
            zn1Var.H = rx1Var.a8();
            zn1Var.L = rx1Var.p8();
            zn1Var.M = rx1Var.x7();
        } else if (view instanceof hj2) {
            ((hj2) view).getTextView().setTranslationX(rx1Var.x7() / 2.0f);
        }
        int b = pp9Var.b();
        int i5 = this.N;
        if (b < i5 || b >= this.O) {
            return;
        }
        vh7 vh7Var3 = (vh7) (this.P ? this.Q : this.R ? this.T : rx1Var.R6).get(b - i5);
        if (vh7Var3 == null || (message = vh7Var3.k) == null || !message.media_unread || !message.mentioned) {
            return;
        }
        z = ((e) rx1Var).inPreviewMode;
        if (!z && rx1Var.k4 == 0 && !vh7.d5(vh7Var3.k) && !vh7Var3.s4()) {
            int i6 = rx1Var.I6 - 1;
            rx1Var.I6 = i6;
            if (i6 <= 0) {
                rx1Var.I6 = 0;
                rx1Var.J6 = true;
                rx1Var.Bc(false);
            } else {
                rx1Var.C1.c(2, i6, true);
            }
            rx1Var.getMessagesController().A3(yg2.T(rx1Var.e) ? rx1Var.e.id : 0L, vh7Var3.i1(), rx1Var.q6);
            vh7Var3.k.media_unread = false;
        }
        if (z8) {
            wf2 wf2Var2 = (wf2) view;
            z2 = ((e) rx1Var).inPreviewMode;
            if (z2) {
                wf2Var2.setHighlighted(true);
            } else {
                wf2Var2.E3();
            }
        }
    }
}
