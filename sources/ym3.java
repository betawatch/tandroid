// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public class ym3 extends fg9 implements gi3 {
    public boolean E;
    public boolean F;
    public final int G;
    public boolean H;
    public boolean I;
    public long J;
    public boolean K;
    public km3 L;
    public sk3 M;
    public Drawable P;
    public final vm3 Q;
    public boolean R;
    public final om3 S;
    public boolean T;
    public final TLRPC.RequestPeerType U;
    public boolean V;
    public final long W;
    public boolean a0;
    public final Context c;
    public ArrayList d;
    public boolean e;
    public int f;
    public int h;
    public boolean n;
    public final int r;
    public long s;
    public int w;
    public final boolean x;
    public final ArrayList y;
    public ArrayList N = new ArrayList();
    public ArrayList O = new ArrayList();
    public int X = 10;
    public final LongSparseIntArray Y = new LongSparseIntArray();
    public final HashMap Z = new HashMap();
    public int b0 = -1;

    static {
        boolean z = o21.a;
    }

    public ym3(om3 om3Var, Context context, int i, int i2, boolean z, ArrayList arrayList, int i3, TLRPC.RequestPeerType requestPeerType) {
        this.c = context;
        this.S = om3Var;
        this.h = i;
        this.r = i2;
        this.x = z;
        this.E = i2 == 0 && i == 0 && !z;
        this.y = arrayList;
        this.G = i3;
        this.W = om3Var.a3;
        if (i2 == 0) {
            vm3 vm3Var = new vm3();
            vm3Var.a = new HashSet();
            vm3Var.b = new HashSet();
            vm3Var.c = new HashSet();
            vm3Var.d = new ArrayList();
            vm3Var.e = new vc(vm3Var, (byte) 29);
            this.Q = vm3Var;
        }
        this.U = requestPeerType;
    }

    public static void E(View view, Drawable drawable) {
        if (drawable != null) {
            try {
                izb.x(view, drawable, gyb.V6, null, PorterDuff.Mode.MULTIPLY);
            } catch (Exception e) {
                cg4.g(e, true);
                return;
            }
        }
        int i = gyb.U6;
        yc3 yc3Var = new yc3((byte) 19);
        yc3 yc3Var2 = new yc3((byte) 20);
        int P = izb.P(i, -1, 0, 0.0f, null);
        yc3Var2.e(P, view);
        czb w = izb.w(101, view);
        w.c(i, -1, 0, 0.0f, null);
        w.n = yc3Var;
        w.o = yc3Var2;
        w.m = false;
        w.g = P;
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        int i = hh9Var.f;
        return (i == 1 || i == 5 || i == 3 || i == 8 || i == 7 || i == 10 || i == 11 || i == 13 || i == 15 || i == 16 || i == 18 || i == 19 || i == 20) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int F() {
        boolean z;
        if (this.W == 0) {
            if (this.S.J3(this.h)) {
                z = true;
                int i = this.h;
                int i2 = this.G;
                int i3 = this.r;
                if (!z) {
                    return (i == 0 || oj7.s1(i2).W1.get(i3)) ? 4 : 3;
                }
                if (i == 7 || i == 8) {
                    return oj7.s1(i2).W1.get(i3) ? 2 : 3;
                }
                if (i3 != 1) {
                    return this.d != null ? 1 : 0;
                }
                return 2;
            }
        }
        z = false;
        int i4 = this.h;
        int i22 = this.G;
        int i32 = this.r;
        if (!z) {
        }
    }

    public final int G(long j) {
        for (int i = 0; i < this.N.size(); i++) {
            if (((wm3) this.N.get(i)).c != null && ((wm3) this.N.get(i)).c.id == j) {
                return i;
            }
        }
        return -1;
    }

    public final int H(int i) {
        if (this.F) {
            i--;
        }
        if (this.E) {
            i = zu2.i(2, i, oj7.s1(this.G).s);
        }
        if (this.n && this.h == 3) {
            i--;
        }
        int i2 = this.h;
        return (i2 == 11 || i2 == 13) ? i - 2 : i2 == 12 ? i - 1 : i;
    }

    public final ti7 I() {
        int i = this.h;
        if (i == 7 || i == 8) {
            return oj7.s1(this.G).N[this.h - 7];
        }
        return null;
    }

    public final Object J(int i) {
        if (i < 0 || i >= this.N.size()) {
            return null;
        }
        wm3 wm3Var = (wm3) this.N.get(i);
        String str = wm3Var.l;
        TLRPC.TL_contact tL_contact = wm3Var.e;
        if (str != null) {
            return str;
        }
        TLRPC.Chat chat = wm3Var.m;
        if (chat != null) {
            return chat;
        }
        TLRPC.User user = wm3Var.n;
        if (user != null) {
            return user;
        }
        TLRPC.Dialog dialog = wm3Var.c;
        if (dialog != null) {
            return dialog;
        }
        if (tL_contact != null) {
            return oj7.s1(this.G).X1(Long.valueOf(tL_contact.user_id));
        }
        TLRPC.RecentMeUrl recentMeUrl = wm3Var.d;
        if (recentMeUrl != null) {
            return recentMeUrl;
        }
        return null;
    }

    public final void N(gg9 gg9Var, boolean z) {
        this.K = z;
        for (int i = 0; i < gg9Var.getChildCount(); i++) {
            if (gg9Var.getChildAt(i) instanceof ki3) {
                ((ki3) gg9Var.getChildAt(i)).e = z;
            }
        }
        for (int i2 = 0; i2 < gg9Var.getCachedChildCount(); i2++) {
            if (gg9Var.R(i2) instanceof ki3) {
                ((ki3) gg9Var.R(i2)).e = z;
            }
        }
        for (int i3 = 0; i3 < gg9Var.getHiddenChildCount(); i3++) {
            if (gg9Var.Y(i3) instanceof ki3) {
                ((ki3) gg9Var.Y(i3)).e = z;
            }
        }
        for (int i4 = 0; i4 < gg9Var.getAttachedScrapChildCount(); i4++) {
            if (gg9Var.Q(i4) instanceof ki3) {
                ((ki3) gg9Var.Q(i4)).e = z;
            }
        }
    }

    public boolean O() {
        return false;
    }

    public final void P(boolean z) {
        int i = this.G;
        if (this.d != null) {
            if (!z || SystemClock.elapsedRealtime() - this.J >= 2000) {
                this.J = SystemClock.elapsedRealtime();
                byte b = 1;
                try {
                    int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
                    Collections.sort(this.d, new ex2(oj7.s1(i), currentTime, b));
                    if (z) {
                        f();
                    }
                } catch (Exception e) {
                    cg4.g(e, true);
                }
            }
        }
    }

    public final void Q() {
        this.E = this.r == 0 && this.h == 0 && !this.x && !oj7.s1(this.G).s.isEmpty();
    }

    /* JADX WARN: Code restructure failed: missing block: B:298:0x01c5, code lost:
    
        if (r11 != r16) goto L88;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x040f  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x04b5  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x04e2 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:253:0x04ea  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0269 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void R() {
        long j;
        ArrayList o3;
        int i;
        boolean z;
        int i2;
        int i3;
        TLRPC.Dialog dialog;
        boolean z2;
        int i4;
        TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates;
        TLRPC.RequestPeerType requestPeerType;
        int i5;
        ArrayList arrayList;
        int i6;
        ArrayList arrayList2;
        ArrayList arrayList3;
        boolean z3;
        TLRPC.Dialog dialog2;
        int i7;
        boolean z4;
        int i8;
        TLRPC.Dialog dialog3;
        ArrayList arrayList4;
        String M0;
        ArrayList arrayList5;
        long j2 = this.W;
        int i9 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        ArrayList arrayList6 = this.N;
        int i10 = this.G;
        if (i9 != 0) {
            arrayList6.clear();
            Q();
            cia v = oj7.s1(i10).v(j2);
            ArrayList arrayList7 = (ArrayList) v.b;
            int size = arrayList7.size();
            ArrayList arrayList8 = (ArrayList) v.c;
            int size2 = arrayList8.size() + size;
            ArrayList arrayList9 = (ArrayList) v.d;
            int size3 = arrayList9.size() + size2;
            ArrayList arrayList10 = (ArrayList) v.e;
            this.f = arrayList10.size() + size3;
            this.V = false;
            int i11 = this.h == 3 ? 2 : 4;
            for (int i12 = 0; i12 < i11; i12++) {
                if (i12 == 0) {
                    M0 = ki6.M0(2131751837, null);
                    arrayList5 = arrayList7;
                } else if (i12 == 1) {
                    M0 = ki6.M0(2131751834, null);
                    arrayList5 = arrayList8;
                } else if (i12 == 2) {
                    M0 = ki6.M0(2131751835, null);
                    arrayList5 = arrayList9;
                } else {
                    M0 = ki6.M0(2131751832, null);
                    arrayList5 = arrayList10;
                }
                if (!arrayList5.isEmpty()) {
                    this.N.add(new wm3(this, M0));
                    for (int i13 = 0; i13 < arrayList5.size(); i13++) {
                        si7 si7Var = (si7) arrayList5.get(i13);
                        TLRPC.Dialog dialog4 = si7Var.d;
                        if (dialog4 != null) {
                            this.N.add(new wm3(this, 0, dialog4));
                        } else {
                            TLRPC.Chat chat = si7Var.b;
                            if (chat != null) {
                                this.N.add(new wm3(this, chat));
                            } else {
                                TLRPC.User user = si7Var.c;
                                if (user != null) {
                                    this.N.add(new wm3(this, user));
                                }
                            }
                        }
                    }
                }
            }
            return;
        }
        arrayList6.clear();
        Q();
        oj7 s1 = oj7.s1(i10);
        int i14 = this.r;
        om3 om3Var = this.S;
        if (i9 != 0) {
            o3 = (ArrayList) s1.x.f(j2);
            if (o3 == null) {
                o3 = new ArrayList();
            }
            j = 0;
        } else {
            j = 0;
            o3 = om3Var.o3(i10, this.h, i14, this.H);
            if (o3 == null) {
                o3 = new ArrayList();
            }
        }
        int size4 = o3.size();
        this.f = size4;
        this.V = false;
        if (size4 == 0 && om3Var.G3()) {
            zu2.q(this, 19, this.N);
            return;
        }
        if (this.E || this.h != 0 || i14 != 0 || !s1.W1.get(i14) || this.e) {
            i = i9;
            z = true;
            i2 = i14;
        } else if (s1.D0() > 10 || !by2.r(i10).n || by2.r(i10).f0.isEmpty()) {
            i = i9;
            z = true;
            i2 = i14;
            this.d = null;
        } else {
            this.d = new ArrayList(by2.r(i10).f0);
            i = i9;
            long j3 = ilc.h(i10).n;
            int size5 = this.d.size();
            z = true;
            int i15 = 0;
            while (true) {
                arrayList4 = this.d;
                if (i15 >= size5) {
                    break;
                }
                int i16 = i14;
                long j4 = ((TLRPC.TL_contact) arrayList4.get(i15)).user_id;
                if (j4 == j3 || s1.T.f(j4) != null) {
                    this.d.remove(i15);
                    i15--;
                    size5--;
                }
                i15++;
                i14 = i16;
            }
            i2 = i14;
            if (arrayList4.isEmpty()) {
                this.d = null;
            } else {
                P(false);
            }
        }
        ti7 I = I();
        if ((I == null || I.d()) && om3Var.O0) {
            long j5 = om3Var.R0;
            if (j5 == j) {
                j5 = om3Var.Q0;
            }
            zu2.q(this, 20, this.N);
            int i17 = 0;
            while (true) {
                if (i17 >= o3.size()) {
                    i3 = i10;
                    dialog = null;
                    break;
                }
                i3 = i10;
                if (((TLRPC.Dialog) o3.get(i17)).id == j5) {
                    dialog = (TLRPC.Dialog) o3.get(i17);
                    break;
                } else {
                    i17++;
                    i10 = i3;
                }
            }
            if (dialog == null) {
                dialog = new TLRPC.TL_dialog();
                dialog.id = j5;
            }
            this.N.add(new wm3(this, 0, dialog));
            zu2.q(this, 20, this.N);
            z2 = false;
            this.F = z2;
            i4 = this.h;
            if ((i4 != 7 || i4 == 8) && I != null && I.c()) {
                s1.F(I.a, false);
                pi7 pi7Var = (pi7) s1.f0.get(I.a);
                tL_chatlists_chatlistUpdates = pi7Var == null ? null : pi7Var.c;
                if (tL_chatlists_chatlistUpdates != null && tL_chatlists_chatlistUpdates.missing_peers.size() > 0) {
                    this.F = z;
                    this.N.add(new wm3(this, tL_chatlists_chatlistUpdates));
                }
            }
            requestPeerType = this.U;
            if (requestPeerType != null) {
                zu2.q(this, 15, this.N);
            }
            if (!this.K || this.T) {
                for (i5 = 0; i5 < o3.size(); i5++) {
                    if (this.h == 2 && (o3.get(i5) instanceof jm3)) {
                        this.N.add(new wm3(this, 14, (TLRPC.Dialog) o3.get(i5)));
                    } else {
                        this.N.add(new wm3(this, 0, (TLRPC.Dialog) o3.get(i5)));
                    }
                }
                zu2.q(this, 10, this.N);
            }
            boolean z5 = j2 == j && om3Var.J3(this.h);
            boolean z6 = z5 && this.f > 0;
            if (z6) {
                int i18 = 0;
                while (true) {
                    if (i18 >= o3.size()) {
                        break;
                    }
                    if (!(o3.get(i18) instanceof TLRPC.TL_dialogFolder)) {
                        z6 = false;
                        break;
                    }
                    i18++;
                }
            }
            if (this.f == 0 && this.e && !z5) {
                this.V = true;
                ArrayList arrayList11 = this.N;
                if (requestPeerType != null) {
                    zu2.q(this, 16, arrayList11);
                } else {
                    arrayList11.add(new wm3(this, F(), 0));
                }
                zu2.q(this, 8, this.N);
                zu2.q(this, 7, this.N);
                zu2.q(this, 13, this.N);
            } else {
                ArrayList arrayList12 = this.d;
                if (arrayList12 != null && !arrayList12.isEmpty() && (i6 = this.h) != 7 && i6 != 8 && !z5) {
                    if (this.f == 0) {
                        this.V = true;
                        ArrayList arrayList13 = this.N;
                        if (requestPeerType != null) {
                            zu2.q(this, 16, arrayList13);
                        } else {
                            arrayList13.add(new wm3(this, F(), 0));
                        }
                        zu2.q(this, 8, this.N);
                        zu2.q(this, 7, this.N);
                    } else {
                        int i19 = 0;
                        while (true) {
                            int size6 = o3.size();
                            arrayList2 = this.N;
                            if (i19 >= size6) {
                                break;
                            }
                            arrayList2.add(new wm3(this, 0, (TLRPC.Dialog) o3.get(i19)));
                            i19++;
                        }
                        zu2.q(this, 8, arrayList2);
                        zu2.q(this, 7, this.N);
                    }
                    int i20 = 0;
                    while (true) {
                        int size7 = this.d.size();
                        arrayList3 = this.N;
                        if (i20 >= size7) {
                            break;
                        }
                        arrayList3.add(new wm3(this, (TLRPC.TL_contact) this.d.get(i20)));
                        i20++;
                    }
                    zu2.q(this, 10, arrayList3);
                    z3 = true;
                    if ((!(requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) || (requestPeerType instanceof TLRPC.TL_requestPeerTypeChat)) && this.f > 0) {
                        zu2.q(this, 12, this.N);
                    }
                    if (this.n && this.h == 3) {
                        zu2.q(this, 21, this.N);
                    }
                    if (!z3) {
                        for (int i21 = 0; i21 < o3.size(); i21++) {
                            if (this.h == 2 && (o3.get(i21) instanceof jm3)) {
                                this.N.add(new wm3(this, 14, (TLRPC.Dialog) o3.get(i21)));
                            } else {
                                this.N.add(new wm3(this, 0, (TLRPC.Dialog) o3.get(i21)));
                            }
                        }
                        if (i != 0 || this.R || (i8 = this.h) == 7 || i8 == 8) {
                            i7 = i2;
                        } else {
                            i7 = i2;
                            if (!oj7.s1(i3).W1.get(i7)) {
                                if (this.f != 0) {
                                    zu2.q(this, 1, this.N);
                                }
                                zu2.q(this, 10, this.N);
                            }
                        }
                        int i22 = this.f;
                        if (i22 == 0) {
                            z4 = true;
                        } else if (z6) {
                            z4 = false;
                        } else {
                            if (i7 == 0 && i22 > 10 && this.h == 0) {
                                zu2.q(this, 11, this.N);
                            }
                            zu2.q(this, 10, this.N);
                        }
                        this.V = z4;
                        ArrayList arrayList14 = this.N;
                        if (requestPeerType != null) {
                            zu2.q(this, 16, arrayList14);
                        } else {
                            arrayList14.add(new wm3(this, F(), 0));
                        }
                    }
                    if (s1.K0.isEmpty()) {
                        int i23 = 0;
                        while (i23 < this.N.size()) {
                            wm3 wm3Var = (wm3) this.N.get(i23);
                            if (wm3Var.a == 0 && (dialog2 = wm3Var.c) != null && s1.y2(dialog2.id)) {
                                this.N.remove(i23);
                                i23--;
                            }
                            i23++;
                        }
                        return;
                    }
                    return;
                }
                if (this.E) {
                    int size8 = oj7.s1(i3).s.size();
                    zu2.q(this, 2, this.N);
                    int i24 = 0;
                    while (true) {
                        arrayList = this.N;
                        if (i24 >= size8) {
                            break;
                        }
                        arrayList.add(new wm3(this, (TLRPC.RecentMeUrl) oj7.s1(i3).s.get(i24)));
                        i24++;
                    }
                    zu2.q(this, 3, arrayList);
                } else {
                    int i25 = this.h;
                    if (i25 == 11 || i25 == 13) {
                        zu2.q(this, 7, this.N);
                        zu2.q(this, 12, this.N);
                    } else if (i25 == 12) {
                        zu2.q(this, 7, this.N);
                    }
                }
            }
            z3 = false;
            if (!(requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast)) {
            }
            zu2.q(this, 12, this.N);
            if (this.n) {
                zu2.q(this, 21, this.N);
            }
            if (!z3) {
            }
            if (s1.K0.isEmpty()) {
            }
        }
        i3 = i10;
        if ((I == null || I.d()) && this.h == 3 && om3Var.S0 != j) {
            zu2.q(this, 20, this.N);
            int i26 = 0;
            while (true) {
                if (i26 >= o3.size()) {
                    dialog3 = null;
                    break;
                } else {
                    if (((TLRPC.Dialog) o3.get(i26)).id == om3Var.S0) {
                        dialog3 = (TLRPC.Dialog) o3.get(i26);
                        break;
                    }
                    i26++;
                }
            }
            if (dialog3 == null) {
                dialog3 = new TLRPC.TL_dialog();
                dialog3.id = om3Var.S0;
            }
            z2 = false;
            this.N.add(new wm3(this, 0, dialog3));
            zu2.q(this, 20, this.N);
            this.F = z2;
            i4 = this.h;
            if (i4 != 7) {
            }
            s1.F(I.a, false);
            pi7 pi7Var2 = (pi7) s1.f0.get(I.a);
            if (pi7Var2 == null) {
            }
            if (tL_chatlists_chatlistUpdates != null) {
                this.F = z;
                this.N.add(new wm3(this, tL_chatlists_chatlistUpdates));
            }
            requestPeerType = this.U;
            if (requestPeerType != null) {
            }
            if (this.K) {
            }
            while (i5 < o3.size()) {
            }
            zu2.q(this, 10, this.N);
        }
        z2 = false;
        this.F = z2;
        i4 = this.h;
        if (i4 != 7) {
        }
        s1.F(I.a, false);
        pi7 pi7Var22 = (pi7) s1.f0.get(I.a);
        if (pi7Var22 == null) {
        }
        if (tL_chatlists_chatlistUpdates != null) {
        }
        requestPeerType = this.U;
        if (requestPeerType != null) {
        }
        if (this.K) {
        }
        while (i5 < o3.size()) {
        }
        zu2.q(this, 10, this.N);
    }

    public final void S(ok3 ok3Var) {
        if (this.a0) {
            return;
        }
        this.a0 = true;
        ArrayList arrayList = new ArrayList();
        this.O = arrayList;
        arrayList.addAll(this.N);
        R();
        ArrayList arrayList2 = new ArrayList(this.N);
        ArrayList arrayList3 = this.O;
        this.N = arrayList3;
        z62 z62Var = new z62(this, arrayList2, (byte) 1);
        arrayList3.size();
        mp2 a = t68.a(z62Var, true);
        this.a0 = false;
        if (ok3Var != null) {
            ok3Var.run();
        }
        this.N = arrayList2;
        a.c(this);
    }

    @Override // lg9
    public final int b() {
        int size = this.N.size();
        this.w = size;
        return size;
    }

    @Override // lg9
    public final long c(int i) {
        return ((wm3) this.N.get(i)).k;
    }

    @Override // lg9
    public final int d(int i) {
        return ((wm3) this.N.get(i)).a;
    }

    @Override // lg9
    public void f() {
        if (this.a0) {
            this.N = new ArrayList();
        }
        this.a0 = false;
        R();
        super.f();
    }

    @Override // gi3
    public final void k(ki3 ki3Var) {
        int i = this.G;
        oj7.s1(i);
        if (oj7.s1(i).O1().J(ki3Var.getDialogId())) {
            om3 om3Var = this.S;
            om3Var.getOrCreateStoryViewer().getClass();
            om3Var.getOrCreateStoryViewer().H(om3Var.getParentActivity(), ki3Var.getDialogId(), mgb.a((gg9) ki3Var.getParent()));
        }
    }

    @Override // gi3
    public final boolean l() {
        return this.y.isEmpty();
    }

    @Override // gi3
    public final void r() {
        egb O1 = oj7.s1(this.G).O1();
        ArrayList arrayList = O1.h;
        if (arrayList.isEmpty()) {
            return;
        }
        boolean z = O1.D(0, si3.n(((TL_stories.PeerStories) arrayList.get(0)).peer)) != 0;
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            long n = si3.n(((TL_stories.PeerStories) arrayList.get(i)).peer);
            if (!z || O1.D(0, n) != 0) {
                arrayList2.add(Long.valueOf(n));
            }
        }
        this.S.getOrCreateStoryViewer().K(this.c, null, arrayList2, 0, null, null, new mgb(this.L, true), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x06a0  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    @Override // lg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(hh9 hh9Var, int i) {
        TLRPC.Chat chat;
        String str;
        TLRPC.Chat chat2;
        String str2;
        String H;
        TLRPC.Chat M0;
        String M02;
        int i2;
        String str3;
        int i3;
        int i4 = hh9Var.f;
        View view = hh9Var.a;
        int i5 = this.G;
        om3 om3Var = this.S;
        Object[] objArr = 0;
        if (i4 == 0) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) J(i);
            Object J = J(i + 1);
            TLRPC.Dialog dialog2 = J instanceof TLRPC.Dialog ? (TLRPC.Dialog) J : null;
            int i6 = this.h;
            ArrayList arrayList = this.y;
            if (i6 == 2 || i6 == 15) {
                k49 k49Var = (k49) view;
                long dialogId = k49Var.getDialogId();
                if (dialog.id != 0) {
                    chat = oj7.s1(i5).M0(Long.valueOf(-dialog.id));
                    if (chat != null && chat.migrated_to != null && (M0 = oj7.s1(i5).M0(Long.valueOf(chat.migrated_to.channel_id))) != null) {
                        chat = M0;
                    }
                } else {
                    chat = null;
                }
                if (chat != null) {
                    String str4 = chat.title;
                    if (!bf2.T(chat) || chat.megagroup) {
                        int i7 = chat.participants_count;
                        H = i7 != 0 ? ki6.H(',', "Members", i7) : chat.has_geo ? ki6.M0(2131748360, null) : !bf2.t0(chat) ? ki6.M0(2131748359, null).toLowerCase() : ki6.M0(2131748356, null).toLowerCase();
                    } else {
                        int i8 = chat.participants_count;
                        H = i8 != 0 ? ki6.H(',', "Subscribers", i8) : !bf2.t0(chat) ? ki6.M0(2131752293, null).toLowerCase() : ki6.M0(2131752282, null).toLowerCase();
                    }
                    str2 = str4;
                    str = H;
                    chat2 = chat;
                } else {
                    TLRPC.User X1 = oj7.s1(i5).X1(Long.valueOf(dialog.id));
                    if (X1 != 0) {
                        String r = wlc.r(X1);
                        if (wlc.B(X1)) {
                            chat2 = X1;
                            str = "";
                        } else {
                            chat2 = X1;
                            str = X1.bot ? ki6.M0(2131753143, null) : ki6.d0(i5, X1, null, null);
                        }
                        str2 = r;
                    } else {
                        str = "";
                        chat2 = null;
                        str2 = null;
                    }
                }
                k49Var.M = dialog2 != null;
                k49Var.z(chat2, null, str2, str, false, false);
                k49Var.y(arrayList.contains(Long.valueOf(k49Var.getDialogId())), dialogId == k49Var.getDialogId());
                if (i < this.f + 1) {
                    view.setAlpha(1.0f);
                    return;
                }
                return;
            }
            ki3 ki3Var = (ki3) view;
            ki3Var.Q0 = this.W != 0 && bf2.d0(i5, dialog.id);
            ki3Var.s2 = false;
            ki3Var.t2 = false;
            if (this.h == 0 && bm.R1()) {
                ki3Var.setDialogSelected(dialog.id == this.s);
            }
            ki3Var.c0(arrayList.contains(Long.valueOf(dialog.id)), false);
            if (i == 1 && om3Var.O0 && om3Var.R0 != 0 && dialog.top_message == 0) {
                ti7 I = I();
                ki3Var.setCustomMessage((I == null || I.d()) ? ki6.M0(2131745901, null) : null);
            } else if (i == 1 && om3Var.O0 && om3Var.Q0 != 0 && dialog.top_message == 0) {
                ti7 I2 = I();
                if (I2 == null || I2.d()) {
                    ki3Var.setCustomMessage(si3.v(om3Var.Q0));
                } else {
                    ki3Var.setCustomMessage(null);
                }
            } else if (i == 1 && this.h == 3 && om3Var.S0 != 0 && dialog.top_message == 0) {
                ti7 I3 = I();
                if (I3 == null || I3.d()) {
                    ki3Var.setCustomMessage(si3.v(om3Var.S0));
                } else {
                    ki3Var.setCustomMessage(null);
                }
            } else {
                ki3Var.setCustomMessage(null);
            }
            ki3Var.e0(dialog, this.h, this.r);
            if (ki3Var.getMeasuredHeight() > 0 && ki3Var.getMeasuredHeight() != ki3Var.G()) {
                ki3Var.requestLayout();
            }
            boolean z = ki3Var.e;
            boolean z2 = this.K;
            if (z != z2) {
                ki3Var.e = z2;
                ki3Var.requestLayout();
            }
            vm3 vm3Var = this.Q;
            if (vm3Var != null && i < 10) {
                long j = dialog.id;
                ArrayList arrayList2 = vm3Var.d;
                if (!vm3Var.a.contains(Long.valueOf(j)) && !vm3Var.b.contains(Long.valueOf(j)) && !vm3Var.c.contains(Long.valueOf(j)) && !arrayList2.contains(Long.valueOf(j))) {
                    arrayList2.add(Long.valueOf(j));
                }
            }
        } else if (i4 == 4) {
            ((qi3) view).setRecentMeUrl((TLRPC.RecentMeUrl) J(i));
        } else if (i4 == 5) {
            ln3 ln3Var = (ln3) view;
            int i9 = this.b0;
            int F = F();
            this.b0 = F;
            exb exbVar = ln3Var.n;
            TextView textView = ln3Var.h;
            jb9 jb9Var = ln3Var.f;
            if (ln3Var.r != F) {
                ln3Var.r = F;
                if (F == 0 || F == 1) {
                    M02 = ki6.M0(2131747874, null);
                    textView.setText(ki6.M0(2131747876, null));
                    i2 = R.raw.utyan_newborn;
                } else {
                    i3 = R.raw.filter_no_chats;
                    if (F == 2) {
                        jb9Var.setAutoRepeat(false);
                        if (this.x) {
                            textView.setText(ki6.M0(2131750682, null));
                            str3 = ki6.M0(2131750681, null);
                        } else {
                            textView.setText(ki6.M0(2131750684, null));
                            str3 = ki6.M0(2131750683, null);
                        }
                    } else if (F != 4) {
                        jb9Var.setAutoRepeat(true);
                        M02 = ki6.M0(2131750767, null);
                        textView.setText(ki6.M0(2131750768, null));
                        i2 = R.raw.filter_new;
                    } else {
                        jb9Var.setAutoRepeat(false);
                        textView.setText(ki6.M0(2131750680, null));
                        str3 = ki6.M0(2131750679, null);
                    }
                    jb9Var.setVisibility(0);
                    if (ln3Var.r == 1) {
                        if (ln3Var.d) {
                            ln3Var.a = 1.0f;
                            String M03 = ki6.M0(2131747875, null);
                            if (bm.R1() && !bm.Q1()) {
                                M03 = M03.replace('\n', ' ');
                            }
                            exbVar.a(M03, true, false);
                            ln3Var.requestLayout();
                        } else {
                            ln3Var.a(true);
                        }
                    }
                    if (ln3Var.s != i3) {
                        jb9Var.f(i3, 100, 100, null);
                        jb9Var.d();
                        ln3Var.s = i3;
                    }
                    if (bm.R1() && !bm.Q1()) {
                        str3 = str3.replace('\n', ' ');
                    }
                    exbVar.a(str3, false, false);
                }
                int i10 = i2;
                str3 = M02;
                i3 = i10;
                jb9Var.setVisibility(0);
                if (ln3Var.r == 1) {
                }
                if (ln3Var.s != i3) {
                }
                if (bm.R1()) {
                    str3 = str3.replace('\n', ' ');
                }
                exbVar.a(str3, false, false);
            }
            int i11 = this.h;
            if (i11 != 7) {
                byte b = 8;
                if (i11 != 8 && this.b0 != 4) {
                    ln3Var.setOnUtyanAnimationEndListener(new sm3(this, objArr == true ? 1 : 0));
                    ln3Var.setOnUtyanAnimationUpdateListener(new dx(this, b));
                    if (!ln3Var.d && this.f == 0) {
                        om3Var.U4(0.0f);
                        for (nm3 nm3Var : om3Var.f0) {
                            ((qb6) nm3Var.a.getLayoutManager()).u = true;
                        }
                    }
                    if (this.d == null || i9 != 0) {
                        if (this.e) {
                            if (this.f == 0) {
                                ln3Var.a(false);
                            }
                        } else if (ln3Var.d && this.b0 == 0) {
                            ValueAnimator valueAnimator = ln3Var.e;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            ln3Var.d = false;
                            ValueAnimator duration = ValueAnimator.ofFloat(ln3Var.a, 0.0f).setDuration(250L);
                            ln3Var.e = duration;
                            duration.setInterpolator(ew3.d);
                            ln3Var.e.addUpdateListener(new jn3(ln3Var, (byte) 1));
                            ln3Var.e.addListener(new kn3(ln3Var, (byte) 0));
                            ln3Var.e.start();
                        }
                    } else if (!ln3Var.d) {
                        ln3Var.a(true);
                    }
                }
            }
        } else if (i4 == 6) {
            ((elc) view).d((TLRPC.User) J(i), null, null, false);
        } else if (i4 == 7) {
            yl5 yl5Var = (yl5) view;
            int i12 = this.h;
            if (i12 != 11 && i12 != 12 && i12 != 13) {
                yl5Var.setText(ki6.M0((this.f == 0 && this.e) ? 2131751763 : 2131742283, null));
            } else if (i == 0) {
                yl5Var.setText(ki6.M0(2131748970, null));
            } else {
                yl5Var.setText(ki6.M0(2131748969, null));
            }
        } else if (i4 != 11) {
            TLRPC.RequestPeerType requestPeerType = this.U;
            if (i4 != 12) {
                switch (i4) {
                    case 14:
                        yl5 yl5Var2 = (yl5) view;
                        yl5Var2.setTextSize(14.0f);
                        if (yl5Var2.getTextView() != null) {
                            izb.X(yl5Var2.getTextView(), gyb.s6, null);
                        } else {
                            yl5Var2.setTextColor(gyb.v0(null, gyb.s6, false));
                        }
                        izb.h(gyb.Y6, null, yl5Var2);
                        byte b2 = ((jm3) J(i)).a;
                        if (b2 != 0) {
                            if (b2 != 1) {
                                if (b2 == 2) {
                                    yl5Var2.setText(ki6.M0(2131750733, null));
                                    break;
                                }
                            } else {
                                yl5Var2.setText(ki6.M0(2131748015, null));
                                break;
                            }
                        } else {
                            yl5Var2.setText(ki6.M0(2131748016, null));
                            break;
                        }
                        break;
                    case 15:
                        ((cl9) view).set(requestPeerType);
                        break;
                    case 16:
                        ((vn3) view).set(requestPeerType);
                        break;
                    case 17:
                        mn3 mn3Var = (mn3) view;
                        TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates = ((wm3) this.N.get(i)).i;
                        if (tL_chatlists_chatlistUpdates != null) {
                            int size = tL_chatlists_chatlistUpdates.missing_peers.size();
                            mn3Var.b(bm.Q2(ki6.G(size, "FolderUpdatesTitle", new Object[0]), gyb.C6, 0, null, null), ki6.G(size, "FolderUpdatesSubtitle", new Object[0]));
                            break;
                        }
                        break;
                    default:
                        switch (i4) {
                            case 20:
                                yb5 yb5Var = (yb5) view;
                                if (om3Var.O0) {
                                    if (i == 0) {
                                        yb5Var.setText(ki6.M0(om3Var.R0 != 0 ? 2131745902 : 2131745900, null));
                                        break;
                                    } else {
                                        yb5Var.setText(ki6.M0(2131745899, null));
                                        break;
                                    }
                                } else if (this.h == 3) {
                                    if (i == 0) {
                                        yb5Var.setText(ki6.M0(2131750540, null));
                                        break;
                                    } else {
                                        yb5Var.setText(ki6.M0(2131745899, null));
                                        break;
                                    }
                                }
                                break;
                            case 21:
                                ki3 ki3Var2 = (ki3) view;
                                fi3 fi3Var = new fi3();
                                fi3Var.a = ki6.M0(2131744331, null);
                                fi3Var.b = ki6.M0(2131744332, null);
                                ki3Var2.s2 = false;
                                ki3Var2.t2 = false;
                                ki3Var2.setDialog(fi3Var);
                                if (ki3Var2.getMeasuredHeight() > 0 && ki3Var2.getMeasuredHeight() != ki3Var2.G()) {
                                    ki3Var2.requestLayout();
                                    break;
                                }
                                break;
                            case 22:
                                ((yl5) view).setText((String) J(i));
                                break;
                            case 23:
                                Object J2 = J(i);
                                ki3 ki3Var3 = (ki3) view;
                                if (J2 instanceof TLRPC.Chat) {
                                    TLRPC.Chat chat3 = (TLRPC.Chat) J2;
                                    ki3Var3.Q0 = bf2.e0(i5, chat3);
                                    ki3Var3.setCustomMessageWithoutRebuild(ki6.G(chat3.participants_count, "Members", new Object[0]));
                                    ki3Var3.d0(-chat3.id, null, 0, false, false);
                                    break;
                                } else {
                                    TLRPC.User user = (TLRPC.User) J2;
                                    ki3Var3.Q0 = bf2.f0(i5, user);
                                    ki3Var3.setCustomMessageWithoutRebuild(ki6.M0(2131753143, null));
                                    ki3Var3.d0(user.id, null, 0, false, false);
                                    break;
                                }
                        }
                }
            } else {
                if (!(view instanceof avb)) {
                    return;
                }
                avb avbVar = (avb) view;
                int i13 = gyb.k6;
                avbVar.g(i13, i13);
                if (requestPeerType == null) {
                    avbVar.o(R.drawable.msg_groups_create, ki6.M0(2131751706, null), this.f != 0);
                } else if (requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) {
                    avbVar.o(R.drawable.msg_channel_create, ki6.M0(2131751711, null), true);
                } else {
                    avbVar.o(R.drawable.msg_groups_create, ki6.M0(2131751705, null), true);
                }
                avbVar.E = true;
                avbVar.setOffsetFromImage(75);
            }
        } else {
            qvb qvbVar = (qvb) view;
            qvbVar.setText(ki6.M0(2131743823, null));
            if (this.P == null) {
                Drawable drawable = this.c.getResources().getDrawable(R.drawable.arrow_newchat);
                this.P = drawable;
                drawable.setColorFilter(new PorterDuffColorFilter(gyb.v0(null, gyb.v6, false), PorterDuff.Mode.MULTIPLY));
            }
            id6 textView2 = qvbVar.getTextView();
            if (textView2 != null) {
                izb.x(textView2, this.P, gyb.v6, null, PorterDuff.Mode.MULTIPLY);
            }
            textView2.setCompoundDrawablePadding(bm.M(4.0f));
            textView2.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, om3Var.R3 ? null : this.P, (Drawable) null);
            textView2.getLayoutParams().width = -2;
        }
        if (i < this.f + 1) {
        }
    }

    @Override // gi3
    public final void v(ki3 ki3Var) {
        this.S.d5(ki3Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10, types: [elc] */
    /* JADX WARN: Type inference failed for: r2v11, types: [android.view.View, yl5] */
    /* JADX WARN: Type inference failed for: r2v12, types: [android.view.View, cma] */
    /* JADX WARN: Type inference failed for: r2v13, types: [xm3] */
    /* JADX WARN: Type inference failed for: r2v14, types: [android.view.View, um3] */
    /* JADX WARN: Type inference failed for: r2v15, types: [android.view.View, yl5] */
    /* JADX WARN: Type inference failed for: r2v16, types: [android.view.View, android.widget.LinearLayout, cl9] */
    /* JADX WARN: Type inference failed for: r2v17, types: [tm3] */
    /* JADX WARN: Type inference failed for: r2v18, types: [mn3] */
    /* JADX WARN: Type inference failed for: r2v19, types: [n82] */
    /* JADX WARN: Type inference failed for: r2v2, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v20, types: [android.view.ViewGroup, xm3] */
    /* JADX WARN: Type inference failed for: r2v21, types: [yb5] */
    /* JADX WARN: Type inference failed for: r2v22, types: [yl5] */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v25, types: [android.view.View, avb] */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [ro4] */
    /* JADX WARN: Type inference failed for: r2v7, types: [android.view.View, android.view.ViewGroup, b6] */
    /* JADX WARN: Type inference failed for: r2v8, types: [android.view.View, qi3, rg0] */
    /* JADX WARN: Type inference failed for: r2v9, types: [ln3] */
    /* JADX WARN: Type inference failed for: r4v4, types: [android.view.ViewGroup, yl5] */
    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        int i2;
        cyb cybVar;
        ?? r2;
        ki3 ki3Var;
        byte b = 2;
        om3 om3Var = this.S;
        long j = this.W;
        Context context = this.c;
        switch (i) {
            case 0:
            case 21:
                byte b2 = 1;
                int i3 = this.h;
                if (i3 == 2 || i3 == 15) {
                    i2 = 15;
                    cybVar = null;
                    r2 = new k49(context, null);
                } else {
                    i2 = 15;
                    cybVar = null;
                    ki3 ki3Var2 = new ki3(om3Var, this.c, false, this.G, null);
                    if (O()) {
                        bi3 bi3Var = new bi3(this, b2);
                        ki3Var2.J1 = true;
                        ki3Var2.K1 = bi3Var;
                    }
                    ki3Var2.setArchivedPullAnimation(this.M);
                    ki3Var2.setPreloader(this.Q);
                    ki3Var2.setDialogCellDelegate(this);
                    ki3Var2.setIsTransitionSupport(this.T);
                    if (i == 21) {
                        ki3Var2.G = new yna(ki3Var2.getContext(), ki3Var2, false, R.drawable.forward_to_stories, ki3Var2.J4);
                        ki3Var2.F = true;
                    }
                    if (j != 0) {
                        ki3Var2.O0 = true;
                    }
                    r2 = ki3Var2;
                }
                if (this.h == i2) {
                    izb.h(gyb.X5, cybVar, r2);
                    break;
                }
                break;
            case 1:
            case 13:
                r2 = new ro4(context, null);
                r2.setIsSingleCell(true);
                r3 = i == 13 ? (byte) 18 : (byte) 7;
                r2.setViewType(r3);
                if (r3 == 18) {
                    r2.setIgnoreHeightCheck(true);
                }
                if (i == 13) {
                    r2.setItemsCount((int) ((bm.q.y * 0.5f) / bm.M(64.0f)));
                    break;
                }
                break;
            case 2:
                ?? yl5Var = new yl5(context);
                yl5Var.setText(ki6.M0(2131746002, null));
                TextView textView = new TextView(context);
                zu2.r(textView, 1, 15.0f);
                ft8.y(textView, gyb.F6, null, null, 2131746001);
                textView.setGravity((ki6.a0 ? 3 : 5) | 16);
                yl5Var.addView(textView, l3f.d(-1, -1.0f, (ki6.a0 ? 3 : 5) | 48, 17.0f, 15.0f, 17.0f, 0.0f));
                textView.setOnClickListener(new vh3(this, b));
                ki3Var = yl5Var;
                r2 = ki3Var;
                break;
            case 3:
                r2 = new b6(context, (byte) 11);
                izb.h(gyb.U6, null, r2);
                View view = new View(context);
                izb.Z(view, context, R.drawable.greydivider, gyb.V6);
                r2.addView(view, l3f.c(-1.0f, -1));
                break;
            case 4:
                r2 = new qi3(context);
                ImageReceiver imageReceiver = new ImageReceiver(r2);
                r2.f = imageReceiver;
                r2.h = new ad0((cyb) null);
                r2.w = bm.M(40.0f);
                r2.F = bm.M(10.0f);
                r2.H = ilc.t0;
                gyb.P(context);
                imageReceiver.q0(bm.M(26.0f));
                break;
            case 5:
                r2 = new ln3(context);
                break;
            case 6:
                r2 = new elc(context, 8, 0, false);
                break;
            case 7:
                r2 = new yl5(context);
                if (!om3Var.O0) {
                    r2.setPadding(0, 0, 0, bm.M(12.0f));
                    break;
                }
                break;
            case 8:
                r2 = new cma(context, (ss9) null);
                Drawable W0 = gyb.W0(context, R.drawable.greydivider, gyb.V6);
                lp2 lp2Var = new lp2(new ColorDrawable(gyb.v0(null, gyb.U6, false)), W0);
                lp2Var.x = true;
                r2.setBackgroundDrawable(lp2Var);
                E(r2, W0);
                break;
            case 9:
            case 12:
            default:
                r2 = new avb(context);
                if (this.h == 15) {
                    izb.h(gyb.X5, null, r2);
                    break;
                }
                break;
            case 10:
                r2 = new xm3(this, context);
                break;
            case 11:
                r2 = new um3(this, context);
                Drawable W02 = gyb.W0(context, R.drawable.greydivider, gyb.V6);
                lp2 lp2Var2 = new lp2(new ColorDrawable(gyb.v0(null, gyb.U6, false)), W02);
                lp2Var2.x = true;
                r2.setBackgroundDrawable(lp2Var2);
                E(r2, W02);
                break;
            case 14:
                r2 = new yl5(this.c, gyb.Z6, 16, 0, false, null);
                r2.setHeight(32);
                r2.setClickable(false);
                break;
            case 15:
                r2 = new cl9(context);
                r2.b = new ArrayList();
                r2.setOrientation(1);
                izb.h(gyb.U6, null, r2);
                break;
            case 16:
                r2 = new tm3(this, context);
                break;
            case 17:
                r2 = new mn3(context);
                break;
            case 18:
                r2 = new n82(context, r3);
                break;
            case 19:
                r2 = new xm3(this, context);
                r2.addView(new xs(this.c, this.G, null, new sm3(this, (byte) 1), null), l3f.d(-1, -1.0f, 17, 0.0f, -40.0f, 0.0f, 0.0f));
                break;
            case 20:
                r2 = new yb5(context, null);
                break;
            case 22:
                r2 = new yl5(context);
                break;
            case 23:
                ki3 ki3Var3 = new ki3(om3Var, this.c, false, this.G, null);
                ki3Var = ki3Var3;
                if (j != 0) {
                    ki3Var3.O0 = true;
                    ki3Var3.P0 = true;
                    ki3Var = ki3Var3;
                }
                r2 = ki3Var;
                break;
        }
        r2.setLayoutParams(new tg9(-1, (i == 5 || i == 19) ? -1 : -2));
        return new qf9(r2);
    }

    @Override // lg9
    public final void y(hh9 hh9Var) {
        View view = hh9Var.a;
        if (view instanceof ki3) {
            ki3 ki3Var = (ki3) view;
            ki3Var.a0(this.I, false);
            ki3Var.c0(this.y.contains(Long.valueOf(ki3Var.getDialogId())), false);
        }
    }

    public void K() {
    }

    public void L() {
    }

    public void M(TLRPC.User user) {
    }

    public void o(ki3 ki3Var) {
    }

    public void w(ki3 ki3Var) {
    }
}
