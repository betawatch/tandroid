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
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class xt1 extends wa9 {
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public boolean M;
    public final ArrayList N;
    public boolean O;
    public boolean P;
    public final ArrayList Q;
    public final /* synthetic */ ov1 R;
    public final Context h;
    public final boolean n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public xt1(ov1 ov1Var, Context context) {
        this.R = ov1Var;
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.s = -5;
        this.w = -5;
        this.x = -5;
        this.y = -5;
        this.E = -5;
        this.F = -5;
        this.G = -5;
        this.H = -5;
        this.I = -5;
        this.J = -5;
        this.N = new ArrayList();
        this.Q = new ArrayList();
        this.h = context;
        TLRPC.User user = ov1Var.f;
        this.n = user != null && user.bot;
        C(true);
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        return false;
    }

    public final void F(boolean z) {
        ov1 ov1Var = this.R;
        if (rgc.w(ov1Var.f)) {
            if (z) {
                ov1Var.md = true;
            }
            if (this.J < 0 || I()) {
                return;
            }
            super.s(this.J);
            N();
        }
    }

    public final ArrayList G() {
        return this.M ? this.N : this.O ? this.Q : this.R.M6;
    }

    public final void H(z77 z77Var) {
        ov1 ov1Var = this.R;
        int childCount = ov1Var.A0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = ov1Var.A0.getChildAt(i);
            if (childAt instanceof yc2) {
                yc2 yc2Var = (yc2) childAt;
                if (yc2Var.getMessageObject() == z77Var) {
                    yc2Var.invalidate();
                    return;
                }
            }
        }
    }

    public final boolean I() {
        ov1 ov1Var = this.R;
        return rgc.x(ov1Var.f) && ov1Var.c() == 0 && !ov1Var.md && ov1Var.g4 == 0;
    }

    public final void J(boolean z) {
        boolean z2;
        boolean z3;
        ov1 ov1Var = this.R;
        ArrayList arrayList = ov1Var.M6;
        if (r11.a) {
            zd4.b("notify data set changed fragmentOpened=" + ov1Var.g6);
        }
        if (z && ov1Var.g6) {
            hc9 itemAnimator = ov1Var.A0.getItemAnimator();
            lr1 lr1Var = ov1Var.B0;
            if (itemAnimator != lr1Var) {
                ov1Var.A0.setItemAnimator(lr1Var);
            }
        } else {
            ov1Var.A0.setItemAnimator(null);
        }
        N();
        try {
            super.f();
        } catch (Exception e) {
            zd4.g(e, true);
        }
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                break;
            }
            z77 z77Var = (z77) arrayList.get(size);
            if (z77Var.l0) {
                size--;
            } else {
                TLRPC.Message message = z77Var.k;
                if (message != null) {
                    TLRPC.MessageAction messageAction = message.action;
                    if ((messageAction instanceof TLRPC.TL_messageActionTopicCreate) || (messageAction instanceof TLRPC.TL_messageActionChannelCreate)) {
                        z2 = true;
                    }
                }
            }
        }
        z2 = false;
        boolean[] zArr = ov1Var.U6;
        if ((zArr[0] && (ov1Var.d7 == 0 || zArr[1])) || z2) {
            z3 = ((e) ov1Var).fragmentBeginToShow;
            ov1Var.X4(z3);
        }
    }

    public final void K(int i, boolean z) {
        boolean z2;
        z77 messageObject;
        if (r11.a) {
            StringBuilder sb = new StringBuilder("notify item removed ");
            sb.append(i);
            nm9.r(z ? " with thanos effect" : "", sb);
        }
        ov1 ov1Var = this.R;
        z2 = ((e) ov1Var).fragmentBeginToShow;
        jr1 jr1Var = ov1Var.A0;
        if (z2) {
            hc9 itemAnimator = jr1Var.getItemAnimator();
            lr1 lr1Var = ov1Var.B0;
            if (itemAnimator != lr1Var) {
                ov1Var.A0.setItemAnimator(lr1Var);
            }
        } else {
            jr1Var.setItemAnimator(null);
        }
        if (z && ov1Var.B0 != null) {
            hc9 itemAnimator2 = ov1Var.A0.getItemAnimator();
            lr1 lr1Var2 = ov1Var.B0;
            if (itemAnimator2 == lr1Var2) {
                zc9 L = ov1Var.A0.L(i);
                if (L == null) {
                    lr1Var2.getClass();
                } else {
                    lr1Var2.S.add(L);
                    View view = L.a;
                    if ((view instanceof yc2) && (messageObject = ((yc2) view).getMessageObject()) != null) {
                        messageObject.a0 = true;
                    }
                }
            }
        }
        N();
        try {
            super.s(i);
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    public final void L(int i) {
        int i2;
        ov1 ov1Var = this.R;
        ArrayList arrayList = ov1Var.M6;
        if (ov1Var.C0 == null || this.M || this.O) {
            return;
        }
        int i3 = 0;
        if (!ov1Var.R4 && ov1Var.c8 != null) {
            int childCount = ov1Var.A0.getChildCount();
            int i4 = 0;
            while (true) {
                if (i4 >= childCount) {
                    break;
                }
                View childAt = ov1Var.A0.getChildAt(i4);
                if (childAt instanceof yc2) {
                    z77 messageObject = ((yc2) childAt).getMessageObject();
                    z77 z77Var = ov1Var.c8;
                    if (messageObject == z77Var) {
                        if (arrayList.indexOf(z77Var) >= 0) {
                            i2 = arrayList.indexOf(ov1Var.c8) + this.K;
                            i3 = ov1Var.h7(childAt);
                        }
                    }
                }
                i4++;
            }
        }
        i2 = -1;
        g(i);
        if (i2 != -1) {
            ov1Var.C0.g1(i2, i3);
        }
    }

    public final yc2 M(z77 z77Var, boolean z, boolean z2) {
        ov1 ov1Var = this.R;
        if (z) {
            int childCount = ov1Var.A0.getChildCount();
            int i = 0;
            while (i < childCount) {
                View childAt = ov1Var.A0.getChildAt(i);
                if (childAt instanceof yc2) {
                    yc2 yc2Var = (yc2) childAt;
                    if (yc2Var.getMessageObject() == z77Var && TextUtils.equals(yc2Var.z5, yc2Var.Q5.k.post_author)) {
                        yc2Var.z3(z77Var, yc2Var.getCurrentMessagesGroup(), yc2Var.K2(), yc2Var.L2(), yc2Var.C2(), yc2Var.G2());
                        return yc2Var;
                    }
                }
                i++;
                z77Var = z77Var;
            }
        }
        z77 z77Var2 = z77Var;
        int indexOf = (this.M ? this.N : this.O ? this.Q : ov1Var.M6).indexOf(z77Var2);
        if (indexOf == -1) {
            return null;
        }
        if (!z2) {
            L(this.K + indexOf);
            return null;
        }
        int i2 = ov1.Gd;
        ov1.Gd = i2 + 1;
        z77Var2.m1 = i2;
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
        TLRPC.PeerSettings B1;
        TLRPC.PeerSettings B12;
        int i2;
        ov1 ov1Var = this.R;
        boolean[] zArr = ov1Var.U6;
        this.r = 0;
        ArrayList arrayList = this.M ? this.N : this.O ? this.Q : ov1Var.M6;
        if (ov1Var.g4 == 3 && ov1Var.ob) {
            this.r = 1;
            this.s = 0;
        } else {
            this.s = -5;
        }
        this.w = -5;
        this.x = -5;
        this.E = -5;
        this.H = -5;
        this.I = -5;
        this.J = -5;
        if (I()) {
            int i3 = this.r;
            this.r = i3 + 1;
            this.J = i3;
        }
        if (arrayList.isEmpty()) {
            this.F = -5;
            this.G = -5;
            this.K = 0;
            this.L = 0;
            TLRPC.User user4 = ov1Var.f;
            if (user4 != null && !rgc.v(user4) && !rgc.B(ov1Var.f)) {
                TLRPC.PeerSettings B13 = ov1Var.getMessagesController().B1(ov1Var.f.id);
                int i4 = lgc.Q;
                if (B13 != null && ((B13.phone_country != null || B13.registration_month != null) && !fg7.K2(ov1Var.f) && ov1Var.g4 == 0)) {
                    int i5 = this.r;
                    this.r = i5 + 1;
                    this.E = i5;
                    return;
                }
            }
            if (rgc.B(ov1Var.f) || ((user = ov1Var.f) != null && user.bot && !fg7.K2(user) && ov1Var.g4 == 0)) {
                int i6 = this.r;
                this.r = i6 + 1;
                this.x = i6;
                return;
            }
            return;
        }
        if (!this.O) {
            boolean[] zArr2 = ov1Var.W6;
            if (((!zArr2[0] || (ov1Var.d7 != 0 && !zArr2[1])) && !ov1Var.X6) || ov1Var.wb) {
                int i7 = this.r;
                this.r = i7 + 1;
                this.G = i7;
                int i8 = this.r;
                this.K = i8;
                int size = arrayList.size() + i8;
                this.r = size;
                this.L = size;
                user2 = ov1Var.f;
                if (user2 != null && !rgc.v(user2) && !rgc.B(ov1Var.f)) {
                    B1 = ov1Var.getMessagesController().B1(ov1Var.f.id);
                    int i9 = lgc.Q;
                    if (B1 != null && ((B1.phone_country != null || B1.registration_month != null) && !fg7.K2(ov1Var.f) && ov1Var.g4 == 0 && zArr[0])) {
                        B12 = ov1Var.getMessagesController().B1(ov1Var.f.id);
                        i2 = B12.name_change_date;
                        if (i2 != 0) {
                            int i10 = B12.photo_change_date;
                            int i11 = this.r;
                            if (i10 != 0) {
                                int i12 = i11 + 1;
                                if (i2 < i10) {
                                    this.I = i11;
                                    this.r = i11 + 2;
                                    this.H = i12;
                                } else {
                                    this.H = i11;
                                    this.r = i11 + 2;
                                    this.I = i12;
                                }
                                int i13 = this.r;
                                this.r = i13 + 1;
                                this.E = i13;
                                i = ov1Var.g4;
                                if (i == 9) {
                                    int i14 = this.r;
                                    this.s = i14;
                                    this.r = i14 + 2;
                                    this.w = i14 + 1;
                                }
                                if (i == 5 && !t59.g(ov1Var.f4)) {
                                    int i15 = this.r;
                                    this.r = i15 + 1;
                                    this.s = i15;
                                }
                                if (!this.O ? !(zArr[0] && (ov1Var.d7 == 0 || zArr[1])) && (gl.P1() || ov1Var.v4 || ov1Var.f != null) : !this.P) {
                                    this.F = -5;
                                    return;
                                }
                                int i16 = this.r;
                                this.r = i16 + 1;
                                this.F = i16;
                                return;
                            }
                            this.r = i11 + 1;
                            this.I = i11;
                        }
                        if (B12.photo_change_date != 0) {
                            int i17 = this.r;
                            this.r = i17 + 1;
                            this.H = i17;
                        }
                        int i132 = this.r;
                        this.r = i132 + 1;
                        this.E = i132;
                        i = ov1Var.g4;
                        if (i == 9) {
                        }
                        if (i == 5) {
                            int i152 = this.r;
                            this.r = i152 + 1;
                            this.s = i152;
                        }
                        if (this.O) {
                            int i162 = this.r;
                            this.r = i162 + 1;
                            this.F = i162;
                            return;
                        } else {
                            int i1622 = this.r;
                            this.r = i1622 + 1;
                            this.F = i1622;
                            return;
                        }
                    }
                }
                if ((!rgc.B(ov1Var.f) || ((user3 = ov1Var.f) != null && user3.bot && !fg7.K2(user3) && ov1Var.g4 == 0)) && zArr[0]) {
                    int i18 = this.r;
                    this.r = i18 + 1;
                    this.x = i18;
                }
                i = ov1Var.g4;
                if (i == 9) {
                }
                if (i == 5) {
                }
                if (this.O) {
                }
            }
        }
        this.G = -5;
        int i82 = this.r;
        this.K = i82;
        int size2 = arrayList.size() + i82;
        this.r = size2;
        this.L = size2;
        user2 = ov1Var.f;
        if (user2 != null) {
            B1 = ov1Var.getMessagesController().B1(ov1Var.f.id);
            int i92 = lgc.Q;
            if (B1 != null) {
                B12 = ov1Var.getMessagesController().B1(ov1Var.f.id);
                i2 = B12.name_change_date;
                if (i2 != 0) {
                }
                if (B12.photo_change_date != 0) {
                }
                int i1322 = this.r;
                this.r = i1322 + 1;
                this.E = i1322;
                i = ov1Var.g4;
                if (i == 9) {
                }
                if (i == 5) {
                }
                if (this.O) {
                }
            }
        }
        if (!rgc.B(ov1Var.f)) {
        }
        int i182 = this.r;
        this.r = i182 + 1;
        this.x = i182;
        i = ov1Var.g4;
        if (i == 9) {
        }
        if (i == 5) {
        }
        if (this.O) {
        }
    }

    public final void O() {
        int i = this.r;
        int i2 = this.x;
        int i3 = this.E;
        int i4 = this.s;
        int i5 = this.w;
        int i6 = this.F;
        int i7 = this.G;
        int i8 = this.K;
        int i9 = this.L;
        int i10 = this.H;
        int i11 = this.I;
        int i12 = this.J;
        N();
        if (i == this.r && i2 == this.x && i6 == this.F && i7 == this.G && i8 == this.K && i9 == this.L && i4 == this.s && i5 == this.w && i3 == this.E && i10 == this.H && i11 == this.I && i12 == this.J) {
            return;
        }
        J(false);
    }

    @Override // cc9
    public final int b() {
        this.y = -5;
        ov1 ov1Var = this.R;
        fl6 fl6Var = ov1Var.w8;
        if (ov1Var.e6.get(ov1Var.s4, 0) == 0) {
            return this.r;
        }
        TLRPC.User user = ov1Var.f;
        if (user == null || !user.bot || ov1Var.g4 != 0 || ((fl6Var.m() <= 0 || (((TL_bots.BotInfo) fl6Var.f(ov1Var.f.id)).description == null && ((TL_bots.BotInfo) fl6Var.f(ov1Var.f.id)).description_photo == null && ((TL_bots.BotInfo) fl6Var.f(ov1Var.f.id)).description_document == null)) && !rgc.B(ov1Var.f) && !rgc.w(ov1Var.f))) {
            return 0;
        }
        this.y = 0;
        return 1;
    }

    @Override // cc9
    public final long c(int i) {
        ov1 ov1Var = this.R;
        if (ov1Var.e6.get(ov1Var.s4, 0) != 0 && i == this.y) {
            return 1L;
        }
        ArrayList arrayList = this.M ? this.N : this.O ? this.Q : ov1Var.M6;
        if (i >= this.K && i < this.L) {
            return ((z77) arrayList.get(i - r1)).m1;
        }
        if (i == this.x || i == this.y) {
            return 1L;
        }
        if (i == this.F) {
            return 2L;
        }
        if (i == this.G) {
            return 3L;
        }
        if (i == this.s) {
            return 4L;
        }
        if (i == this.E) {
            return 6L;
        }
        if (i == this.H) {
            return 7L;
        }
        if (i == this.I) {
            return 8L;
        }
        if (i == this.J) {
            return 9L;
        }
        return i == this.w ? 10L : 5L;
    }

    @Override // cc9
    public final int d(int i) {
        ov1 ov1Var = this.R;
        if (ov1Var.e6.get(ov1Var.s4, 0) != 0 && i == this.y) {
            return 3;
        }
        if (i == this.s || i == this.w) {
            return 1;
        }
        int i2 = this.K;
        if (i >= i2 && i < this.L) {
            return ((z77) (this.M ? this.N : this.O ? this.Q : ov1Var.M6).get(i - i2)).U;
        }
        if (i == this.x) {
            return 3;
        }
        if (i == this.E) {
            return 6;
        }
        if (i == this.I || i == this.H) {
            return 7;
        }
        return i == this.J ? 8 : 4;
    }

    @Override // wa9, cc9
    public final void f() {
        J(false);
    }

    @Override // wa9, cc9
    public final void g(int i) {
        boolean z;
        if (r11.a) {
            zd4.b("notify item changed " + i);
        }
        ov1 ov1Var = this.R;
        z = ((e) ov1Var).fragmentBeginToShow;
        if (!z || ov1Var.c1) {
            ov1Var.A0.setItemAnimator(null);
        } else {
            hc9 itemAnimator = ov1Var.A0.getItemAnimator();
            lr1 lr1Var = ov1Var.B0;
            if (itemAnimator != lr1Var) {
                ov1Var.A0.setItemAnimator(lr1Var);
            }
        }
        N();
        try {
            super.g(i);
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override // wa9, cc9
    public final void i(int i) {
        boolean z;
        if (r11.a) {
            zd4.b("notify item inserted " + i);
        }
        ov1 ov1Var = this.R;
        z = ((e) ov1Var).fragmentBeginToShow;
        jr1 jr1Var = ov1Var.A0;
        if (z) {
            hc9 itemAnimator = jr1Var.getItemAnimator();
            lr1 lr1Var = ov1Var.B0;
            if (itemAnimator != lr1Var) {
                ov1Var.A0.setItemAnimator(lr1Var);
            }
        } else {
            jr1Var.setItemAnimator(null);
        }
        N();
        try {
            super.i(i);
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override // cc9
    public final void j(int i, int i2) {
        boolean z;
        if (r11.a) {
            zd4.b("notify item moved" + i + ":" + i2);
        }
        ov1 ov1Var = this.R;
        z = ((e) ov1Var).fragmentBeginToShow;
        jr1 jr1Var = ov1Var.A0;
        if (z) {
            hc9 itemAnimator = jr1Var.getItemAnimator();
            lr1 lr1Var = ov1Var.B0;
            if (itemAnimator != lr1Var) {
                ov1Var.A0.setItemAnimator(lr1Var);
            }
        } else {
            jr1Var.setItemAnimator(null);
        }
        N();
        try {
            super.j(i, i2);
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override // wa9, cc9
    public final void l(int i, int i2) {
        boolean z;
        if (r11.a) {
            zd4.b("notify item range changed " + i + ":" + i2);
        }
        ov1 ov1Var = this.R;
        z = ((e) ov1Var).fragmentBeginToShow;
        jr1 jr1Var = ov1Var.A0;
        if (z) {
            hc9 itemAnimator = jr1Var.getItemAnimator();
            lr1 lr1Var = ov1Var.B0;
            if (itemAnimator != lr1Var) {
                ov1Var.A0.setItemAnimator(lr1Var);
            }
        } else {
            jr1Var.setItemAnimator(null);
        }
        N();
        try {
            super.l(i, i2);
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override // wa9, cc9
    public final void p(int i, int i2) {
        boolean z;
        int i3;
        int i4;
        ov1 ov1Var = this.R;
        ArrayList arrayList = ov1Var.M6;
        if (r11.a) {
            zd4.b("notify item range inserted " + i + ":" + i2);
        }
        z = ((e) ov1Var).fragmentBeginToShow;
        jr1 jr1Var = ov1Var.A0;
        if (z) {
            hc9 itemAnimator = jr1Var.getItemAnimator();
            lr1 lr1Var = ov1Var.B0;
            if (itemAnimator != lr1Var) {
                ov1Var.A0.setItemAnimator(lr1Var);
            }
        } else {
            jr1Var.setItemAnimator(null);
        }
        N();
        if (i == 1 && i2 > 0 && (i3 = i + i2) >= (i4 = this.K) && i3 < this.L) {
            z77 z77Var = (z77) arrayList.get(i3 - i4);
            z77 z77Var2 = (z77) arrayList.get((i3 - this.K) - 1);
            if ((ov1Var.e != null && z77Var.Z0() == z77Var2.Z0()) || (ov1Var.f != null && z77Var.O3() == z77Var2.O3())) {
                g(i);
            }
        }
        try {
            super.p(i, i2);
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override // wa9, cc9
    public final void q(int i, int i2) {
        boolean z;
        if (r11.a) {
            zd4.b("notify item range removed" + i + ":" + i2);
        }
        ov1 ov1Var = this.R;
        z = ((e) ov1Var).fragmentBeginToShow;
        jr1 jr1Var = ov1Var.A0;
        if (z) {
            hc9 itemAnimator = jr1Var.getItemAnimator();
            lr1 lr1Var = ov1Var.B0;
            if (itemAnimator != lr1Var) {
                ov1Var.A0.setItemAnimator(lr1Var);
            }
        } else {
            jr1Var.setItemAnimator(null);
        }
        N();
        try {
            super.q(i, i2);
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override // wa9, cc9
    public final void s(int i) {
        boolean z;
        if (r11.a) {
            zd4.b("notify item removed " + i);
        }
        ov1 ov1Var = this.R;
        z = ((e) ov1Var).fragmentBeginToShow;
        jr1 jr1Var = ov1Var.A0;
        if (z) {
            hc9 itemAnimator = jr1Var.getItemAnimator();
            lr1 lr1Var = ov1Var.B0;
            if (itemAnimator != lr1Var) {
                ov1Var.A0.setItemAnimator(lr1Var);
            }
        } else {
            jr1Var.setItemAnimator(null);
        }
        N();
        try {
            super.s(i);
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:125:0x024a, code lost:
    
        if (r4.X4.containsKey(java.lang.Integer.valueOf(((z77) r8.get(0)).e1())) != false) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:238:0x05a4, code lost:
    
        if (r18 != r25) goto L375;
     */
    /* JADX WARN: Code restructure failed: missing block: B:379:0x0913, code lost:
    
        if (r4.B0 == null) goto L531;
     */
    /* JADX WARN: Code restructure failed: missing block: B:424:0x05d5, code lost:
    
        if (z77.B1(r5.k.peer_id) == z77.B1(r2.k.peer_id)) goto L374;
     */
    /* JADX WARN: Code restructure failed: missing block: B:425:0x064a, code lost:
    
        r8 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:431:0x05ef, code lost:
    
        if (r2.R1() == r5.R1()) goto L374;
     */
    /* JADX WARN: Code restructure failed: missing block: B:449:0x0648, code lost:
    
        if (z77.B1(r8) == z77.B1(r5.k.fwd_from.from_id)) goto L374;
     */
    /* JADX WARN: Code restructure failed: missing block: B:482:0x0405, code lost:
    
        if (z77.B1(r5.k.peer_id) == z77.B1(r10.k.peer_id)) goto L257;
     */
    /* JADX WARN: Code restructure failed: missing block: B:483:0x047a, code lost:
    
        r11 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:489:0x0423, code lost:
    
        if (r10.R1() == r5.R1()) goto L257;
     */
    /* JADX WARN: Code restructure failed: missing block: B:506:0x0478, code lost:
    
        if (z77.B1(r11) == z77.B1(r5.k.fwd_from.from_id)) goto L257;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:119:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0255 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0491  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x04a0  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x04e9  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x04f2  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0664  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0671  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x068d  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0691  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0694  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x06a8  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x06c2  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x06e9  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x06f6  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0708  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x075c  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0766  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x0939  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x094e  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x095d  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x074d  */
    /* JADX WARN: Removed duplicated region for block: B:408:0x06eb  */
    /* JADX WARN: Removed duplicated region for block: B:411:0x06d0  */
    /* JADX WARN: Removed duplicated region for block: B:452:0x04ec  */
    /* JADX WARN: Removed duplicated region for block: B:528:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:529:0x0289  */
    /* JADX WARN: Type inference failed for: r15v16 */
    /* JADX WARN: Type inference failed for: r15v17, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v18 */
    @Override // cc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(zc9 zc9Var, int i) {
        TLRPC.UserFull userFull;
        TLObject tLObject;
        String str;
        pq0 pq0Var;
        int i2;
        int i3;
        int i4;
        z77 z77Var;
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
        ArrayList arrayList2;
        int i8;
        int i9;
        boolean z8;
        u77 u77Var;
        boolean z9;
        boolean z10;
        boolean z11;
        String str2;
        int indexOf;
        ?? r15;
        lr1 lr1Var;
        v77 v77Var;
        as1 as1Var;
        a aVar;
        int i10;
        byte b;
        a aVar2;
        a aVar3;
        boolean z12;
        boolean z13;
        r rVar;
        TLRPC.Message message;
        TLRPC.MessageFwdHeader messageFwdHeader;
        String str3;
        boolean equals;
        boolean z14;
        long j2;
        long j3;
        int i11;
        int i12;
        int i13;
        String str4;
        boolean z15;
        int i14;
        TLRPC.ChatFull chatFull;
        View view = zc9Var.a;
        ov1 ov1Var = this.R;
        fl6 fl6Var = ov1Var.w8;
        ArrayList arrayList3 = ov1Var.K4;
        HashMap hashMap = ov1Var.L4;
        if (i == this.x || i == this.y) {
            pq0 pq0Var2 = (pq0) view;
            if (rgc.B(ov1Var.f)) {
                pq0Var = pq0Var2;
                pq0Var.b(false, 0L, ue6.M0(2131745981, null), null, null, null);
            } else {
                TLRPC.User user = ov1Var.f;
                if (user == null || user.id != 489000) {
                    TL_bots.BotInfo botInfo = fl6Var.m() != 0 ? (TL_bots.BotInfo) fl6Var.f(ov1Var.f.id) : null;
                    boolean z16 = (botInfo == null || (TextUtils.isEmpty(botInfo.description) && botInfo.description_photo == null && botInfo.description_document == null)) && rgc.v(ov1Var.f) && (userFull = ov1Var.t8) != null && userFull.bot_manager_id != 0 && ov1Var.f.bot_can_edit;
                    TLRPC.User user2 = ov1Var.f;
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
                    if (z16) {
                        i2 = ((e) ov1Var).currentAccount;
                        str = bh3.k(i2, ov1Var.t8.bot_manager_id);
                    } else {
                        str = null;
                    }
                    pq0Var = pq0Var2;
                    pq0Var.b(true, j4, str5, tLObject, botInfo, str);
                } else {
                    pq0Var = pq0Var2;
                    pq0Var.b(false, 0L, ue6.M0(2131743259, null), null, null, null);
                }
            }
            ov1Var.Mc(pq0Var);
            return;
        }
        if (i == this.J) {
            ((zo0) view).setDialogId(ov1Var.a());
            return;
        }
        if (i == this.E) {
            lgc lgcVar = (lgc) view;
            TLRPC.EncryptedChat encryptedChat = ov1Var.h;
            long a = encryptedChat != null ? encryptedChat.user_id : ov1Var.a();
            lgcVar.b(a, ov1Var.getMessagesController().B1(a));
            return;
        }
        if (i == this.G || i == this.F) {
            ((dc2) view).setProgressVisible(ov1Var.b7 > 1);
            return;
        }
        if (i == this.I) {
            if (ov1Var.getMessagesController().B1(ov1Var.a()) != null) {
                ((rl1) view).setCustomText(ue6.a0(null, null, 2131751751, ue6.N(ov1Var.getConnectionsManager().getCurrentTime() - r0.name_change_date)));
                return;
            }
            return;
        }
        if (i == this.H) {
            if (ov1Var.getMessagesController().B1(ov1Var.a()) != null) {
                ((rl1) view).setCustomText(ue6.a0(null, null, 2131751750, ue6.N(ov1Var.getConnectionsManager().getCurrentTime() - r0.photo_change_date)));
                return;
            }
            return;
        }
        if (i == this.s) {
            rl1 rl1Var = (rl1) view;
            ov1Var.W5();
            rl1Var.setMessageObject(ov1Var.X3);
            int i15 = ov1Var.g4;
            if (i15 == 3) {
                rl1Var.setCustomText(ue6.M0(2131745609, null));
            } else if (i15 == 5) {
                rl1Var.setCustomText(ue6.M0(2131752644, null));
            } else if (i15 == 9) {
                rl1Var.setCustomText(ue6.M0(2131742438, null));
            }
            rl1Var.setAlpha(1.0f);
            rl1Var.setSpoilersSuppressed(ov1Var.A0.getScrollState() != 0);
            return;
        }
        if (i == this.w) {
            rl1 rl1Var2 = (rl1) view;
            ov1Var.X5();
            rl1Var2.setMessageObject(ov1Var.Y3);
            rl1Var2.setCustomText(ue6.M0(2131742439, null));
            rl1Var2.setAlpha(1.0f);
            rl1Var2.setSpoilersSuppressed(ov1Var.A0.getScrollState() != 0);
            return;
        }
        int i16 = this.K;
        if (i < i16 || i >= this.L) {
            return;
        }
        ArrayList arrayList4 = this.M ? this.N : this.O ? this.Q : ov1Var.M6;
        z77 z77Var2 = (z77) arrayList4.get(i - i16);
        if (!(view instanceof yc2)) {
            ArrayList arrayList5 = arrayList4;
            if (!(view instanceof rl1)) {
                if (view instanceof eg2) {
                    eg2 eg2Var = (eg2) view;
                    eg2Var.setText(ue6.M0(2131743480, null));
                    eg2Var.getTextView().setTranslationX(ov1Var.n7() / 2.0f);
                    if (ov1Var.W7 != 0) {
                        ov1Var.W7 = 0;
                        return;
                    }
                    return;
                }
                return;
            }
            if ((z77Var2 == null || !z77Var2.l0) && (i4 = (i3 = i + 1) - this.K) >= 0 && i4 < arrayList5.size()) {
                z77 z77Var3 = (z77) arrayList5.get(i3 - this.K);
                if (z77Var3 == null || !z77Var3.l0) {
                    z77Var = z77Var3;
                } else {
                    int i17 = i + 2;
                    int i18 = i17 - this.K;
                    z77Var = (i18 < 0 || i18 >= arrayList5.size()) ? null : (z77) arrayList5.get(i17 - this.K);
                }
                z = z77Var == null || !(z77Var2 == null || z77Var.Y1() == z77Var2.Y1());
            } else {
                z = false;
            }
            rl1 rl1Var3 = (rl1) view;
            rl1Var3.f0 = ov1Var.R7();
            rl1Var3.j0 = ov1Var.e8();
            ov1Var.d8();
            ov1Var.m7();
            rl1Var3.k0 = ov1Var.n7();
            rl1Var3.g0 = ae2.c0(ov1Var.e);
            rl1Var3.h0 = ae2.p0(ov1Var.e);
            rl1Var3.i0 = rgc.w(ov1Var.f);
            boolean z17 = rl1Var3.l0 != z;
            rl1Var3.l0 = z;
            rl1Var3.i0(z77Var2, z17);
            rl1Var3.setAlpha(1.0f);
            rl1Var3.setShowTopic(true);
            rl1Var3.setSpoilersSuppressed(ov1Var.A0.getScrollState() != 0);
            return;
        }
        yc2 yc2Var = (yc2) view;
        u77 u7 = ov1Var.u7(z77Var2);
        yc2Var.f6 = ov1Var.e != null || rgc.D(ov1Var.f) || rgc.B(ov1Var.f) || ov1Var.g4 == 7;
        yc2Var.E.a(false, false);
        yc2Var.g6 = rgc.w(ov1Var.f);
        yc2Var.s6 = ov1Var.b8();
        int i19 = ov1Var.g4;
        yc2Var.h6 = i19 == 3;
        yc2Var.i6 = i19 == 3 && ov1Var.ob;
        TLRPC.User user3 = ov1Var.f;
        yc2Var.j6 = user3 != null && user3.bot;
        yc2Var.k6 = ae2.T(ov1Var.e) && ov1Var.e.megagroup;
        yc2Var.l6 = ae2.c0(ov1Var.e);
        yc2Var.m6 = ae2.p0(ov1Var.e);
        yc2Var.n6 = ae2.c0(ov1Var.e) && ov1Var.x4 && ov1Var.c() == 1;
        yc2Var.o6 = (ov1Var.s4 != 0 || (yc2Var.l6 && ov1Var.x4)) && !yc2Var.m6;
        int i20 = ov1Var.g4;
        if (i20 != 1 && i20 != 9 && ae2.T(ov1Var.e)) {
            TLRPC.Chat chat = ov1Var.e;
            if (chat.has_link && !chat.megagroup) {
                z2 = true;
                yc2Var.p6 = z2;
                if (ov1Var.g4 == 0) {
                    if (!ov1Var.X4.containsKey(Integer.valueOf(z77Var2.e1()))) {
                        if (u7 != null) {
                            ArrayList arrayList6 = u7.d;
                            if (!arrayList6.isEmpty()) {
                            }
                        }
                    }
                    z3 = true;
                    yc2Var.q6 = z3;
                    i5 = ov1Var.g4;
                    if (i5 != 1 || i5 == 9 || (chatFull = ov1Var.s8) == null) {
                        arrayList = arrayList4;
                        j = 0;
                    } else {
                        arrayList = arrayList4;
                        j = chatFull.linked_chat_id;
                    }
                    yc2Var.t6 = j;
                    if (i5 == 7 || ov1Var.d4 != 1) {
                        yc2Var.u6 = rgc.B(ov1Var.f);
                    } else {
                        yc2Var.u6 = rgc.A(z77.B0(z77Var2.k));
                    }
                    yc2Var.v6 = ov1Var.g4 == 2;
                    yc2Var.W6 = ov1Var.R7();
                    yc2Var.X6 = ov1Var.e8();
                    yc2Var.Y6 = ov1Var.d8();
                    yc2Var.Z6 = ov1Var.m7();
                    yc2Var.a7 = ov1Var.n7();
                    if (z77Var2.q4()) {
                        gl.L(yc2Var, new jc((byte) 10));
                    }
                    int i21 = i + 2;
                    if (u7 != null) {
                        ArrayList arrayList7 = u7.e;
                        r77 d2 = u7.d(z77Var2);
                        int i22 = -100;
                        if (d2 == null) {
                            z4 = false;
                            z5 = false;
                            z15 = false;
                            z6 = false;
                            i6 = -100;
                        } else if (u7.i) {
                            i22 = arrayList7.indexOf(d2) + i + 1;
                            i6 = arrayList7.indexOf(d2) + (i - arrayList7.size());
                            z4 = false;
                            z5 = false;
                            z15 = false;
                            z6 = false;
                        } else {
                            if ((d2.l & 4) != 0) {
                                i14 = u7.n ? arrayList7.indexOf(d2) + (i - arrayList7.size()) : arrayList7.indexOf(d2) + i + 1;
                                z15 = false;
                                z6 = false;
                            } else {
                                z15 = true;
                                z6 = true;
                                i14 = -100;
                            }
                            if ((d2.l & 8) != 0) {
                                i22 = u7.n ? arrayList7.indexOf(d2) + i + 1 : arrayList7.indexOf(d2) + (i - arrayList7.size());
                                z4 = false;
                            } else {
                                z4 = true;
                            }
                            z5 = z4;
                            i6 = i22;
                            i22 = i14;
                        }
                        int i23 = i22;
                        z7 = z15;
                        i7 = i23;
                    } else {
                        i6 = i - 1;
                        z4 = false;
                        z5 = false;
                        z6 = false;
                        i7 = i + 1;
                        z7 = false;
                    }
                    int d3 = d(i6);
                    d = d(i7);
                    d(i21);
                    if ((z77Var2.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && d3 == zc9Var.f) {
                        arrayList2 = arrayList;
                        z77 z77Var4 = (z77) arrayList2.get(i6 - this.K);
                        if (z77Var4.O3() != z77Var2.O3() || (Math.abs(z77Var4.k.date - z77Var2.k.date) > 300 && ov1Var.g4 != 9)) {
                            i13 = i7;
                            z5 = false;
                        } else {
                            i13 = i7;
                            z5 = true;
                        }
                        if (z5) {
                            TLRPC.Message message2 = z77Var4.k;
                            boolean z18 = z5;
                            i8 = i13;
                            if (message2 == null || message2.paid_message_stars <= 0) {
                                if (!z77Var2.y3() && !z77Var4.y3()) {
                                    if (ov1Var.e != null) {
                                        long Z0 = z77Var4.Z0();
                                        z18 = Z0 == z77Var2.Z0();
                                        if (!z4 && z18 && Z0 < 0 && ov1Var.e.megagroup && ov1Var.g4 != 9) {
                                            z18 = false;
                                        }
                                    } else {
                                        if (rgc.D(ov1Var.f) || rgc.B(ov1Var.f)) {
                                            if (!z77Var2.X3()) {
                                                if (!z77Var4.X3()) {
                                                }
                                            }
                                        } else if (ov1Var.g4 == 7) {
                                        }
                                        if (bh3.n(z77Var4.k.guestchat_via_from) != bh3.n(z77Var2.k.guestchat_via_from)) {
                                        }
                                    }
                                    z5 = z18;
                                    if (bh3.n(z77Var4.k.guestchat_via_from) != bh3.n(z77Var2.k.guestchat_via_from)) {
                                    }
                                } else if (z77Var2.y3() && z77Var4.y3() && Math.abs(z77Var4.k.fwd_from.date - z77Var2.k.fwd_from.date) <= 300) {
                                    TLRPC.MessageFwdHeader messageFwdHeader2 = z77Var4.k.fwd_from;
                                    String str6 = messageFwdHeader2.from_name;
                                    if (str6 == null || (str4 = z77Var2.k.fwd_from.from_name) == null) {
                                        TLRPC.Peer peer = messageFwdHeader2.from_id;
                                        if (peer != null) {
                                            if (z77Var2.k.fwd_from.from_id != null) {
                                            }
                                        }
                                    } else {
                                        z5 = str6.equals(str4);
                                        if (bh3.n(z77Var4.k.guestchat_via_from) != bh3.n(z77Var2.k.guestchat_via_from)) {
                                            z5 = false;
                                        }
                                    }
                                }
                            }
                            z5 = false;
                            if (bh3.n(z77Var4.k.guestchat_via_from) != bh3.n(z77Var2.k.guestchat_via_from)) {
                            }
                        } else {
                            i8 = i13;
                        }
                    } else {
                        arrayList2 = arrayList;
                        i8 = i7;
                    }
                    i9 = i8 - this.K;
                    if (i9 >= 0 || i9 >= arrayList2.size()) {
                        z8 = true;
                    } else {
                        z77 z77Var5 = (z77) arrayList2.get(i8 - this.K);
                        if (z77Var5 != null && z77Var5.l0) {
                            int i24 = i8 + 1;
                            int i25 = i24 - this.K;
                            z77Var5 = (i25 < 0 || i25 >= arrayList2.size()) ? null : (z77) arrayList2.get(i24 - this.K);
                        }
                        z8 = z77Var5 == null || z77Var5.Y1() != z77Var2.Y1();
                    }
                    int i26 = this.K;
                    boolean z19 = i == i26;
                    if (d == zc9Var.f) {
                        z77 z77Var6 = (z77) arrayList2.get(i8 - i26);
                        z7 = !(z77Var6.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && z77Var6.O3() == z77Var2.O3() && (Math.abs(z77Var6.k.date - z77Var2.k.date) <= 300 || ov1Var.g4 == 9);
                        if (z7) {
                            if (z77Var2.y3() || z77Var6.y3()) {
                                u77Var = u7;
                                if (z77Var2.y3() && z77Var6.y3() && Math.abs(z77Var2.k.fwd_from.date - z77Var6.k.fwd_from.date) <= 300) {
                                    TLRPC.MessageFwdHeader messageFwdHeader3 = z77Var6.k.fwd_from;
                                    String str7 = messageFwdHeader3.from_name;
                                    if (str7 == null || (str3 = z77Var2.k.fwd_from.from_name) == null) {
                                        TLRPC.Peer peer2 = messageFwdHeader3.from_id;
                                        if (peer2 != null && z77Var2.k.fwd_from.from_id != null) {
                                        }
                                    } else {
                                        equals = str7.equals(str3);
                                        z7 = equals;
                                        if (bh3.n(z77Var6.k.guestchat_via_from) != bh3.n(z77Var2.k.guestchat_via_from)) {
                                            z7 = false;
                                        }
                                    }
                                }
                                z7 = false;
                                if (bh3.n(z77Var6.k.guestchat_via_from) != bh3.n(z77Var2.k.guestchat_via_from)) {
                                }
                            } else {
                                if (ov1Var.e != null) {
                                    long Z02 = z77Var6.Z0();
                                    equals = (Z02 != z77Var2.Z0() || z77Var2.y3() || z77Var6.y3()) ? false : true;
                                    if (!z6 && equals && Z02 < 0 && ov1Var.e.megagroup && ov1Var.g4 != 9) {
                                        equals = false;
                                    }
                                    if (equals && ov1Var.U7()) {
                                        TLRPC.TL_forumTopic tL_forumTopic = z77Var2.j1;
                                        if (tL_forumTopic == null) {
                                            i12 = ((e) ov1Var).currentAccount;
                                            z14 = false;
                                            j2 = z77.b2(i12, z77Var2.k, true, false);
                                            u77Var = u7;
                                        } else {
                                            z14 = false;
                                            u77Var = u7;
                                            j2 = tL_forumTopic.id;
                                        }
                                        TLRPC.TL_forumTopic tL_forumTopic2 = z77Var6.j1;
                                        if (tL_forumTopic2 == null) {
                                            i11 = ((e) ov1Var).currentAccount;
                                            j3 = z77.b2(i11, z77Var6.k, true, z14);
                                        } else {
                                            j3 = tL_forumTopic2.id;
                                        }
                                    } else {
                                        u77Var = u7;
                                    }
                                    z7 = equals;
                                    if (bh3.n(z77Var6.k.guestchat_via_from) != bh3.n(z77Var2.k.guestchat_via_from)) {
                                    }
                                } else {
                                    u77Var = u7;
                                    if (rgc.D(ov1Var.f) || rgc.B(ov1Var.f)) {
                                        if (!z77Var2.X3() && !z77Var6.X3()) {
                                        }
                                        z7 = false;
                                        if (bh3.n(z77Var6.k.guestchat_via_from) != bh3.n(z77Var2.k.guestchat_via_from)) {
                                        }
                                    } else {
                                        if (ov1Var.g4 == 7) {
                                        }
                                        if (bh3.n(z77Var6.k.guestchat_via_from) != bh3.n(z77Var2.k.guestchat_via_from)) {
                                        }
                                    }
                                    z7 = equals;
                                    if (bh3.n(z77Var6.k.guestchat_via_from) != bh3.n(z77Var2.k.guestchat_via_from)) {
                                    }
                                }
                                equals = false;
                                z7 = equals;
                                if (bh3.n(z77Var6.k.guestchat_via_from) != bh3.n(z77Var2.k.guestchat_via_from)) {
                                }
                            }
                            if (ae2.T(ov1Var.e) && ov1Var.e.megagroup && z77Var2.Z0() <= 0 && (messageFwdHeader = z77Var2.k.fwd_from) != null && (messageFwdHeader.saved_from_peer instanceof TLRPC.TL_peerChannel)) {
                                if (!z6) {
                                    z7 = false;
                                }
                                if (!z4) {
                                    z5 = false;
                                }
                            }
                            if (!z6 && (message = z77Var2.k) != null && message.paid_message_stars > 0) {
                                z7 = false;
                            }
                            boolean z20 = false;
                            z77Var2.f6(false);
                            u77 u77Var2 = u77Var;
                            if (u77Var != null) {
                                ArrayList arrayList8 = u77Var2.d;
                                int i27 = 0;
                                while (i27 < arrayList8.size()) {
                                    ((z77) arrayList8.get(i27)).f6(z20);
                                    i27++;
                                    z20 = false;
                                }
                            }
                            if (ov1Var.pb) {
                                z9 = z5;
                                z10 = z7;
                            } else {
                                if (u77Var2 != null) {
                                    z11 = true;
                                    z9 = false;
                                    z10 = false;
                                    yc2Var.setShowTopic(z11);
                                    yc2Var.z3(z77Var2, u77Var2, z9, z10, z8, z19);
                                    yc2Var.setSpoilersSuppressed(ov1Var.A0.getScrollState() != 0);
                                    yc2Var.setHighlighted(ov1Var.e8 == Integer.MAX_VALUE && z77Var2.e1() == ov1Var.e8);
                                    if (yc2Var.x6) {
                                        if (ov1Var.i8 != null) {
                                            long currentTimeMillis = System.currentTimeMillis();
                                            yc2Var.w3(true, ov1Var.l8, ov1Var.i8, ov1Var.g8 || currentTimeMillis - ov1Var.h8 < 200);
                                            if (ov1Var.g8) {
                                                ov1Var.h8 = currentTimeMillis;
                                            }
                                            ov1Var.g8 = false;
                                        } else {
                                            Integer num = ov1Var.j8;
                                            if (num != null) {
                                                yc2Var.u3(num.intValue());
                                            } else {
                                                byte[] bArr = ov1Var.k8;
                                                if (bArr != null) {
                                                    yc2Var.s3(bArr);
                                                }
                                            }
                                        }
                                        if (ov1Var.e8 != Integer.MAX_VALUE) {
                                            ov1Var.Dc();
                                        }
                                        indexOf = arrayList3.indexOf(z77Var2);
                                        if (indexOf != -1) {
                                            if (z77Var2.D == 5 && (rVar = ov1Var.q3) != null && rVar.getTextureView() != null) {
                                                vm1 vm1Var = ov1Var.I7;
                                                if (vm1Var != null) {
                                                    gl.r(vm1Var);
                                                    ov1Var.I7 = null;
                                                }
                                                yc2Var.getViewTreeObserver().addOnPreDrawListener(new vt1(this, yc2Var, (byte) 0));
                                            } else if ((z77Var2.M2() && !z77Var2.I2()) || ((v77Var = z77Var2.N1) != null && v77Var.h)) {
                                                if (!z77Var2.N1.h || (as1Var = ov1Var.a0) == null || as1Var.M0 == null) {
                                                    yc2Var.getViewTreeObserver().addOnPreDrawListener(new vt1(this, yc2Var, (byte) 1));
                                                } else {
                                                    aVar = ((e) ov1Var).actionBar;
                                                    if (aVar.getVisibility() == 0) {
                                                        aVar2 = ((e) ov1Var).actionBar;
                                                        int translationY = (int) aVar2.getTranslationY();
                                                        aVar3 = ((e) ov1Var).actionBar;
                                                        int measuredHeight = aVar3.getMeasuredHeight() + translationY;
                                                        ms1 ms1Var = ov1Var.D1;
                                                        int currentHeight = measuredHeight + (ms1Var != null ? ms1Var.getCurrentHeight() : 0);
                                                        xr1 xr1Var = ov1Var.E1;
                                                        int currentHeight2 = currentHeight + (xr1Var != null ? xr1Var.getCurrentHeight() : 0);
                                                        z12 = ((e) ov1Var).inPreviewMode;
                                                        i10 = (z12 ? gl.m : 0) + currentHeight2;
                                                    } else {
                                                        i10 = 0;
                                                    }
                                                    float f = i10 + ov1Var.S9;
                                                    float height = ov1Var.fragmentView == null ? 0.0f : r8.getHeight();
                                                    z97 z97Var = ov1Var.a0.M0;
                                                    Rect rect = z97Var.y0;
                                                    if (!z97Var.u0) {
                                                        z97Var.r = true;
                                                        z97Var.u0 = true;
                                                        q97 q97Var = z97Var.X;
                                                        if (q97Var != null) {
                                                            q97Var.invalidate();
                                                        }
                                                        pz1 pz1Var = z97Var.W;
                                                        if (pz1Var != null) {
                                                            pz1Var.invalidate();
                                                        }
                                                        if (z97Var.Q != null) {
                                                            z97Var.v0 = yc2Var;
                                                            yc2Var.setVisibility(4);
                                                            z97Var.w0 = f;
                                                            z97Var.x0 = height;
                                                            yc2 yc2Var2 = z97Var.Q;
                                                            yc2 yc2Var3 = z97Var.v0;
                                                            yc2Var2.f6 = yc2Var3.f6;
                                                            yc2Var2.o6 = yc2Var3.o6;
                                                            yc2Var2.h6 = yc2Var3.h6;
                                                            yc2Var2.j6 = yc2Var3.j6;
                                                            yc2Var2.l6 = yc2Var3.l6;
                                                            yc2Var2.n6 = yc2Var3.n6;
                                                            yc2Var2.z3(yc2Var.getMessageObject(), null, yc2Var.K2(), yc2Var.L2(), yc2Var.C2(), false);
                                                            fd2 transitionParams = z97Var.Q.getTransitionParams();
                                                            transitionParams.h = z97Var.Q.getTransitionParams().a();
                                                            Rect rect2 = transitionParams.E0;
                                                            transitionParams.L1 = 0.0f;
                                                            if (z97Var.Q.getTransitionParams().E0.left == z97Var.Q.getBackgroundDrawableLeft() && rect2.top == z97Var.Q.getBackgroundDrawableTop() && rect2.bottom == z97Var.Q.getBackgroundDrawableBottom()) {
                                                                b = 1;
                                                            } else {
                                                                rect.bottom = -(z97Var.Q.getBackgroundDrawableBottom() - rect2.bottom);
                                                                rect.top = -(z97Var.Q.getBackgroundDrawableTop() - rect2.top);
                                                                if (yc2Var.getMessageObject().O3()) {
                                                                    rect.left = -(z97Var.Q.getBackgroundDrawableLeft() - rect2.left);
                                                                    rect.right = 0;
                                                                } else {
                                                                    rect.left = 0;
                                                                    rect.right = z97Var.Q.getBackgroundDrawableRight() - rect2.right;
                                                                }
                                                                b = 1;
                                                                transitionParams.x0 = true;
                                                            }
                                                            int i28 = z97Var.Q.Dc;
                                                        } else {
                                                            b = 1;
                                                        }
                                                        z97Var.c(new k97(z97Var, b), false);
                                                        z97Var.F.invalidate();
                                                        or7.f(z97Var.c).n(z97Var, or7.v3);
                                                    }
                                                    ov1Var.a0.M0 = null;
                                                }
                                            }
                                            arrayList3.remove(indexOf);
                                            as1 as1Var2 = ov1Var.a0;
                                            Runnable runnable = as1Var2.g0;
                                            if (runnable != null) {
                                                gl.r(runnable);
                                                z13 = true;
                                                as1Var2.h0 = true;
                                                as1Var2.g0.run();
                                                as1Var2.g0 = null;
                                            } else {
                                                z13 = true;
                                            }
                                            ov1Var.a0.R0(z13);
                                        }
                                        if (!hashMap.isEmpty() && hashMap.containsKey(z77Var2.F0())) {
                                            hashMap.remove(z77Var2.F0());
                                            lr1Var = ov1Var.B0;
                                            if (lr1Var != null) {
                                                ab2 ab2Var = ov1Var.h1;
                                                lr1Var.O = zc9Var;
                                                lr1Var.P = ab2Var;
                                                r15 = 0;
                                                lr1Var.N = false;
                                                if (yc2Var.Bb) {
                                                    yc2Var.Bb = r15;
                                                    yc2Var.setVisibility(r15);
                                                }
                                                ov1Var.Vb(yc2Var);
                                            }
                                        }
                                        r15 = 0;
                                        if (yc2Var.Bb) {
                                        }
                                        ov1Var.Vb(yc2Var);
                                    }
                                    if (ov1Var.g4 == 7 && ov1Var.J3 != null && (str2 = ov1Var.I3) != null) {
                                        yc2Var.v3(str2);
                                    }
                                    if (ov1Var.e8 != Integer.MAX_VALUE) {
                                    }
                                    indexOf = arrayList3.indexOf(z77Var2);
                                    if (indexOf != -1) {
                                    }
                                    if (!hashMap.isEmpty()) {
                                        hashMap.remove(z77Var2.F0());
                                        lr1Var = ov1Var.B0;
                                        if (lr1Var != null) {
                                        }
                                    }
                                    r15 = 0;
                                    if (yc2Var.Bb) {
                                    }
                                    ov1Var.Vb(yc2Var);
                                }
                                z10 = z5;
                                z9 = z7;
                            }
                            z11 = true;
                            yc2Var.setShowTopic(z11);
                            yc2Var.z3(z77Var2, u77Var2, z9, z10, z8, z19);
                            yc2Var.setSpoilersSuppressed(ov1Var.A0.getScrollState() != 0);
                            yc2Var.setHighlighted(ov1Var.e8 == Integer.MAX_VALUE && z77Var2.e1() == ov1Var.e8);
                            if (yc2Var.x6) {
                            }
                            if (ov1Var.g4 == 7) {
                                yc2Var.v3(str2);
                            }
                            if (ov1Var.e8 != Integer.MAX_VALUE) {
                            }
                            indexOf = arrayList3.indexOf(z77Var2);
                            if (indexOf != -1) {
                            }
                            if (!hashMap.isEmpty()) {
                            }
                            r15 = 0;
                            if (yc2Var.Bb) {
                            }
                            ov1Var.Vb(yc2Var);
                        }
                    }
                    u77Var = u7;
                    if (ae2.T(ov1Var.e)) {
                        if (!z6) {
                        }
                        if (!z4) {
                        }
                    }
                    if (!z6) {
                        z7 = false;
                    }
                    boolean z202 = false;
                    z77Var2.f6(false);
                    u77 u77Var22 = u77Var;
                    if (u77Var != null) {
                    }
                    if (ov1Var.pb) {
                    }
                    z11 = true;
                    yc2Var.setShowTopic(z11);
                    yc2Var.z3(z77Var2, u77Var22, z9, z10, z8, z19);
                    yc2Var.setSpoilersSuppressed(ov1Var.A0.getScrollState() != 0);
                    yc2Var.setHighlighted(ov1Var.e8 == Integer.MAX_VALUE && z77Var2.e1() == ov1Var.e8);
                    if (yc2Var.x6) {
                    }
                    if (ov1Var.g4 == 7) {
                    }
                    if (ov1Var.e8 != Integer.MAX_VALUE) {
                    }
                    indexOf = arrayList3.indexOf(z77Var2);
                    if (indexOf != -1) {
                    }
                    if (!hashMap.isEmpty()) {
                    }
                    r15 = 0;
                    if (yc2Var.Bb) {
                    }
                    ov1Var.Vb(yc2Var);
                }
                z3 = false;
                yc2Var.q6 = z3;
                i5 = ov1Var.g4;
                if (i5 != 1) {
                }
                arrayList = arrayList4;
                j = 0;
                yc2Var.t6 = j;
                if (i5 == 7) {
                }
                yc2Var.u6 = rgc.B(ov1Var.f);
                yc2Var.v6 = ov1Var.g4 == 2;
                yc2Var.W6 = ov1Var.R7();
                yc2Var.X6 = ov1Var.e8();
                yc2Var.Y6 = ov1Var.d8();
                yc2Var.Z6 = ov1Var.m7();
                yc2Var.a7 = ov1Var.n7();
                if (z77Var2.q4()) {
                }
                int i212 = i + 2;
                if (u7 != null) {
                }
                int d32 = d(i6);
                d = d(i7);
                d(i212);
                if (z77Var2.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) {
                }
                arrayList2 = arrayList;
                i8 = i7;
                i9 = i8 - this.K;
                if (i9 >= 0) {
                }
                z8 = true;
                int i262 = this.K;
                if (i == i262) {
                }
                if (d == zc9Var.f) {
                }
                u77Var = u7;
                if (ae2.T(ov1Var.e)) {
                }
                if (!z6) {
                }
                boolean z2022 = false;
                z77Var2.f6(false);
                u77 u77Var222 = u77Var;
                if (u77Var != null) {
                }
                if (ov1Var.pb) {
                }
                z11 = true;
                yc2Var.setShowTopic(z11);
                yc2Var.z3(z77Var2, u77Var222, z9, z10, z8, z19);
                yc2Var.setSpoilersSuppressed(ov1Var.A0.getScrollState() != 0);
                yc2Var.setHighlighted(ov1Var.e8 == Integer.MAX_VALUE && z77Var2.e1() == ov1Var.e8);
                if (yc2Var.x6) {
                }
                if (ov1Var.g4 == 7) {
                }
                if (ov1Var.e8 != Integer.MAX_VALUE) {
                }
                indexOf = arrayList3.indexOf(z77Var2);
                if (indexOf != -1) {
                }
                if (!hashMap.isEmpty()) {
                }
                r15 = 0;
                if (yc2Var.Bb) {
                }
                ov1Var.Vb(yc2Var);
            }
        }
        z2 = false;
        yc2Var.p6 = z2;
        if (ov1Var.g4 == 0) {
        }
        z3 = false;
        yc2Var.q6 = z3;
        i5 = ov1Var.g4;
        if (i5 != 1) {
        }
        arrayList = arrayList4;
        j = 0;
        yc2Var.t6 = j;
        if (i5 == 7) {
        }
        yc2Var.u6 = rgc.B(ov1Var.f);
        yc2Var.v6 = ov1Var.g4 == 2;
        yc2Var.W6 = ov1Var.R7();
        yc2Var.X6 = ov1Var.e8();
        yc2Var.Y6 = ov1Var.d8();
        yc2Var.Z6 = ov1Var.m7();
        yc2Var.a7 = ov1Var.n7();
        if (z77Var2.q4()) {
        }
        int i2122 = i + 2;
        if (u7 != null) {
        }
        int d322 = d(i6);
        d = d(i7);
        d(i2122);
        if (z77Var2.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) {
        }
        arrayList2 = arrayList;
        i8 = i7;
        i9 = i8 - this.K;
        if (i9 >= 0) {
        }
        z8 = true;
        int i2622 = this.K;
        if (i == i2622) {
        }
        if (d == zc9Var.f) {
        }
        u77Var = u7;
        if (ae2.T(ov1Var.e)) {
        }
        if (!z6) {
        }
        boolean z20222 = false;
        z77Var2.f6(false);
        u77 u77Var2222 = u77Var;
        if (u77Var != null) {
        }
        if (ov1Var.pb) {
        }
        z11 = true;
        yc2Var.setShowTopic(z11);
        yc2Var.z3(z77Var2, u77Var2222, z9, z10, z8, z19);
        yc2Var.setSpoilersSuppressed(ov1Var.A0.getScrollState() != 0);
        yc2Var.setHighlighted(ov1Var.e8 == Integer.MAX_VALUE && z77Var2.e1() == ov1Var.e8);
        if (yc2Var.x6) {
        }
        if (ov1Var.g4 == 7) {
        }
        if (ov1Var.e8 != Integer.MAX_VALUE) {
        }
        indexOf = arrayList3.indexOf(z77Var2);
        if (indexOf != -1) {
        }
        if (!hashMap.isEmpty()) {
        }
        r15 = 0;
        if (yc2Var.Bb) {
        }
        ov1Var.Vb(yc2Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v17, types: [pq0, tt1] */
    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        int i3;
        ut1 ut1Var;
        int i4;
        View view2;
        int i5;
        ov1 ov1Var = this.R;
        if (i == 0) {
            i5 = ((e) ov1Var).currentAccount;
            yc2 yc2Var = new yc2(this.h, i5, true, ov1Var.bb, ov1Var.Da);
            yc2Var.setResourcesProvider(ov1Var.Da);
            yu1 yu1Var = ov1Var.od;
            if (yu1Var == null) {
                yu1Var = new yu1(ov1Var);
                ov1Var.od = yu1Var;
            }
            yc2Var.setDelegate(yu1Var);
            yc2Var.kc = ov1Var.Ic;
            view = yc2Var;
            if (ov1Var.h == null) {
                yc2Var.setAllowAssistant(true);
                view = yc2Var;
            }
        } else {
            Context context = this.h;
            if (i == 1) {
                ot1 ot1Var = new ot1(ov1Var.Da, context, true);
                ot1Var.setInvalidateColors(true);
                ot1Var.setDelegate(new st1(this));
                view = ot1Var;
            } else {
                if (i == 2) {
                    eg2 eg2Var = new eg2(context, ov1Var.Da);
                    view2 = eg2Var;
                    if (!ov1Var.T7()) {
                        cub.X(eg2Var.getTextView(), etb.wf, ov1Var.Da);
                        cub.x(eg2Var.getBackgroundLayout(), eg2Var.getBackgroundLayout().getBackground(), etb.xf, ov1Var.Da, PorterDuff.Mode.MULTIPLY);
                        view2 = eg2Var;
                    }
                } else {
                    if (i == 3) {
                        i4 = ((e) ov1Var).currentAccount;
                        ?? tt1Var = new tt1(this, context, i4, ov1Var.Da);
                        tt1Var.setDelegate(new fe1((Object) this, (byte) 11));
                        ut1Var = tt1Var;
                    } else if (i == 4) {
                        view2 = new dc2(context, ov1Var.Da);
                    } else if (i == 6) {
                        i3 = ((e) ov1Var).currentAccount;
                        view2 = new lgc(i3, ov1Var.Da, context);
                    } else if (i == 7) {
                        view2 = new rl1(ov1Var.Da, context, false);
                    } else if (i == 8) {
                        i2 = ((e) ov1Var).currentAccount;
                        ut1Var = new ut1(this, context, i2, ov1Var.Da);
                    } else if (i == 10) {
                        gd2 gd2Var = new gd2(context, ov1Var.Da);
                        yu1 yu1Var2 = ov1Var.od;
                        if (yu1Var2 == null) {
                            yu1Var2 = new yu1(ov1Var);
                            ov1Var.od = yu1Var2;
                        }
                        gd2Var.setDelegate(yu1Var2);
                        view2 = gd2Var;
                    } else {
                        view = null;
                    }
                    view = ut1Var;
                }
                view = view2;
            }
        }
        return rw6.h(view, view, -1, -2);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x023f  */
    @Override // cc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y(zc9 zc9Var) {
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
        String V1;
        qf7 qf7Var;
        ov1 ov1Var = this.R;
        View view = zc9Var.a;
        if ((view instanceof yc2) || (view instanceof rl1)) {
            ov1Var.P7();
        }
        boolean z8 = view instanceof yc2;
        boolean z9 = true;
        if (z8) {
            yc2 yc2Var = (yc2) view;
            z77 messageObject = yc2Var.getMessageObject();
            yc2Var.W6 = ov1Var.R7();
            yc2Var.X6 = ov1Var.e8();
            yc2Var.Y6 = ov1Var.d8();
            yc2Var.Z6 = ov1Var.m7();
            yc2Var.a7 = ov1Var.n7();
            yc2Var.J3(-1, true, false);
            z77 z77Var = ov1Var.V3;
            if (z77Var != null && z77Var.T(messageObject)) {
                yc2Var.J3(ov1Var.W3 ? 1 : 0, false, false);
            }
            if (messageObject.G2() && (V1 = messageObject.V1()) != null && (qf7Var = (qf7) ov1Var.getMessagesController().C3.get(V1.replace("️", ""))) != null) {
                MediaController mediaController = ov1Var.getMediaController();
                k5 accountInstance = ov1Var.getAccountInstance();
                mediaController.getClass();
                Utilities.d.c(new kg((Object) mediaController, (Object) qf7Var, (Object) accountInstance, z9, (byte) 23));
            }
            if (messageObject.f6(false)) {
                yc2Var.z3(messageObject, yc2Var.getCurrentMessagesGroup(), yc2Var.K2(), yc2Var.L2(), yc2Var.C2(), yc2Var.G2());
            } else {
                u77 currentMessagesGroup = yc2Var.getCurrentMessagesGroup();
                if (currentMessagesGroup != null) {
                    ArrayList arrayList = currentMessagesGroup.d;
                    for (int i = 0; i < arrayList.size(); i++) {
                        ((z77) arrayList.get(i)).f6(false);
                    }
                }
            }
            aVar = ((e) ov1Var).actionBar;
            if (aVar.C() || ov1Var.b8()) {
                ov1Var.g8 = false;
                ov1Var.h8 = 0L;
                ov1Var.i8 = null;
                ArrayList arrayList2 = ov1Var.p4;
                yc2Var.m3(arrayList2 == null || !arrayList2.contains(messageObject), false);
                int i2 = z77.B0(messageObject.k) == ov1Var.l6 ? 0 : 1;
                if (ov1Var.o6[i2].indexOfKey(messageObject.e1()) >= 0) {
                    ov1Var.Gb(messageObject, yc2Var, i2, false);
                    z3 = true;
                } else {
                    yc2Var.setDrawSelectionBackground(false);
                    yc2Var.o3(false, false, false);
                    z3 = false;
                }
                z4 = true;
                z5 = z3;
            } else {
                yc2Var.setDrawSelectionBackground(false);
                yc2Var.o3(false, false, false);
                yc2Var.m3(false, false);
                z5 = false;
                z4 = false;
            }
            yc2Var.n3(!z4, z4 && z5);
            if (ov1Var.g4 != 7 || ov1Var.J3 == null || (str = ov1Var.I3) == null) {
                ds1 ds1Var = ov1Var.g3;
                if (ds1Var != null && ds1Var.getVisibility() == 0) {
                    if (ov1Var.getMediaDataController().c1[z77.B0(messageObject.k) == ov1Var.d7 ? (char) 1 : (char) 0].indexOfKey(messageObject.e1()) >= 0 && ov1Var.getMediaDataController().e1 != null) {
                        yc2Var.v3(ov1Var.getMediaDataController().e1);
                    }
                }
                yc2Var.v3(null);
            } else {
                yc2Var.v3(str);
            }
            z6 = ((e) ov1Var).inPreviewMode;
            if (!z6 || !yc2Var.x6) {
                if (ov1Var.e8 != Integer.MAX_VALUE) {
                    if (yc2Var.getMessageObject() == null || yc2Var.getMessageObject().e1() != ov1Var.e8) {
                        if (yc2Var.getCurrentMessagesGroup() != null) {
                            u77 currentMessagesGroup2 = yc2Var.getCurrentMessagesGroup();
                            int i3 = ov1Var.e8;
                            ArrayList arrayList3 = currentMessagesGroup2.d;
                            for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                                z77 z77Var2 = (z77) arrayList3.get(i4);
                                if (z77Var2 == null || z77Var2.e1() != i3) {
                                }
                            }
                        }
                    }
                    z7 = true;
                    yc2Var.setHighlighted(z7);
                    if (yc2Var.x6) {
                        if (ov1Var.i8 != null) {
                            long currentTimeMillis = System.currentTimeMillis();
                            if (!yc2Var.w3(true, ov1Var.l8, ov1Var.i8, ov1Var.g8 || currentTimeMillis - ov1Var.h8 < 200) && ov1Var.f8) {
                                p31.b0(ov1Var).Q(R.raw.error, 36, ue6.M0(2131746149, null)).k(true);
                            }
                            ov1Var.f8 = false;
                            if (ov1Var.g8) {
                                ov1Var.h8 = currentTimeMillis;
                            }
                            ov1Var.g8 = false;
                        } else {
                            Integer num = ov1Var.j8;
                            if (num != null) {
                                yc2Var.u3(num.intValue());
                            } else {
                                byte[] bArr = ov1Var.k8;
                                if (bArr != null) {
                                    yc2Var.s3(bArr);
                                }
                            }
                        }
                    }
                    if (ov1Var.e8 != Integer.MAX_VALUE) {
                        ov1Var.Dc();
                    }
                }
                z7 = false;
                yc2Var.setHighlighted(z7);
                if (yc2Var.x6) {
                }
                if (ov1Var.e8 != Integer.MAX_VALUE) {
                }
            }
        } else if (view instanceof rl1) {
            rl1 rl1Var = (rl1) view;
            rl1Var.f0 = ov1Var.R7();
            rl1Var.j0 = ov1Var.e8();
            ov1Var.d8();
            ov1Var.m7();
            rl1Var.k0 = ov1Var.n7();
        } else if (view instanceof eg2) {
            ((eg2) view).getTextView().setTranslationX(ov1Var.n7() / 2.0f);
        }
        int b = zc9Var.b();
        int i5 = this.K;
        if (b < i5 || b >= this.L) {
            return;
        }
        z77 z77Var3 = (z77) (this.M ? this.N : this.O ? this.Q : ov1Var.M6).get(b - i5);
        if (z77Var3 == null || (message = z77Var3.k) == null || !message.media_unread || !message.mentioned) {
            return;
        }
        z = ((e) ov1Var).inPreviewMode;
        if (!z && ov1Var.g4 == 0 && !z77.Q4(z77Var3.k) && !z77Var3.g4()) {
            int i6 = ov1Var.D6 - 1;
            ov1Var.D6 = i6;
            if (i6 <= 0) {
                ov1Var.D6 = 0;
                ov1Var.E6 = true;
                ov1Var.lc(false);
            } else {
                ov1Var.y1.c(2, i6, true);
            }
            ov1Var.getMessagesController().v3(ae2.T(ov1Var.e) ? ov1Var.e.id : 0L, z77Var3.e1(), ov1Var.l6);
            z77Var3.k.media_unread = false;
        }
        if (z8) {
            yc2 yc2Var2 = (yc2) view;
            z2 = ((e) ov1Var).inPreviewMode;
            if (z2) {
                yc2Var2.setHighlighted(true);
            } else {
                yc2Var2.r3();
            }
        }
    }
}
