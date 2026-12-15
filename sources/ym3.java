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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public class ym3 extends zf9 implements fi3 {
    public boolean E;
    public boolean F;
    public final int G;
    public boolean H;
    public boolean I;
    public long J;
    public boolean K;
    public jm3 L;
    public rk3 M;
    public Drawable P;
    public final vm3 Q;
    public boolean R;
    public final nm3 S;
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

    public ym3(nm3 nm3Var, Context context, int i, int i2, boolean z, ArrayList arrayList, int i3, TLRPC.RequestPeerType requestPeerType) {
        this.c = context;
        this.S = nm3Var;
        this.h = i;
        this.r = i2;
        this.x = z;
        this.E = i2 == 0 && i == 0 && !z;
        this.y = arrayList;
        this.G = i3;
        this.W = nm3Var.a3;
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
                xyb.x(view, drawable, vxb.V6, null, PorterDuff.Mode.MULTIPLY);
            } catch (Exception e) {
                zf4.g(e, true);
                return;
            }
        }
        int i = vxb.U6;
        yc3 yc3Var = new yc3((byte) 19);
        yc3 yc3Var2 = new yc3((byte) 20);
        int P = xyb.P(i, -1, 0, 0.0f, null);
        yc3Var2.e(P, view);
        ryb w = xyb.w(101, view);
        w.c(i, -1, 0, 0.0f, null);
        w.n = yc3Var;
        w.o = yc3Var2;
        w.m = false;
        w.g = P;
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        int i = bh9Var.f;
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
                    return (i == 0 || ij7.s1(i2).W1.get(i3)) ? 4 : 3;
                }
                if (i == 7 || i == 8) {
                    return ij7.s1(i2).W1.get(i3) ? 2 : 3;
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
            i = zu2.i(2, i, ij7.s1(this.G).s);
        }
        if (this.n && this.h == 3) {
            i--;
        }
        int i2 = this.h;
        return (i2 == 11 || i2 == 13) ? i - 2 : i2 == 12 ? i - 1 : i;
    }

    public final ni7 I() {
        int i = this.h;
        if (i == 7 || i == 8) {
            return ij7.s1(this.G).N[this.h - 7];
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
            return ij7.s1(this.G).X1(Long.valueOf(tL_contact.user_id));
        }
        TLRPC.RecentMeUrl recentMeUrl = wm3Var.d;
        if (recentMeUrl != null) {
            return recentMeUrl;
        }
        return null;
    }

    public final void N(ag9 ag9Var, boolean z) {
        this.K = z;
        for (int i = 0; i < ag9Var.getChildCount(); i++) {
            if (ag9Var.getChildAt(i) instanceof ji3) {
                ((ji3) ag9Var.getChildAt(i)).e = z;
            }
        }
        for (int i2 = 0; i2 < ag9Var.getCachedChildCount(); i2++) {
            if (ag9Var.R(i2) instanceof ji3) {
                ((ji3) ag9Var.R(i2)).e = z;
            }
        }
        for (int i3 = 0; i3 < ag9Var.getHiddenChildCount(); i3++) {
            if (ag9Var.Y(i3) instanceof ji3) {
                ((ji3) ag9Var.Y(i3)).e = z;
            }
        }
        for (int i4 = 0; i4 < ag9Var.getAttachedScrapChildCount(); i4++) {
            if (ag9Var.Q(i4) instanceof ji3) {
                ((ji3) ag9Var.Q(i4)).e = z;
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
                    Collections.sort(this.d, new ex2(ij7.s1(i), currentTime, b));
                    if (z) {
                        f();
                    }
                } catch (Exception e) {
                    zf4.g(e, true);
                }
            }
        }
    }

    public final void Q() {
        this.E = this.r == 0 && this.h == 0 && !this.x && !ij7.s1(this.G).s.isEmpty();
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
            wha v = ij7.s1(i10).v(j2);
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
                    M0 = fi6.M0(2131751837, null);
                    arrayList5 = arrayList7;
                } else if (i12 == 1) {
                    M0 = fi6.M0(2131751834, null);
                    arrayList5 = arrayList8;
                } else if (i12 == 2) {
                    M0 = fi6.M0(2131751835, null);
                    arrayList5 = arrayList9;
                } else {
                    M0 = fi6.M0(2131751832, null);
                    arrayList5 = arrayList10;
                }
                if (!arrayList5.isEmpty()) {
                    this.N.add(new wm3(this, M0));
                    for (int i13 = 0; i13 < arrayList5.size(); i13++) {
                        mi7 mi7Var = (mi7) arrayList5.get(i13);
                        TLRPC.Dialog dialog4 = mi7Var.d;
                        if (dialog4 != null) {
                            this.N.add(new wm3(this, 0, dialog4));
                        } else {
                            TLRPC.Chat chat = mi7Var.b;
                            if (chat != null) {
                                this.N.add(new wm3(this, chat));
                            } else {
                                TLRPC.User user = mi7Var.c;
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
        ij7 s1 = ij7.s1(i10);
        int i14 = this.r;
        nm3 nm3Var = this.S;
        if (i9 != 0) {
            o3 = (ArrayList) s1.x.f(j2);
            if (o3 == null) {
                o3 = new ArrayList();
            }
            j = 0;
        } else {
            j = 0;
            o3 = nm3Var.o3(i10, this.h, i14, this.H);
            if (o3 == null) {
                o3 = new ArrayList();
            }
        }
        int size4 = o3.size();
        this.f = size4;
        this.V = false;
        if (size4 == 0 && nm3Var.G3()) {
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
            long j3 = wkc.h(i10).n;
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
        ni7 I = I();
        if ((I == null || I.d()) && nm3Var.O0) {
            long j5 = nm3Var.R0;
            if (j5 == j) {
                j5 = nm3Var.Q0;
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
                ji7 ji7Var = (ji7) s1.f0.get(I.a);
                tL_chatlists_chatlistUpdates = ji7Var == null ? null : ji7Var.c;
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
                    if (this.h == 2 && (o3.get(i5) instanceof im3)) {
                        this.N.add(new wm3(this, 14, (TLRPC.Dialog) o3.get(i5)));
                    } else {
                        this.N.add(new wm3(this, 0, (TLRPC.Dialog) o3.get(i5)));
                    }
                }
                zu2.q(this, 10, this.N);
            }
            boolean z5 = j2 == j && nm3Var.J3(this.h);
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
                            if (this.h == 2 && (o3.get(i21) instanceof im3)) {
                                this.N.add(new wm3(this, 14, (TLRPC.Dialog) o3.get(i21)));
                            } else {
                                this.N.add(new wm3(this, 0, (TLRPC.Dialog) o3.get(i21)));
                            }
                        }
                        if (i != 0 || this.R || (i8 = this.h) == 7 || i8 == 8) {
                            i7 = i2;
                        } else {
                            i7 = i2;
                            if (!ij7.s1(i3).W1.get(i7)) {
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
                    int size8 = ij7.s1(i3).s.size();
                    zu2.q(this, 2, this.N);
                    int i24 = 0;
                    while (true) {
                        arrayList = this.N;
                        if (i24 >= size8) {
                            break;
                        }
                        arrayList.add(new wm3(this, (TLRPC.RecentMeUrl) ij7.s1(i3).s.get(i24)));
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
        if ((I == null || I.d()) && this.h == 3 && nm3Var.S0 != j) {
            zu2.q(this, 20, this.N);
            int i26 = 0;
            while (true) {
                if (i26 >= o3.size()) {
                    dialog3 = null;
                    break;
                } else {
                    if (((TLRPC.Dialog) o3.get(i26)).id == nm3Var.S0) {
                        dialog3 = (TLRPC.Dialog) o3.get(i26);
                        break;
                    }
                    i26++;
                }
            }
            if (dialog3 == null) {
                dialog3 = new TLRPC.TL_dialog();
                dialog3.id = nm3Var.S0;
            }
            z2 = false;
            this.N.add(new wm3(this, 0, dialog3));
            zu2.q(this, 20, this.N);
            this.F = z2;
            i4 = this.h;
            if (i4 != 7) {
            }
            s1.F(I.a, false);
            ji7 ji7Var2 = (ji7) s1.f0.get(I.a);
            if (ji7Var2 == null) {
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
        ji7 ji7Var22 = (ji7) s1.f0.get(I.a);
        if (ji7Var22 == null) {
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

    public final void S(nk3 nk3Var) {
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
        mp2 a = n68.a(z62Var, true);
        this.a0 = false;
        if (nk3Var != null) {
            nk3Var.run();
        }
        this.N = arrayList2;
        a.c(this);
    }

    @Override // fg9
    public final int b() {
        int size = this.N.size();
        this.w = size;
        return size;
    }

    @Override // fg9
    public final long c(int i) {
        return ((wm3) this.N.get(i)).k;
    }

    @Override // fg9
    public final int d(int i) {
        return ((wm3) this.N.get(i)).a;
    }

    @Override // fg9
    public void f() {
        if (this.a0) {
            this.N = new ArrayList();
        }
        this.a0 = false;
        R();
        super.f();
    }

    @Override // fi3
    public final void k(ji3 ji3Var) {
        int i = this.G;
        ij7.s1(i);
        if (ij7.s1(i).O1().J(ji3Var.getDialogId())) {
            nm3 nm3Var = this.S;
            nm3Var.getOrCreateStoryViewer().getClass();
            nm3Var.getOrCreateStoryViewer().H(nm3Var.getParentActivity(), ji3Var.getDialogId(), ggb.a((ag9) ji3Var.getParent()));
        }
    }

    @Override // fi3
    public final boolean l() {
        return this.y.isEmpty();
    }

    @Override // fi3
    public final void r() {
        yfb O1 = ij7.s1(this.G).O1();
        ArrayList arrayList = O1.h;
        if (arrayList.isEmpty()) {
            return;
        }
        boolean z = O1.D(0, ri3.n(((TL_stories.PeerStories) arrayList.get(0)).peer)) != 0;
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            long n = ri3.n(((TL_stories.PeerStories) arrayList.get(i)).peer);
            if (!z || O1.D(0, n) != 0) {
                arrayList2.add(Long.valueOf(n));
            }
        }
        this.S.getOrCreateStoryViewer().K(this.c, null, arrayList2, 0, null, null, new ggb(this.L, true), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x06a0  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    @Override // fg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(bh9 bh9Var, int i) {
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
        int i4 = bh9Var.f;
        View view = bh9Var.a;
        int i5 = this.G;
        nm3 nm3Var = this.S;
        Object[] objArr = 0;
        if (i4 == 0) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) J(i);
            Object J = J(i + 1);
            TLRPC.Dialog dialog2 = J instanceof TLRPC.Dialog ? (TLRPC.Dialog) J : null;
            int i6 = this.h;
            ArrayList arrayList = this.y;
            if (i6 == 2 || i6 == 15) {
                d49 d49Var = (d49) view;
                long dialogId = d49Var.getDialogId();
                if (dialog.id != 0) {
                    chat = ij7.s1(i5).M0(Long.valueOf(-dialog.id));
                    if (chat != null && chat.migrated_to != null && (M0 = ij7.s1(i5).M0(Long.valueOf(chat.migrated_to.channel_id))) != null) {
                        chat = M0;
                    }
                } else {
                    chat = null;
                }
                if (chat != null) {
                    String str4 = chat.title;
                    if (!bf2.T(chat) || chat.megagroup) {
                        int i7 = chat.participants_count;
                        H = i7 != 0 ? fi6.H(',', "Members", i7) : chat.has_geo ? fi6.M0(2131748360, null) : !bf2.t0(chat) ? fi6.M0(2131748359, null).toLowerCase() : fi6.M0(2131748356, null).toLowerCase();
                    } else {
                        int i8 = chat.participants_count;
                        H = i8 != 0 ? fi6.H(',', "Subscribers", i8) : !bf2.t0(chat) ? fi6.M0(2131752293, null).toLowerCase() : fi6.M0(2131752282, null).toLowerCase();
                    }
                    str2 = str4;
                    str = H;
                    chat2 = chat;
                } else {
                    TLRPC.User X1 = ij7.s1(i5).X1(Long.valueOf(dialog.id));
                    if (X1 != 0) {
                        String r = klc.r(X1);
                        if (klc.B(X1)) {
                            chat2 = X1;
                            str = "";
                        } else {
                            chat2 = X1;
                            str = X1.bot ? fi6.M0(2131753143, null) : fi6.d0(i5, X1, null, null);
                        }
                        str2 = r;
                    } else {
                        str = "";
                        chat2 = null;
                        str2 = null;
                    }
                }
                d49Var.M = dialog2 != null;
                d49Var.z(chat2, null, str2, str, false, false);
                d49Var.y(arrayList.contains(Long.valueOf(d49Var.getDialogId())), dialogId == d49Var.getDialogId());
                if (i < this.f + 1) {
                    view.setAlpha(1.0f);
                    return;
                }
                return;
            }
            ji3 ji3Var = (ji3) view;
            ji3Var.Q0 = this.W != 0 && bf2.d0(i5, dialog.id);
            ji3Var.s2 = false;
            ji3Var.t2 = false;
            if (this.h == 0 && bm.R1()) {
                ji3Var.setDialogSelected(dialog.id == this.s);
            }
            ji3Var.c0(arrayList.contains(Long.valueOf(dialog.id)), false);
            if (i == 1 && nm3Var.O0 && nm3Var.R0 != 0 && dialog.top_message == 0) {
                ni7 I = I();
                ji3Var.setCustomMessage((I == null || I.d()) ? fi6.M0(2131745901, null) : null);
            } else if (i == 1 && nm3Var.O0 && nm3Var.Q0 != 0 && dialog.top_message == 0) {
                ni7 I2 = I();
                if (I2 == null || I2.d()) {
                    ji3Var.setCustomMessage(ri3.v(nm3Var.Q0));
                } else {
                    ji3Var.setCustomMessage(null);
                }
            } else if (i == 1 && this.h == 3 && nm3Var.S0 != 0 && dialog.top_message == 0) {
                ni7 I3 = I();
                if (I3 == null || I3.d()) {
                    ji3Var.setCustomMessage(ri3.v(nm3Var.S0));
                } else {
                    ji3Var.setCustomMessage(null);
                }
            } else {
                ji3Var.setCustomMessage(null);
            }
            ji3Var.e0(dialog, this.h, this.r);
            if (ji3Var.getMeasuredHeight() > 0 && ji3Var.getMeasuredHeight() != ji3Var.G()) {
                ji3Var.requestLayout();
            }
            boolean z = ji3Var.e;
            boolean z2 = this.K;
            if (z != z2) {
                ji3Var.e = z2;
                ji3Var.requestLayout();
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
            ((pi3) view).setRecentMeUrl((TLRPC.RecentMeUrl) J(i));
        } else if (i4 == 5) {
            ln3 ln3Var = (ln3) view;
            int i9 = this.b0;
            int F = F();
            this.b0 = F;
            twb twbVar = ln3Var.n;
            TextView textView = ln3Var.h;
            db9 db9Var = ln3Var.f;
            if (ln3Var.r != F) {
                ln3Var.r = F;
                if (F == 0 || F == 1) {
                    M02 = fi6.M0(2131747874, null);
                    textView.setText(fi6.M0(2131747876, null));
                    i2 = R.raw.utyan_newborn;
                } else {
                    i3 = R.raw.filter_no_chats;
                    if (F == 2) {
                        db9Var.setAutoRepeat(false);
                        if (this.x) {
                            textView.setText(fi6.M0(2131750682, null));
                            str3 = fi6.M0(2131750681, null);
                        } else {
                            textView.setText(fi6.M0(2131750684, null));
                            str3 = fi6.M0(2131750683, null);
                        }
                    } else if (F != 4) {
                        db9Var.setAutoRepeat(true);
                        M02 = fi6.M0(2131750767, null);
                        textView.setText(fi6.M0(2131750768, null));
                        i2 = R.raw.filter_new;
                    } else {
                        db9Var.setAutoRepeat(false);
                        textView.setText(fi6.M0(2131750680, null));
                        str3 = fi6.M0(2131750679, null);
                    }
                    db9Var.setVisibility(0);
                    if (ln3Var.r == 1) {
                        if (ln3Var.d) {
                            ln3Var.a = 1.0f;
                            String M03 = fi6.M0(2131747875, null);
                            if (bm.R1() && !bm.Q1()) {
                                M03 = M03.replace('\n', ' ');
                            }
                            twbVar.a(M03, true, false);
                            ln3Var.requestLayout();
                        } else {
                            ln3Var.a(true);
                        }
                    }
                    if (ln3Var.s != i3) {
                        db9Var.f(i3, 100, 100, null);
                        db9Var.d();
                        ln3Var.s = i3;
                    }
                    if (bm.R1() && !bm.Q1()) {
                        str3 = str3.replace('\n', ' ');
                    }
                    twbVar.a(str3, false, false);
                }
                int i10 = i2;
                str3 = M02;
                i3 = i10;
                db9Var.setVisibility(0);
                if (ln3Var.r == 1) {
                }
                if (ln3Var.s != i3) {
                }
                if (bm.R1()) {
                    str3 = str3.replace('\n', ' ');
                }
                twbVar.a(str3, false, false);
            }
            int i11 = this.h;
            if (i11 != 7) {
                byte b = 8;
                if (i11 != 8 && this.b0 != 4) {
                    ln3Var.setOnUtyanAnimationEndListener(new rm3(this, objArr == true ? 1 : 0));
                    ln3Var.setOnUtyanAnimationUpdateListener(new dx(this, b));
                    if (!ln3Var.d && this.f == 0) {
                        nm3Var.U4(0.0f);
                        for (mm3 mm3Var : nm3Var.f0) {
                            ((lb6) mm3Var.a.getLayoutManager()).u = true;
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
                            duration.setInterpolator(bw3.d);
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
            ((tkc) view).d((TLRPC.User) J(i), null, null, false);
        } else if (i4 == 7) {
            tl5 tl5Var = (tl5) view;
            int i12 = this.h;
            if (i12 != 11 && i12 != 12 && i12 != 13) {
                tl5Var.setText(fi6.M0((this.f == 0 && this.e) ? 2131751763 : 2131742283, null));
            } else if (i == 0) {
                tl5Var.setText(fi6.M0(2131748970, null));
            } else {
                tl5Var.setText(fi6.M0(2131748969, null));
            }
        } else if (i4 != 11) {
            TLRPC.RequestPeerType requestPeerType = this.U;
            if (i4 != 12) {
                switch (i4) {
                    case 14:
                        tl5 tl5Var2 = (tl5) view;
                        tl5Var2.setTextSize(14.0f);
                        if (tl5Var2.getTextView() != null) {
                            xyb.X(tl5Var2.getTextView(), vxb.s6, null);
                        } else {
                            tl5Var2.setTextColor(vxb.v0(null, vxb.s6, false));
                        }
                        xyb.h(vxb.Y6, null, tl5Var2);
                        byte b2 = ((im3) J(i)).a;
                        if (b2 != 0) {
                            if (b2 != 1) {
                                if (b2 == 2) {
                                    tl5Var2.setText(fi6.M0(2131750733, null));
                                    break;
                                }
                            } else {
                                tl5Var2.setText(fi6.M0(2131748015, null));
                                break;
                            }
                        } else {
                            tl5Var2.setText(fi6.M0(2131748016, null));
                            break;
                        }
                        break;
                    case 15:
                        ((wk9) view).set(requestPeerType);
                        break;
                    case 16:
                        ((vn3) view).set(requestPeerType);
                        break;
                    case 17:
                        mn3 mn3Var = (mn3) view;
                        TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates = ((wm3) this.N.get(i)).i;
                        if (tL_chatlists_chatlistUpdates != null) {
                            int size = tL_chatlists_chatlistUpdates.missing_peers.size();
                            mn3Var.b(bm.Q2(fi6.G(size, "FolderUpdatesTitle", new Object[0]), vxb.C6, 0, null, null), fi6.G(size, "FolderUpdatesSubtitle", new Object[0]));
                            break;
                        }
                        break;
                    default:
                        switch (i4) {
                            case 20:
                                sb5 sb5Var = (sb5) view;
                                if (nm3Var.O0) {
                                    if (i == 0) {
                                        sb5Var.setText(fi6.M0(nm3Var.R0 != 0 ? 2131745902 : 2131745900, null));
                                        break;
                                    } else {
                                        sb5Var.setText(fi6.M0(2131745899, null));
                                        break;
                                    }
                                } else if (this.h == 3) {
                                    if (i == 0) {
                                        sb5Var.setText(fi6.M0(2131750540, null));
                                        break;
                                    } else {
                                        sb5Var.setText(fi6.M0(2131745899, null));
                                        break;
                                    }
                                }
                                break;
                            case 21:
                                ji3 ji3Var2 = (ji3) view;
                                ei3 ei3Var = new ei3();
                                ei3Var.a = fi6.M0(2131744331, null);
                                ei3Var.b = fi6.M0(2131744332, null);
                                ji3Var2.s2 = false;
                                ji3Var2.t2 = false;
                                ji3Var2.setDialog(ei3Var);
                                if (ji3Var2.getMeasuredHeight() > 0 && ji3Var2.getMeasuredHeight() != ji3Var2.G()) {
                                    ji3Var2.requestLayout();
                                    break;
                                }
                                break;
                            case 22:
                                ((tl5) view).setText((String) J(i));
                                break;
                            case 23:
                                Object J2 = J(i);
                                ji3 ji3Var3 = (ji3) view;
                                if (J2 instanceof TLRPC.Chat) {
                                    TLRPC.Chat chat3 = (TLRPC.Chat) J2;
                                    ji3Var3.Q0 = bf2.e0(i5, chat3);
                                    ji3Var3.setCustomMessageWithoutRebuild(fi6.G(chat3.participants_count, "Members", new Object[0]));
                                    ji3Var3.d0(-chat3.id, null, 0, false, false);
                                    break;
                                } else {
                                    TLRPC.User user = (TLRPC.User) J2;
                                    ji3Var3.Q0 = bf2.f0(i5, user);
                                    ji3Var3.setCustomMessageWithoutRebuild(fi6.M0(2131753143, null));
                                    ji3Var3.d0(user.id, null, 0, false, false);
                                    break;
                                }
                        }
                }
            } else {
                if (!(view instanceof pub)) {
                    return;
                }
                pub pubVar = (pub) view;
                int i13 = vxb.k6;
                pubVar.g(i13, i13);
                if (requestPeerType == null) {
                    pubVar.o(R.drawable.msg_groups_create, fi6.M0(2131751706, null), this.f != 0);
                } else if (requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) {
                    pubVar.o(R.drawable.msg_channel_create, fi6.M0(2131751711, null), true);
                } else {
                    pubVar.o(R.drawable.msg_groups_create, fi6.M0(2131751705, null), true);
                }
                pubVar.E = true;
                pubVar.setOffsetFromImage(75);
            }
        } else {
            fvb fvbVar = (fvb) view;
            fvbVar.setText(fi6.M0(2131743823, null));
            if (this.P == null) {
                Drawable drawable = this.c.getResources().getDrawable(R.drawable.arrow_newchat);
                this.P = drawable;
                drawable.setColorFilter(new PorterDuffColorFilter(vxb.v0(null, vxb.v6, false), PorterDuff.Mode.MULTIPLY));
            }
            dd6 textView2 = fvbVar.getTextView();
            if (textView2 != null) {
                xyb.x(textView2, this.P, vxb.v6, null, PorterDuff.Mode.MULTIPLY);
            }
            textView2.setCompoundDrawablePadding(bm.M(4.0f));
            textView2.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, nm3Var.R3 ? null : this.P, (Drawable) null);
            textView2.getLayoutParams().width = -2;
        }
        if (i < this.f + 1) {
        }
    }

    @Override // fi3
    public final void u(ji3 ji3Var) {
        this.S.d5(ji3Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v13, types: [oo4] */
    /* JADX WARN: Type inference failed for: r2v14, types: [android.view.View, android.view.ViewGroup, b6] */
    /* JADX WARN: Type inference failed for: r2v15, types: [android.view.View, pi3, rg0] */
    /* JADX WARN: Type inference failed for: r2v16, types: [ln3] */
    /* JADX WARN: Type inference failed for: r2v17, types: [tkc] */
    /* JADX WARN: Type inference failed for: r2v18, types: [android.view.View, tl5] */
    /* JADX WARN: Type inference failed for: r2v19, types: [android.view.View, wla] */
    /* JADX WARN: Type inference failed for: r2v2, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v20, types: [xm3] */
    /* JADX WARN: Type inference failed for: r2v21, types: [android.view.View, um3] */
    /* JADX WARN: Type inference failed for: r2v22, types: [android.view.View, tl5] */
    /* JADX WARN: Type inference failed for: r2v23, types: [android.view.View, android.widget.LinearLayout, wk9] */
    /* JADX WARN: Type inference failed for: r2v24, types: [tm3] */
    /* JADX WARN: Type inference failed for: r2v25, types: [mn3] */
    /* JADX WARN: Type inference failed for: r2v26, types: [n82] */
    /* JADX WARN: Type inference failed for: r2v27, types: [android.view.ViewGroup, xm3] */
    /* JADX WARN: Type inference failed for: r2v28, types: [sb5] */
    /* JADX WARN: Type inference failed for: r2v29, types: [tl5] */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v31, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v32, types: [android.view.View, pub] */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r4v4, types: [android.view.ViewGroup, tl5] */
    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        int i2;
        rxb rxbVar;
        ?? r2;
        ji3 ji3Var;
        byte b = 2;
        nm3 nm3Var = this.S;
        long j = this.W;
        byte b2 = 0;
        Context context = this.c;
        switch (i) {
            case 0:
            case 21:
                int i3 = this.h;
                if (i3 == 2 || i3 == 15) {
                    i2 = 15;
                    rxbVar = null;
                    r2 = new d49(context, null);
                } else {
                    i2 = 15;
                    rxbVar = null;
                    ji3 ji3Var2 = new ji3(nm3Var, this.c, false, this.G, null);
                    if (O()) {
                        sm3 sm3Var = new sm3(this, b2);
                        ji3Var2.J1 = true;
                        ji3Var2.K1 = sm3Var;
                    }
                    ji3Var2.setArchivedPullAnimation(this.M);
                    ji3Var2.setPreloader(this.Q);
                    ji3Var2.setDialogCellDelegate(this);
                    ji3Var2.setIsTransitionSupport(this.T);
                    if (i == 21) {
                        ji3Var2.G = new sna(ji3Var2.getContext(), ji3Var2, false, R.drawable.forward_to_stories, ji3Var2.J4);
                        ji3Var2.F = true;
                    }
                    if (j != 0) {
                        ji3Var2.O0 = true;
                    }
                    r2 = ji3Var2;
                }
                if (this.h == i2) {
                    xyb.h(vxb.X5, rxbVar, r2);
                    break;
                }
                break;
            case 1:
            case 13:
                r2 = new oo4(context, null);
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
                ?? tl5Var = new tl5(context);
                tl5Var.setText(fi6.M0(2131746002, null));
                TextView textView = new TextView(context);
                zu2.r(textView, 1, 15.0f);
                zs8.y(textView, vxb.F6, null, null, 2131746001);
                textView.setGravity((fi6.a0 ? 3 : 5) | 16);
                tl5Var.addView(textView, x2f.d(-1, -1.0f, (fi6.a0 ? 3 : 5) | 48, 17.0f, 15.0f, 17.0f, 0.0f));
                textView.setOnClickListener(new vh3(this, b));
                ji3Var = tl5Var;
                r2 = ji3Var;
                break;
            case 3:
                r2 = new b6(context, (byte) 11);
                xyb.h(vxb.U6, null, r2);
                View view = new View(context);
                xyb.Z(view, context, R.drawable.greydivider, vxb.V6);
                r2.addView(view, x2f.c(-1.0f, -1));
                break;
            case 4:
                r2 = new pi3(context);
                ImageReceiver imageReceiver = new ImageReceiver(r2);
                r2.f = imageReceiver;
                r2.h = new ad0((rxb) null);
                r2.w = bm.M(40.0f);
                r2.F = bm.M(10.0f);
                r2.H = wkc.t0;
                vxb.P(context);
                imageReceiver.q0(bm.M(26.0f));
                break;
            case 5:
                r2 = new ln3(context);
                break;
            case 6:
                r2 = new tkc(context, 8, 0, false);
                break;
            case 7:
                r2 = new tl5(context);
                if (!nm3Var.O0) {
                    r2.setPadding(0, 0, 0, bm.M(12.0f));
                    break;
                }
                break;
            case 8:
                r2 = new wla(context, (ms9) null);
                Drawable W0 = vxb.W0(context, R.drawable.greydivider, vxb.V6);
                lp2 lp2Var = new lp2(new ColorDrawable(vxb.v0(null, vxb.U6, false)), W0);
                lp2Var.x = true;
                r2.setBackgroundDrawable(lp2Var);
                E(r2, W0);
                break;
            case 9:
            case 12:
            default:
                r2 = new pub(context);
                if (this.h == 15) {
                    xyb.h(vxb.X5, null, r2);
                    break;
                }
                break;
            case 10:
                r2 = new xm3(this, context);
                break;
            case 11:
                r2 = new um3(this, context);
                Drawable W02 = vxb.W0(context, R.drawable.greydivider, vxb.V6);
                lp2 lp2Var2 = new lp2(new ColorDrawable(vxb.v0(null, vxb.U6, false)), W02);
                lp2Var2.x = true;
                r2.setBackgroundDrawable(lp2Var2);
                E(r2, W02);
                break;
            case 14:
                r2 = new tl5(this.c, vxb.Z6, 16, 0, false, null);
                r2.setHeight(32);
                r2.setClickable(false);
                break;
            case 15:
                r2 = new wk9(context);
                r2.b = new ArrayList();
                r2.setOrientation(1);
                xyb.h(vxb.U6, null, r2);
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
                r2.addView(new xs(this.c, this.G, null, new rm3(this, (byte) 1), null), x2f.d(-1, -1.0f, 17, 0.0f, -40.0f, 0.0f, 0.0f));
                break;
            case 20:
                r2 = new sb5(context, null);
                break;
            case 22:
                r2 = new tl5(context);
                break;
            case 23:
                ji3 ji3Var3 = new ji3(nm3Var, this.c, false, this.G, null);
                ji3Var = ji3Var3;
                if (j != 0) {
                    ji3Var3.O0 = true;
                    ji3Var3.P0 = true;
                    ji3Var = ji3Var3;
                }
                r2 = ji3Var;
                break;
        }
        r2.setLayoutParams(new ng9(-1, (i == 5 || i == 19) ? -1 : -2));
        return new kf9(r2);
    }

    @Override // fg9
    public final void y(bh9 bh9Var) {
        View view = bh9Var.a;
        if (view instanceof ji3) {
            ji3 ji3Var = (ji3) view;
            ji3Var.a0(this.I, false);
            ji3Var.c0(this.y.contains(Long.valueOf(ji3Var.getDialogId())), false);
        }
    }

    public void K() {
    }

    public void L() {
    }

    public void M(TLRPC.User user) {
    }

    public void o(ji3 ji3Var) {
    }

    public void v(ji3 ji3Var) {
    }
}
