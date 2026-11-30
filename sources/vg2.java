// default package

import android.content.Context;
import android.util.LongSparseArray;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class vg2 extends e {
    public static final int V = -2;
    public static final int W = -3;
    public static final int X = -4;
    public static final int Y = -5;
    public static final int Z = -6;
    public static final int a0 = -7;
    public static final int b0 = -8;
    public static final int c0 = -9;
    public static final int d0 = -10;
    public static final int e0 = -11;
    public static final int f0 = -12;
    public static final int g0 = -13;
    public static final int h0 = -14;
    public static final int i0 = -15;
    public static final int j0 = -16;
    public static final int k0 = -17;
    public static final int l0 = -18;
    public static final int m0 = -19;
    public static final int n0 = -20;
    public static final int o0 = -21;
    public String E;
    public int F;
    public final og2 G;
    public TL_account.connectedBots H;
    public TL_account.TL_connectedBot I;
    public boolean J;
    public TL_account.TL_businessBotRights K;
    public boolean L;
    public boolean M;
    public TLRPC.User N;
    public final LongSparseArray O;
    public int P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public yna a;
    public ug2 b;
    public hcc c;
    public cy9 d;
    public FrameLayout e;
    public EditTextBoldCursor f;
    public View h;
    public b6 n;
    public TextView r;
    public ImageView s;
    public v41 w;
    public boolean x;
    public boolean y;

    public vg2() {
        super(null);
        this.F = 0;
        this.G = new og2(this, (byte) 4);
        this.K = TL_account.TL_businessBotRights.makeDefault();
        this.N = null;
        this.O = new LongSparseArray();
        this.P = -4;
        this.Q = true;
        this.R = false;
        this.S = false;
    }

    public final void X(int i, boolean z, final Runnable runnable) {
        final byte b = 1;
        final byte b2 = 0;
        if (!this.L && i == h0 && z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M0 = sc6.M0(2131752760, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = gl.T2(sc6.a0(null, null, 2131752761, cec.p(this.N)));
            alertDialog$Builder.g(sc6.M0(2131752562, null), null);
            alertDialog$Builder.j(sc6.M0(2131754269, null), new ed(this) { // from class: sg2
                public final /* synthetic */ vg2 b;

                {
                    this.b = this;
                }

                @Override // ed
                public final void w(hd hdVar2, int i2) {
                    byte b3 = b2;
                    Runnable runnable2 = runnable;
                    vg2 vg2Var = this.b;
                    switch (b3) {
                        case 0:
                            vg2Var.L = true;
                            runnable2.run();
                            break;
                        default:
                            vg2Var.M = true;
                            runnable2.run();
                            break;
                    }
                }
            });
            alertDialog$Builder.c(-1);
            alertDialog$Builder.o();
            return;
        }
        if (this.M || !z || (i != k0 && i != l0 && i != m0 && i != n0)) {
            runnable.run();
            return;
        }
        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        String M02 = sc6.M0(2131752760, null);
        hd hdVar2 = alertDialog$Builder2.a;
        hdVar2.S = M02;
        hdVar2.U = gl.T2(sc6.a0(null, null, 2131752774, cec.p(this.N)));
        alertDialog$Builder2.g(sc6.M0(2131752562, null), null);
        alertDialog$Builder2.j(sc6.M0(2131754269, null), new ed(this) { // from class: sg2
            public final /* synthetic */ vg2 b;

            {
                this.b = this;
            }

            @Override // ed
            public final void w(hd hdVar22, int i2) {
                byte b3 = b;
                Runnable runnable2 = runnable;
                vg2 vg2Var = this.b;
                switch (b3) {
                    case 0:
                        vg2Var.L = true;
                        runnable2.run();
                        break;
                    default:
                        vg2Var.M = true;
                        runnable2.run();
                        break;
                }
            }
        });
        alertDialog$Builder2.c(-1);
        alertDialog$Builder2.o();
    }

    public final void Y(boolean z) {
        if (this.a == null) {
            return;
        }
        this.a.a(Z(), z);
    }

    public final boolean Z() {
        v41 v41Var;
        if (this.U) {
            TLRPC.User user = this.N;
            boolean z = user != null;
            TL_account.TL_connectedBot tL_connectedBot = this.I;
            if (z == (tL_connectedBot != null)) {
                if ((user == null ? 0L : user.id) != (tL_connectedBot != null ? tL_connectedBot.bot_id : 0L) || (user != null && (!this.K.equals(tL_connectedBot.rights) || ((v41Var = this.w) != null && v41Var.g())))) {
                }
            }
            return true;
        }
        return false;
    }

    public final /* synthetic */ void a0(TLObject tLObject) {
        ce7.s1(this.currentAccount).Y3((TLRPC.Updates) tLObject, false);
    }

    public final void b0(TLRPC.TL_error tL_error, TLObject tLObject, int[] iArr, ArrayList arrayList, boolean z, TLRPC.User user) {
        e S;
        if (tL_error != null) {
            this.a.b(false);
            e31.e0(tL_error);
            return;
        }
        if (tLObject instanceof TLRPC.TL_boolFalse) {
            this.a.b(false);
            mqb.x(null, 2131743526, e31.b0(this), null);
            return;
        }
        if (tLObject instanceof TLRPC.Updates) {
            Utilities.d.c(new la2(this, tLObject, (byte) 18));
        }
        int i = iArr[0] + 1;
        iArr[0] = i;
        if (i == arrayList.size()) {
            z31.a(this.currentAccount).b();
            ce7 messagesController = getMessagesController();
            messagesController.i1.clear();
            messagesController.p1.clear();
            finishFragment();
            if (!z || user == null) {
                if (user == null || (S = LaunchActivity.S()) == null) {
                    return;
                }
                e31.b0(S).Q(R.raw.contact_check, 36, sc6.a0(null, null, 2131752757, cec.r(user))).j();
                return;
            }
            e S2 = LaunchActivity.S();
            if (S2 != null) {
                e31.b0(S2).Q(R.raw.contact_check, 36, sc6.a0(null, null, 2131752790, cec.r(user))).j();
            }
        }
    }

    public final void c0(tac tacVar, final View view) {
        if (!tacVar.g || this.w.h(tacVar)) {
            return;
        }
        int i = tacVar.d;
        final byte b = 1;
        if (i == -1) {
            v41 v41Var = this.w;
            this.J = true;
            v41Var.h = true;
            this.c.g3.O(true);
            Y(true);
            return;
        }
        final byte b2 = 0;
        if (i == V) {
            v41 v41Var2 = this.w;
            this.J = false;
            v41Var2.h = false;
            this.c.g3.O(true);
            Y(true);
            return;
        }
        if (i == W) {
            this.N = null;
            this.c.g3.O(true);
            Y(true);
            return;
        }
        if (tacVar.a == 13) {
            TLRPC.User user = (TLRPC.User) this.O.get(tacVar.y);
            if (user != null) {
                if (user.bot_business) {
                    this.N = user;
                    gl.u1(this.f);
                    this.c.g3.O(true);
                    Y(true);
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
                String M0 = sc6.M0(2131752782, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = gl.T2(sc6.M0(2131752783, null));
                alertDialog$Builder.j(sc6.M0(2131747550, null), null);
                showDialog(hdVar);
                return;
            }
            return;
        }
        if (i == X) {
            boolean z = !this.Q;
            this.Q = z;
            ((knb) view).setChecked(z);
            this.c.g3.O(true);
            return;
        }
        if (i == Y) {
            int i2 = -this.P;
            this.P = i2;
            gl.B3(i2, view, null);
            return;
        }
        if (i == Z) {
            TL_account.TL_businessBotRights tL_businessBotRights = this.K;
            boolean z2 = !tL_businessBotRights.reply;
            tL_businessBotRights.reply = z2;
            ((bh2) view).c(z2, true);
            this.c.g3.O(true);
            Y(true);
            return;
        }
        if (i == a0) {
            TL_account.TL_businessBotRights tL_businessBotRights2 = this.K;
            boolean z3 = !tL_businessBotRights2.read_messages;
            tL_businessBotRights2.read_messages = z3;
            ((bh2) view).c(z3, true);
            this.c.g3.O(true);
            Y(true);
            return;
        }
        if (i == b0) {
            TL_account.TL_businessBotRights tL_businessBotRights3 = this.K;
            boolean z4 = !tL_businessBotRights3.delete_sent_messages;
            tL_businessBotRights3.delete_sent_messages = z4;
            ((bh2) view).c(z4, true);
            this.c.g3.O(true);
            Y(true);
            return;
        }
        if (i == c0) {
            TL_account.TL_businessBotRights tL_businessBotRights4 = this.K;
            boolean z5 = !tL_businessBotRights4.delete_received_messages;
            tL_businessBotRights4.delete_received_messages = z5;
            ((bh2) view).c(z5, true);
            this.c.g3.O(true);
            Y(true);
            return;
        }
        if (i == d0) {
            boolean z6 = !this.R;
            this.R = z6;
            ((knb) view).setChecked(z6);
            this.c.g3.O(true);
            return;
        }
        if (i == e0) {
            TL_account.TL_businessBotRights tL_businessBotRights5 = this.K;
            boolean z7 = !tL_businessBotRights5.edit_name;
            tL_businessBotRights5.edit_name = z7;
            ((bh2) view).c(z7, true);
            this.c.g3.O(true);
            Y(true);
            return;
        }
        if (i == f0) {
            TL_account.TL_businessBotRights tL_businessBotRights6 = this.K;
            boolean z8 = !tL_businessBotRights6.edit_bio;
            tL_businessBotRights6.edit_bio = z8;
            ((bh2) view).c(z8, true);
            this.c.g3.O(true);
            Y(true);
            return;
        }
        if (i == g0) {
            TL_account.TL_businessBotRights tL_businessBotRights7 = this.K;
            boolean z9 = !tL_businessBotRights7.edit_profile_photo;
            tL_businessBotRights7.edit_profile_photo = z9;
            ((bh2) view).c(z9, true);
            this.c.g3.O(true);
            Y(true);
            return;
        }
        if (i == h0) {
            final byte b3 = 5;
            X(i, !this.K.edit_username, new Runnable(this) { // from class: ng2
                public final /* synthetic */ vg2 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b4 = b3;
                    View view2 = view;
                    vg2 vg2Var = this.b;
                    vg2Var.getClass();
                    switch (b4) {
                        case 0:
                            TL_account.TL_businessBotRights tL_businessBotRights8 = vg2Var.K;
                            boolean z10 = !tL_businessBotRights8.view_gifts;
                            tL_businessBotRights8.view_gifts = z10;
                            ((bh2) view2).c(z10, true);
                            vg2Var.c.g3.O(true);
                            vg2Var.Y(true);
                            break;
                        case 1:
                            TL_account.TL_businessBotRights tL_businessBotRights9 = vg2Var.K;
                            boolean z11 = !tL_businessBotRights9.sell_gifts;
                            tL_businessBotRights9.sell_gifts = z11;
                            ((bh2) view2).c(z11, true);
                            vg2Var.c.g3.O(true);
                            vg2Var.Y(true);
                            break;
                        case 2:
                            TL_account.TL_businessBotRights tL_businessBotRights10 = vg2Var.K;
                            boolean z12 = !tL_businessBotRights10.change_gift_settings;
                            tL_businessBotRights10.change_gift_settings = z12;
                            ((bh2) view2).c(z12, true);
                            vg2Var.c.g3.O(true);
                            vg2Var.Y(true);
                            break;
                        case 3:
                            TL_account.TL_businessBotRights tL_businessBotRights11 = vg2Var.K;
                            boolean z13 = !tL_businessBotRights11.transfer_and_upgrade_gifts;
                            tL_businessBotRights11.transfer_and_upgrade_gifts = z13;
                            ((bh2) view2).c(z13, true);
                            vg2Var.c.g3.O(true);
                            vg2Var.Y(true);
                            break;
                        case 4:
                            TL_account.TL_businessBotRights tL_businessBotRights12 = vg2Var.K;
                            boolean z14 = !tL_businessBotRights12.transfer_stars;
                            tL_businessBotRights12.transfer_stars = z14;
                            ((bh2) view2).c(z14, true);
                            vg2Var.c.g3.O(true);
                            vg2Var.Y(true);
                            break;
                        default:
                            TL_account.TL_businessBotRights tL_businessBotRights13 = vg2Var.K;
                            boolean z15 = !tL_businessBotRights13.edit_username;
                            tL_businessBotRights13.edit_username = z15;
                            ((bh2) view2).c(z15, true);
                            vg2Var.c.g3.O(true);
                            vg2Var.Y(true);
                            break;
                    }
                }
            });
            return;
        }
        if (i == i0) {
            boolean z10 = !this.S;
            this.S = z10;
            ((knb) view).setChecked(z10);
            this.c.g3.O(true);
            return;
        }
        if (i == j0) {
            X(i, !this.K.view_gifts, new Runnable(this) { // from class: ng2
                public final /* synthetic */ vg2 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b4 = b2;
                    View view2 = view;
                    vg2 vg2Var = this.b;
                    vg2Var.getClass();
                    switch (b4) {
                        case 0:
                            TL_account.TL_businessBotRights tL_businessBotRights8 = vg2Var.K;
                            boolean z102 = !tL_businessBotRights8.view_gifts;
                            tL_businessBotRights8.view_gifts = z102;
                            ((bh2) view2).c(z102, true);
                            vg2Var.c.g3.O(true);
                            vg2Var.Y(true);
                            break;
                        case 1:
                            TL_account.TL_businessBotRights tL_businessBotRights9 = vg2Var.K;
                            boolean z11 = !tL_businessBotRights9.sell_gifts;
                            tL_businessBotRights9.sell_gifts = z11;
                            ((bh2) view2).c(z11, true);
                            vg2Var.c.g3.O(true);
                            vg2Var.Y(true);
                            break;
                        case 2:
                            TL_account.TL_businessBotRights tL_businessBotRights10 = vg2Var.K;
                            boolean z12 = !tL_businessBotRights10.change_gift_settings;
                            tL_businessBotRights10.change_gift_settings = z12;
                            ((bh2) view2).c(z12, true);
                            vg2Var.c.g3.O(true);
                            vg2Var.Y(true);
                            break;
                        case 3:
                            TL_account.TL_businessBotRights tL_businessBotRights11 = vg2Var.K;
                            boolean z13 = !tL_businessBotRights11.transfer_and_upgrade_gifts;
                            tL_businessBotRights11.transfer_and_upgrade_gifts = z13;
                            ((bh2) view2).c(z13, true);
                            vg2Var.c.g3.O(true);
                            vg2Var.Y(true);
                            break;
                        case 4:
                            TL_account.TL_businessBotRights tL_businessBotRights12 = vg2Var.K;
                            boolean z14 = !tL_businessBotRights12.transfer_stars;
                            tL_businessBotRights12.transfer_stars = z14;
                            ((bh2) view2).c(z14, true);
                            vg2Var.c.g3.O(true);
                            vg2Var.Y(true);
                            break;
                        default:
                            TL_account.TL_businessBotRights tL_businessBotRights13 = vg2Var.K;
                            boolean z15 = !tL_businessBotRights13.edit_username;
                            tL_businessBotRights13.edit_username = z15;
                            ((bh2) view2).c(z15, true);
                            vg2Var.c.g3.O(true);
                            vg2Var.Y(true);
                            break;
                    }
                }
            });
            return;
        }
        if (i == k0) {
            X(i, !this.K.sell_gifts, new Runnable(this) { // from class: ng2
                public final /* synthetic */ vg2 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b4 = b;
                    View view2 = view;
                    vg2 vg2Var = this.b;
                    vg2Var.getClass();
                    switch (b4) {
                        case 0:
                            TL_account.TL_businessBotRights tL_businessBotRights8 = vg2Var.K;
                            boolean z102 = !tL_businessBotRights8.view_gifts;
                            tL_businessBotRights8.view_gifts = z102;
                            ((bh2) view2).c(z102, true);
                            vg2Var.c.g3.O(true);
                            vg2Var.Y(true);
                            break;
                        case 1:
                            TL_account.TL_businessBotRights tL_businessBotRights9 = vg2Var.K;
                            boolean z11 = !tL_businessBotRights9.sell_gifts;
                            tL_businessBotRights9.sell_gifts = z11;
                            ((bh2) view2).c(z11, true);
                            vg2Var.c.g3.O(true);
                            vg2Var.Y(true);
                            break;
                        case 2:
                            TL_account.TL_businessBotRights tL_businessBotRights10 = vg2Var.K;
                            boolean z12 = !tL_businessBotRights10.change_gift_settings;
                            tL_businessBotRights10.change_gift_settings = z12;
                            ((bh2) view2).c(z12, true);
                            vg2Var.c.g3.O(true);
                            vg2Var.Y(true);
                            break;
                        case 3:
                            TL_account.TL_businessBotRights tL_businessBotRights11 = vg2Var.K;
                            boolean z13 = !tL_businessBotRights11.transfer_and_upgrade_gifts;
                            tL_businessBotRights11.transfer_and_upgrade_gifts = z13;
                            ((bh2) view2).c(z13, true);
                            vg2Var.c.g3.O(true);
                            vg2Var.Y(true);
                            break;
                        case 4:
                            TL_account.TL_businessBotRights tL_businessBotRights12 = vg2Var.K;
                            boolean z14 = !tL_businessBotRights12.transfer_stars;
                            tL_businessBotRights12.transfer_stars = z14;
                            ((bh2) view2).c(z14, true);
                            vg2Var.c.g3.O(true);
                            vg2Var.Y(true);
                            break;
                        default:
                            TL_account.TL_businessBotRights tL_businessBotRights13 = vg2Var.K;
                            boolean z15 = !tL_businessBotRights13.edit_username;
                            tL_businessBotRights13.edit_username = z15;
                            ((bh2) view2).c(z15, true);
                            vg2Var.c.g3.O(true);
                            vg2Var.Y(true);
                            break;
                    }
                }
            });
            return;
        }
        if (i == l0) {
            final byte b4 = 2;
            X(i, !this.K.change_gift_settings, new Runnable(this) { // from class: ng2
                public final /* synthetic */ vg2 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b42 = b4;
                    View view2 = view;
                    vg2 vg2Var = this.b;
                    vg2Var.getClass();
                    switch (b42) {
                        case 0:
                            TL_account.TL_businessBotRights tL_businessBotRights8 = vg2Var.K;
                            boolean z102 = !tL_businessBotRights8.view_gifts;
                            tL_businessBotRights8.view_gifts = z102;
                            ((bh2) view2).c(z102, true);
                            vg2Var.c.g3.O(true);
                            vg2Var.Y(true);
                            break;
                        case 1:
                            TL_account.TL_businessBotRights tL_businessBotRights9 = vg2Var.K;
                            boolean z11 = !tL_businessBotRights9.sell_gifts;
                            tL_businessBotRights9.sell_gifts = z11;
                            ((bh2) view2).c(z11, true);
                            vg2Var.c.g3.O(true);
                            vg2Var.Y(true);
                            break;
                        case 2:
                            TL_account.TL_businessBotRights tL_businessBotRights10 = vg2Var.K;
                            boolean z12 = !tL_businessBotRights10.change_gift_settings;
                            tL_businessBotRights10.change_gift_settings = z12;
                            ((bh2) view2).c(z12, true);
                            vg2Var.c.g3.O(true);
                            vg2Var.Y(true);
                            break;
                        case 3:
                            TL_account.TL_businessBotRights tL_businessBotRights11 = vg2Var.K;
                            boolean z13 = !tL_businessBotRights11.transfer_and_upgrade_gifts;
                            tL_businessBotRights11.transfer_and_upgrade_gifts = z13;
                            ((bh2) view2).c(z13, true);
                            vg2Var.c.g3.O(true);
                            vg2Var.Y(true);
                            break;
                        case 4:
                            TL_account.TL_businessBotRights tL_businessBotRights12 = vg2Var.K;
                            boolean z14 = !tL_businessBotRights12.transfer_stars;
                            tL_businessBotRights12.transfer_stars = z14;
                            ((bh2) view2).c(z14, true);
                            vg2Var.c.g3.O(true);
                            vg2Var.Y(true);
                            break;
                        default:
                            TL_account.TL_businessBotRights tL_businessBotRights13 = vg2Var.K;
                            boolean z15 = !tL_businessBotRights13.edit_username;
                            tL_businessBotRights13.edit_username = z15;
                            ((bh2) view2).c(z15, true);
                            vg2Var.c.g3.O(true);
                            vg2Var.Y(true);
                            break;
                    }
                }
            });
            return;
        }
        if (i == m0) {
            final byte b5 = 3;
            X(i, !this.K.transfer_and_upgrade_gifts, new Runnable(this) { // from class: ng2
                public final /* synthetic */ vg2 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b42 = b5;
                    View view2 = view;
                    vg2 vg2Var = this.b;
                    vg2Var.getClass();
                    switch (b42) {
                        case 0:
                            TL_account.TL_businessBotRights tL_businessBotRights8 = vg2Var.K;
                            boolean z102 = !tL_businessBotRights8.view_gifts;
                            tL_businessBotRights8.view_gifts = z102;
                            ((bh2) view2).c(z102, true);
                            vg2Var.c.g3.O(true);
                            vg2Var.Y(true);
                            break;
                        case 1:
                            TL_account.TL_businessBotRights tL_businessBotRights9 = vg2Var.K;
                            boolean z11 = !tL_businessBotRights9.sell_gifts;
                            tL_businessBotRights9.sell_gifts = z11;
                            ((bh2) view2).c(z11, true);
                            vg2Var.c.g3.O(true);
                            vg2Var.Y(true);
                            break;
                        case 2:
                            TL_account.TL_businessBotRights tL_businessBotRights10 = vg2Var.K;
                            boolean z12 = !tL_businessBotRights10.change_gift_settings;
                            tL_businessBotRights10.change_gift_settings = z12;
                            ((bh2) view2).c(z12, true);
                            vg2Var.c.g3.O(true);
                            vg2Var.Y(true);
                            break;
                        case 3:
                            TL_account.TL_businessBotRights tL_businessBotRights11 = vg2Var.K;
                            boolean z13 = !tL_businessBotRights11.transfer_and_upgrade_gifts;
                            tL_businessBotRights11.transfer_and_upgrade_gifts = z13;
                            ((bh2) view2).c(z13, true);
                            vg2Var.c.g3.O(true);
                            vg2Var.Y(true);
                            break;
                        case 4:
                            TL_account.TL_businessBotRights tL_businessBotRights12 = vg2Var.K;
                            boolean z14 = !tL_businessBotRights12.transfer_stars;
                            tL_businessBotRights12.transfer_stars = z14;
                            ((bh2) view2).c(z14, true);
                            vg2Var.c.g3.O(true);
                            vg2Var.Y(true);
                            break;
                        default:
                            TL_account.TL_businessBotRights tL_businessBotRights13 = vg2Var.K;
                            boolean z15 = !tL_businessBotRights13.edit_username;
                            tL_businessBotRights13.edit_username = z15;
                            ((bh2) view2).c(z15, true);
                            vg2Var.c.g3.O(true);
                            vg2Var.Y(true);
                            break;
                    }
                }
            });
        } else if (i == n0) {
            final byte b6 = 4;
            X(i, !this.K.transfer_stars, new Runnable(this) { // from class: ng2
                public final /* synthetic */ vg2 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b42 = b6;
                    View view2 = view;
                    vg2 vg2Var = this.b;
                    vg2Var.getClass();
                    switch (b42) {
                        case 0:
                            TL_account.TL_businessBotRights tL_businessBotRights8 = vg2Var.K;
                            boolean z102 = !tL_businessBotRights8.view_gifts;
                            tL_businessBotRights8.view_gifts = z102;
                            ((bh2) view2).c(z102, true);
                            vg2Var.c.g3.O(true);
                            vg2Var.Y(true);
                            break;
                        case 1:
                            TL_account.TL_businessBotRights tL_businessBotRights9 = vg2Var.K;
                            boolean z11 = !tL_businessBotRights9.sell_gifts;
                            tL_businessBotRights9.sell_gifts = z11;
                            ((bh2) view2).c(z11, true);
                            vg2Var.c.g3.O(true);
                            vg2Var.Y(true);
                            break;
                        case 2:
                            TL_account.TL_businessBotRights tL_businessBotRights10 = vg2Var.K;
                            boolean z12 = !tL_businessBotRights10.change_gift_settings;
                            tL_businessBotRights10.change_gift_settings = z12;
                            ((bh2) view2).c(z12, true);
                            vg2Var.c.g3.O(true);
                            vg2Var.Y(true);
                            break;
                        case 3:
                            TL_account.TL_businessBotRights tL_businessBotRights11 = vg2Var.K;
                            boolean z13 = !tL_businessBotRights11.transfer_and_upgrade_gifts;
                            tL_businessBotRights11.transfer_and_upgrade_gifts = z13;
                            ((bh2) view2).c(z13, true);
                            vg2Var.c.g3.O(true);
                            vg2Var.Y(true);
                            break;
                        case 4:
                            TL_account.TL_businessBotRights tL_businessBotRights12 = vg2Var.K;
                            boolean z14 = !tL_businessBotRights12.transfer_stars;
                            tL_businessBotRights12.transfer_stars = z14;
                            ((bh2) view2).c(z14, true);
                            vg2Var.c.g3.O(true);
                            vg2Var.Y(true);
                            break;
                        default:
                            TL_account.TL_businessBotRights tL_businessBotRights13 = vg2Var.K;
                            boolean z15 = !tL_businessBotRights13.edit_username;
                            tL_businessBotRights13.edit_username = z15;
                            ((bh2) view2).c(z15, true);
                            vg2Var.c.g3.O(true);
                            vg2Var.Y(true);
                            break;
                    }
                }
            });
        } else if (i == o0) {
            X(i, !this.K.manage_stories, new og2(this, b2));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(sc6.M0(2131752756, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new tg2(this, (byte) 0));
        this.a = this.simpleActionBar.u(sc6.M0(2131745666, null));
        Y(false);
        FrameLayout frameLayout = new FrameLayout(context);
        new LinearLayout(getParentActivity()).setOrientation(0);
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(getParentActivity());
        this.f = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 17.0f);
        nrb.D(this.f, pqb.H6, null);
        EditTextBoldCursor editTextBoldCursor2 = this.f;
        int i = pqb.G6;
        nrb.X(editTextBoldCursor2, i, null);
        this.f.setBackgroundDrawable(null);
        this.f.setMaxLines(1);
        this.f.setLines(1);
        this.f.setPadding(0, 0, 0, 0);
        this.f.setSingleLine(true);
        byte b = 5;
        byte b2 = 3;
        this.f.setGravity((sc6.a0 ? 5 : 3) | 48);
        this.f.setInputType(180224);
        this.f.setImeOptions(6);
        this.f.setHint(sc6.M0(2131752789, null));
        nrb.v(this.f, i, null);
        this.f.setCursorSize(gl.M(19.0f));
        this.f.setCursorWidth(1.5f);
        this.f.setOnEditorActionListener(new j(this, (byte) 8));
        this.f.addTextChangedListener(new b7(this, (byte) 13));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.e = frameLayout2;
        frameLayout2.addView(this.f, que.d(-1, -1.0f, 48, 21.0f, 15.0f, 21.0f, 15.0f));
        FrameLayout frameLayout3 = this.e;
        int i2 = pqb.d6;
        nrb.h(i2, getResourceProvider(), frameLayout3);
        View view = new View(context);
        this.h = view;
        nrb.h(pqb.d7, getResourceProvider(), view);
        FrameLayout frameLayout4 = this.e;
        View view2 = this.h;
        float f = 1.0f / gl.p;
        boolean z = sc6.a0;
        byte b3 = 21;
        frameLayout4.addView(view2, que.d(-1, f, 87, z ? 0 : 21, 0.0f, z ? 21 : 0, 0.0f));
        b6 b6Var = new b6(context, (byte) 6);
        this.n = b6Var;
        nrb.h(i2, getResourceProvider(), b6Var);
        TextView textView = new TextView(context);
        this.r = textView;
        textView.setText(sc6.M0(2131752784, null));
        this.r.setTextSize(1, 14.0f);
        TextView textView2 = this.r;
        int i3 = pqb.z6;
        nrb.X(textView2, i3, getResourceProvider());
        this.n.addView(this.r, que.e(-2, -2, 17));
        this.s = new ImageView(context);
        ug2 ug2Var = new ug2(getThemedColor(i3));
        this.s.setScaleType(ImageView.ScaleType.CENTER);
        this.s.setImageDrawable(ug2Var);
        this.b = ug2Var;
        this.n.addView(this.s, que.e(-2, -2, 17));
        this.s.setAlpha(0.0f);
        this.s.setTranslationY(gl.M(8.0f));
        cy9 cy9Var = new cy9(true);
        this.d = cy9Var;
        cy9Var.a = new wbd(this, b3);
        v41 v41Var = new v41(this, new og2(this, b2));
        this.w = v41Var;
        TL_account.TL_connectedBot tL_connectedBot = this.I;
        v41Var.i(tL_connectedBot == null ? null : tL_connectedBot.recipients);
        hcc hccVar = new hcc(this, new t82(this, b), new rg2(this, b2), null);
        this.c = hccVar;
        hccVar.u1();
        this.c.setSectionsDrawBackground(true);
        hcc hccVar2 = this.c;
        hccVar2.g3.r = false;
        frameLayout.addView(hccVar2, que.c(-1.0f, -1));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public final void d0() {
        TLRPC.User user;
        TL_account.TL_connectedBot tL_connectedBot;
        if (this.a.y.f) {
            return;
        }
        if (!Z()) {
            finishFragment();
            return;
        }
        if (this.w.k(this.c)) {
            TLRPC.User user2 = this.N;
            boolean z = user2 != null && ((tL_connectedBot = this.I) == null || tL_connectedBot.bot_id != user2.id);
            ArrayList arrayList = new ArrayList();
            TL_account.TL_connectedBot tL_connectedBot2 = this.I;
            if (tL_connectedBot2 != null && ((user = this.N) == null || tL_connectedBot2.bot_id != user.id)) {
                TL_account.updateConnectedBot updateconnectedbot = new TL_account.updateConnectedBot();
                updateconnectedbot.deleted = true;
                updateconnectedbot.bot = getMessagesController().o1(this.I.bot_id);
                updateconnectedbot.recipients = new TL_account.TL_inputBusinessBotRecipients();
                arrayList.add(updateconnectedbot);
            }
            if (this.N != null) {
                TL_account.updateConnectedBot updateconnectedbot2 = new TL_account.updateConnectedBot();
                updateconnectedbot2.deleted = false;
                updateconnectedbot2.rights = this.K;
                updateconnectedbot2.bot = getMessagesController().q1(this.N);
                updateconnectedbot2.recipients = this.w.b();
                arrayList.add(updateconnectedbot2);
                TL_account.TL_connectedBot tL_connectedBot3 = this.I;
                if (tL_connectedBot3 != null) {
                    tL_connectedBot3.bot_id = this.N.id;
                    tL_connectedBot3.recipients = this.w.c();
                    this.I.rights = this.K;
                }
            }
            if (arrayList.isEmpty()) {
                finishFragment();
                return;
            }
            int[] iArr = {0};
            for (int i = 0; i < arrayList.size(); i++) {
                getConnectionsManager().sendRequest((TLObject) arrayList.get(i), new pg2(this, iArr, arrayList, z, user2));
            }
        }
    }

    public final void e0() {
        boolean z = this.x;
        boolean e = this.d.e();
        boolean z2 = true;
        LongSparseArray longSparseArray = this.O;
        if (z != (e || this.y || longSparseArray.size() > 0)) {
            if (!this.d.e() && !this.y && longSparseArray.size() <= 0) {
                z2 = false;
            }
            this.x = z2;
            ViewPropertyAnimator duration = this.r.animate().alpha(z2 ? 0.0f : 1.0f).translationY(z2 ? -gl.M(8.0f) : 0.0f).setDuration(320L);
            t43 t43Var = t43.h;
            duration.setInterpolator(t43Var).start();
            this.s.animate().alpha(z2 ? 1.0f : 0.0f).translationY(z2 ? 0.0f : gl.M(8.0f)).setDuration(320L).setInterpolator(t43Var).start();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final l99 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        byte b = 0;
        if (Z()) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = sc6.M0(2131743482, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = sc6.M0(2131752759, null);
                alertDialog$Builder.j(sc6.M0(2131754201, null), new rg2(this, b));
                alertDialog$Builder.g(sc6.M0(2131747299, null), new rg2(this, (byte) 1));
                showDialog(hdVar);
                return false;
            }
        } else {
            if (this.N != null || Z() || (this.d.d.isEmpty() && this.d.e.isEmpty())) {
                return super.onBackPressed(z);
            }
            if (z) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                String M02 = sc6.M0(2131752785, null);
                hd hdVar2 = alertDialog$Builder2.a;
                hdVar2.S = M02;
                hdVar2.U = sc6.M0(2131752786, null);
                alertDialog$Builder2.j(sc6.M0(2131752787, null), new rg2(this, (byte) 2));
                alertDialog$Builder2.g(sc6.M0(2131752562, null), null);
                showDialog(hdVar2);
            }
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        if (!this.T && !this.U) {
            this.T = true;
            z31.a(this.currentAccount).c(new cf2(this, (byte) 24));
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            ug2 ug2Var = this.b;
            if (ug2Var != null) {
                ug2Var.b(getThemedColor(pqb.z6));
                ImageView imageView = this.s;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
        try {
            super.onThemeColorsChanged();
        } catch (Exception e2) {
            yc4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
