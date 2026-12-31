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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class vg2 extends e {
    public static final int Y = -2;
    public static final int Z = -3;
    public static final int a0 = -4;
    public static final int b0 = -5;
    public static final int c0 = -6;
    public static final int d0 = -7;
    public static final int e0 = -8;
    public static final int f0 = -9;
    public static final int g0 = -10;
    public static final int h0 = -11;
    public static final int i0 = -12;
    public static final int j0 = -13;
    public static final int k0 = -14;
    public static final int l0 = -15;
    public static final int m0 = -16;
    public static final int n0 = -17;
    public static final int o0 = -18;
    public static final int p0 = -19;
    public static final int q0 = -20;
    public static final int r0 = -21;
    public String H;
    public int I;
    public final og2 J;
    public aed K;
    public hub L;
    public boolean M;
    public knb N;
    public boolean O;
    public boolean P;
    public s8d Q;
    public final LongSparseArray R;
    public int S;
    public boolean T;
    public boolean U;
    public boolean V;
    public boolean W;
    public boolean X;
    public soa a;
    public ug2 b;
    public pgf c;
    public sz9 d;
    public FrameLayout e;
    public EditTextBoldCursor f;
    public View h;
    public c6 n;
    public TextView r;
    public ImageView s;
    public z51 w;
    public boolean x;
    public boolean y;

    public vg2() {
        super(null);
        this.I = 0;
        this.J = new og2(this, (byte) 4);
        knb knbVar = new knb();
        knbVar.reply = true;
        knbVar.read_messages = true;
        knbVar.delete_sent_messages = true;
        knbVar.delete_received_messages = true;
        this.N = knbVar;
        this.Q = null;
        this.R = new LongSparseArray();
        this.S = -4;
        this.T = true;
        this.U = false;
        this.V = false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(rf6.M0(2131752726, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new tg2(this, (byte) 0));
        this.a = this.simpleActionBar.D(1, rf6.M0(2131745475, null), null, null);
        f0(false);
        FrameLayout frameLayout = new FrameLayout(context);
        new LinearLayout(getParentActivity()).setOrientation(0);
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(getParentActivity());
        this.f = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 17.0f);
        bwe.D(this.f, ave.B6, null);
        EditTextBoldCursor editTextBoldCursor2 = this.f;
        int i = ave.A6;
        bwe.X(editTextBoldCursor2, i, null);
        this.f.setBackgroundDrawable(null);
        this.f.setMaxLines(1);
        this.f.setLines(1);
        this.f.setPadding(0, 0, 0, 0);
        this.f.setSingleLine(true);
        byte b = 5;
        byte b2 = 3;
        this.f.setGravity((rf6.a0 ? 5 : 3) | 48);
        this.f.setInputType(180224);
        this.f.setImeOptions(6);
        this.f.setHint(rf6.M0(2131752759, null));
        bwe.v(this.f, i, null);
        this.f.setCursorSize(pm.M(19.0f));
        this.f.setCursorWidth(1.5f);
        this.f.setOnEditorActionListener(new u6(this, (byte) 9));
        this.f.addTextChangedListener(new u(this, (byte) 17));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.e = frameLayout2;
        frameLayout2.addView(this.f, g2i.d(-1, -1.0f, 48, 21.0f, 15.0f, 21.0f, 15.0f));
        FrameLayout frameLayout3 = this.e;
        int i2 = ave.X5;
        bwe.h(i2, getResourceProvider(), frameLayout3);
        View view = new View(context);
        this.h = view;
        bwe.h(ave.X6, getResourceProvider(), view);
        FrameLayout frameLayout4 = this.e;
        View view2 = this.h;
        float f = 1.0f / pm.p;
        boolean z = rf6.a0;
        frameLayout4.addView(view2, g2i.d(-1, f, 87, z ? 0 : 21, 0.0f, z ? 21 : 0, 0.0f));
        c6 c6Var = new c6(context, (byte) 8);
        this.n = c6Var;
        bwe.h(i2, getResourceProvider(), c6Var);
        TextView textView = new TextView(context);
        this.r = textView;
        textView.setText(rf6.M0(2131752754, null));
        this.r.setTextSize(1, 14.0f);
        TextView textView2 = this.r;
        int i3 = ave.t6;
        bwe.X(textView2, i3, getResourceProvider());
        this.n.addView(this.r, g2i.e(-2, -2, 17));
        this.s = new ImageView(context);
        ug2 ug2Var = new ug2(getThemedColor(i3));
        this.s.setScaleType(ImageView.ScaleType.CENTER);
        this.s.setImageDrawable(ug2Var);
        this.b = ug2Var;
        this.n.addView(this.s, g2i.e(-2, -2, 17));
        this.s.setAlpha(0.0f);
        this.s.setTranslationY(pm.M(8.0f));
        sz9 sz9Var = new sz9(true);
        this.d = sz9Var;
        sz9Var.a = new tm6(this, (byte) 21);
        z51 z51Var = new z51(this, new og2(this, b2));
        this.w = z51Var;
        hub hubVar = this.L;
        z51Var.i(hubVar == null ? null : hubVar.recipients);
        pgf pgfVar = new pgf(this, new z82(this, b), new rg2(this, (byte) 3), null);
        this.c = pgfVar;
        pgfVar.z1();
        this.c.setSectionsDrawBackground(true);
        pgf pgfVar2 = this.c;
        pgfVar2.j3.r = false;
        frameLayout.addView(pgfVar2, g2i.c(-1.0f, -1));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public final void e0(int i, boolean z, final Runnable runnable) {
        final byte b = 1;
        final byte b2 = 0;
        if (!this.O && i == k0 && z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M0 = rf6.M0(2131752730, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = pm.X2(rf6.a0(null, null, 2131752731, iif.p(this.Q)));
            alertDialog$Builder.g(rf6.M0(2131752532, null), null);
            alertDialog$Builder.j(rf6.M0(2131754237, null), new te(this) { // from class: sg2
                public final /* synthetic */ vg2 b;

                {
                    this.b = this;
                }

                @Override // te
                public final void q(bf bfVar2, int i2) {
                    byte b3 = b2;
                    Runnable runnable2 = runnable;
                    vg2 vg2Var = this.b;
                    switch (b3) {
                        case 0:
                            vg2Var.O = true;
                            runnable2.run();
                            break;
                        default:
                            vg2Var.P = true;
                            runnable2.run();
                            break;
                    }
                }
            });
            alertDialog$Builder.c(-1);
            alertDialog$Builder.o();
            return;
        }
        if (this.P || !z || (i != n0 && i != o0 && i != p0 && i != q0)) {
            runnable.run();
            return;
        }
        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        String M02 = rf6.M0(2131752730, null);
        bf bfVar2 = alertDialog$Builder2.a;
        bfVar2.V = M02;
        bfVar2.X = pm.X2(rf6.a0(null, null, 2131752744, iif.p(this.Q)));
        alertDialog$Builder2.g(rf6.M0(2131752532, null), null);
        alertDialog$Builder2.j(rf6.M0(2131754237, null), new te(this) { // from class: sg2
            public final /* synthetic */ vg2 b;

            {
                this.b = this;
            }

            @Override // te
            public final void q(bf bfVar22, int i2) {
                byte b3 = b;
                Runnable runnable2 = runnable;
                vg2 vg2Var = this.b;
                switch (b3) {
                    case 0:
                        vg2Var.O = true;
                        runnable2.run();
                        break;
                    default:
                        vg2Var.P = true;
                        runnable2.run();
                        break;
                }
            }
        });
        alertDialog$Builder2.c(-1);
        alertDialog$Builder2.o();
    }

    public final void f0(boolean z) {
        if (this.a == null) {
            return;
        }
        this.a.a(i0(), z);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final rb9 getListViewForSimpleGlass() {
        return this.c;
    }

    public final boolean i0() {
        z51 z51Var;
        if (this.X) {
            s8d s8dVar = this.Q;
            boolean z = s8dVar != null;
            hub hubVar = this.L;
            if (z == (hubVar != null)) {
                if ((s8dVar == null ? 0L : s8dVar.id) != (hubVar != null ? hubVar.bot_id : 0L) || (s8dVar != null && (!this.N.equals(hubVar.rights) || ((z51Var = this.w) != null && z51Var.g())))) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final /* synthetic */ void j0(TLObject tLObject) {
        gg7.w1(this.currentAccount).d4((g8d) tLObject, false);
    }

    public final void k0(jxb jxbVar, TLObject tLObject, int[] iArr, ArrayList arrayList, boolean z, s8d s8dVar) {
        e T;
        if (jxbVar != null) {
            this.a.b(false);
            j41.c0(jxbVar);
            return;
        }
        if (loa.d(flb.a, tLObject)) {
            this.a.b(false);
            loa.v(null, 2131743292, j41.b0(this), null);
            return;
        }
        if (tLObject instanceof g8d) {
            Utilities.d.b(new sa2(this, tLObject, (byte) 18));
        }
        int i = iArr[0] + 1;
        iArr[0] = i;
        if (i == arrayList.size()) {
            e51.a(this.currentAccount).b();
            gg7 messagesController = getMessagesController();
            messagesController.n1.clear();
            messagesController.u1.clear();
            finishFragment();
            if (!z || s8dVar == null) {
                if (s8dVar == null || (T = LaunchActivity.T()) == null) {
                    return;
                }
                j41.b0(T).Q(R.raw.contact_check, 36, rf6.a0(null, null, 2131752727, iif.r(s8dVar))).j();
                return;
            }
            e T2 = LaunchActivity.T();
            if (T2 != null) {
                j41.b0(T2).Q(R.raw.contact_check, 36, rf6.a0(null, null, 2131752760, iif.r(s8dVar))).j();
            }
        }
    }

    public final void l0(aff affVar, final View view) {
        if (!affVar.g || this.w.h(affVar)) {
            return;
        }
        int i = affVar.d;
        final byte b = 1;
        if (i == -1) {
            z51 z51Var = this.w;
            this.M = true;
            z51Var.h = true;
            this.c.j3.O(true);
            f0(true);
            return;
        }
        final byte b2 = 0;
        if (i == Y) {
            z51 z51Var2 = this.w;
            this.M = false;
            z51Var2.h = false;
            this.c.j3.O(true);
            f0(true);
            return;
        }
        if (i == Z) {
            this.Q = null;
            this.c.j3.O(true);
            f0(true);
            return;
        }
        if (affVar.a == 13) {
            s8d s8dVar = (s8d) this.R.get(affVar.y);
            if (s8dVar != null) {
                if (s8dVar.bot_business) {
                    this.Q = s8dVar;
                    pm.x1(this.f);
                    this.c.j3.O(true);
                    f0(true);
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
                String M0 = rf6.M0(2131752752, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                bfVar.X = pm.X2(rf6.M0(2131752753, null));
                alertDialog$Builder.j(rf6.M0(2131747363, null), null);
                showDialog(bfVar);
                return;
            }
            return;
        }
        if (i == a0) {
            boolean z = !this.T;
            this.T = z;
            ((ure) view).setChecked(z);
            this.c.j3.O(true);
            return;
        }
        if (i == b0) {
            int i2 = -this.S;
            this.S = i2;
            pm.F3(i2, view, null);
            return;
        }
        if (i == c0) {
            knb knbVar = this.N;
            boolean z2 = !knbVar.reply;
            knbVar.reply = z2;
            ((bh2) view).c(z2, true);
            this.c.j3.O(true);
            f0(true);
            return;
        }
        if (i == d0) {
            knb knbVar2 = this.N;
            boolean z3 = !knbVar2.read_messages;
            knbVar2.read_messages = z3;
            ((bh2) view).c(z3, true);
            this.c.j3.O(true);
            f0(true);
            return;
        }
        if (i == e0) {
            knb knbVar3 = this.N;
            boolean z4 = !knbVar3.delete_sent_messages;
            knbVar3.delete_sent_messages = z4;
            ((bh2) view).c(z4, true);
            this.c.j3.O(true);
            f0(true);
            return;
        }
        if (i == f0) {
            knb knbVar4 = this.N;
            boolean z5 = !knbVar4.delete_received_messages;
            knbVar4.delete_received_messages = z5;
            ((bh2) view).c(z5, true);
            this.c.j3.O(true);
            f0(true);
            return;
        }
        if (i == g0) {
            boolean z6 = !this.U;
            this.U = z6;
            ((ure) view).setChecked(z6);
            this.c.j3.O(true);
            return;
        }
        if (i == h0) {
            knb knbVar5 = this.N;
            boolean z7 = !knbVar5.edit_name;
            knbVar5.edit_name = z7;
            ((bh2) view).c(z7, true);
            this.c.j3.O(true);
            f0(true);
            return;
        }
        if (i == i0) {
            knb knbVar6 = this.N;
            boolean z8 = !knbVar6.edit_bio;
            knbVar6.edit_bio = z8;
            ((bh2) view).c(z8, true);
            this.c.j3.O(true);
            f0(true);
            return;
        }
        if (i == j0) {
            knb knbVar7 = this.N;
            boolean z9 = !knbVar7.edit_profile_photo;
            knbVar7.edit_profile_photo = z9;
            ((bh2) view).c(z9, true);
            this.c.j3.O(true);
            f0(true);
            return;
        }
        if (i == k0) {
            final byte b3 = 5;
            e0(i, !this.N.edit_username, new Runnable(this) { // from class: ng2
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
                            knb knbVar8 = vg2Var.N;
                            boolean z10 = !knbVar8.view_gifts;
                            knbVar8.view_gifts = z10;
                            ((bh2) view2).c(z10, true);
                            vg2Var.c.j3.O(true);
                            vg2Var.f0(true);
                            break;
                        case 1:
                            knb knbVar9 = vg2Var.N;
                            boolean z11 = !knbVar9.sell_gifts;
                            knbVar9.sell_gifts = z11;
                            ((bh2) view2).c(z11, true);
                            vg2Var.c.j3.O(true);
                            vg2Var.f0(true);
                            break;
                        case 2:
                            knb knbVar10 = vg2Var.N;
                            boolean z12 = !knbVar10.change_gift_settings;
                            knbVar10.change_gift_settings = z12;
                            ((bh2) view2).c(z12, true);
                            vg2Var.c.j3.O(true);
                            vg2Var.f0(true);
                            break;
                        case 3:
                            knb knbVar11 = vg2Var.N;
                            boolean z13 = !knbVar11.transfer_and_upgrade_gifts;
                            knbVar11.transfer_and_upgrade_gifts = z13;
                            ((bh2) view2).c(z13, true);
                            vg2Var.c.j3.O(true);
                            vg2Var.f0(true);
                            break;
                        case 4:
                            knb knbVar12 = vg2Var.N;
                            boolean z14 = !knbVar12.transfer_stars;
                            knbVar12.transfer_stars = z14;
                            ((bh2) view2).c(z14, true);
                            vg2Var.c.j3.O(true);
                            vg2Var.f0(true);
                            break;
                        default:
                            knb knbVar13 = vg2Var.N;
                            boolean z15 = !knbVar13.edit_username;
                            knbVar13.edit_username = z15;
                            ((bh2) view2).c(z15, true);
                            vg2Var.c.j3.O(true);
                            vg2Var.f0(true);
                            break;
                    }
                }
            });
            return;
        }
        if (i == l0) {
            boolean z10 = !this.V;
            this.V = z10;
            ((ure) view).setChecked(z10);
            this.c.j3.O(true);
            return;
        }
        if (i == m0) {
            e0(i, !this.N.view_gifts, new Runnable(this) { // from class: ng2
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
                            knb knbVar8 = vg2Var.N;
                            boolean z102 = !knbVar8.view_gifts;
                            knbVar8.view_gifts = z102;
                            ((bh2) view2).c(z102, true);
                            vg2Var.c.j3.O(true);
                            vg2Var.f0(true);
                            break;
                        case 1:
                            knb knbVar9 = vg2Var.N;
                            boolean z11 = !knbVar9.sell_gifts;
                            knbVar9.sell_gifts = z11;
                            ((bh2) view2).c(z11, true);
                            vg2Var.c.j3.O(true);
                            vg2Var.f0(true);
                            break;
                        case 2:
                            knb knbVar10 = vg2Var.N;
                            boolean z12 = !knbVar10.change_gift_settings;
                            knbVar10.change_gift_settings = z12;
                            ((bh2) view2).c(z12, true);
                            vg2Var.c.j3.O(true);
                            vg2Var.f0(true);
                            break;
                        case 3:
                            knb knbVar11 = vg2Var.N;
                            boolean z13 = !knbVar11.transfer_and_upgrade_gifts;
                            knbVar11.transfer_and_upgrade_gifts = z13;
                            ((bh2) view2).c(z13, true);
                            vg2Var.c.j3.O(true);
                            vg2Var.f0(true);
                            break;
                        case 4:
                            knb knbVar12 = vg2Var.N;
                            boolean z14 = !knbVar12.transfer_stars;
                            knbVar12.transfer_stars = z14;
                            ((bh2) view2).c(z14, true);
                            vg2Var.c.j3.O(true);
                            vg2Var.f0(true);
                            break;
                        default:
                            knb knbVar13 = vg2Var.N;
                            boolean z15 = !knbVar13.edit_username;
                            knbVar13.edit_username = z15;
                            ((bh2) view2).c(z15, true);
                            vg2Var.c.j3.O(true);
                            vg2Var.f0(true);
                            break;
                    }
                }
            });
            return;
        }
        if (i == n0) {
            e0(i, !this.N.sell_gifts, new Runnable(this) { // from class: ng2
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
                            knb knbVar8 = vg2Var.N;
                            boolean z102 = !knbVar8.view_gifts;
                            knbVar8.view_gifts = z102;
                            ((bh2) view2).c(z102, true);
                            vg2Var.c.j3.O(true);
                            vg2Var.f0(true);
                            break;
                        case 1:
                            knb knbVar9 = vg2Var.N;
                            boolean z11 = !knbVar9.sell_gifts;
                            knbVar9.sell_gifts = z11;
                            ((bh2) view2).c(z11, true);
                            vg2Var.c.j3.O(true);
                            vg2Var.f0(true);
                            break;
                        case 2:
                            knb knbVar10 = vg2Var.N;
                            boolean z12 = !knbVar10.change_gift_settings;
                            knbVar10.change_gift_settings = z12;
                            ((bh2) view2).c(z12, true);
                            vg2Var.c.j3.O(true);
                            vg2Var.f0(true);
                            break;
                        case 3:
                            knb knbVar11 = vg2Var.N;
                            boolean z13 = !knbVar11.transfer_and_upgrade_gifts;
                            knbVar11.transfer_and_upgrade_gifts = z13;
                            ((bh2) view2).c(z13, true);
                            vg2Var.c.j3.O(true);
                            vg2Var.f0(true);
                            break;
                        case 4:
                            knb knbVar12 = vg2Var.N;
                            boolean z14 = !knbVar12.transfer_stars;
                            knbVar12.transfer_stars = z14;
                            ((bh2) view2).c(z14, true);
                            vg2Var.c.j3.O(true);
                            vg2Var.f0(true);
                            break;
                        default:
                            knb knbVar13 = vg2Var.N;
                            boolean z15 = !knbVar13.edit_username;
                            knbVar13.edit_username = z15;
                            ((bh2) view2).c(z15, true);
                            vg2Var.c.j3.O(true);
                            vg2Var.f0(true);
                            break;
                    }
                }
            });
            return;
        }
        if (i == o0) {
            final byte b4 = 2;
            e0(i, !this.N.change_gift_settings, new Runnable(this) { // from class: ng2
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
                            knb knbVar8 = vg2Var.N;
                            boolean z102 = !knbVar8.view_gifts;
                            knbVar8.view_gifts = z102;
                            ((bh2) view2).c(z102, true);
                            vg2Var.c.j3.O(true);
                            vg2Var.f0(true);
                            break;
                        case 1:
                            knb knbVar9 = vg2Var.N;
                            boolean z11 = !knbVar9.sell_gifts;
                            knbVar9.sell_gifts = z11;
                            ((bh2) view2).c(z11, true);
                            vg2Var.c.j3.O(true);
                            vg2Var.f0(true);
                            break;
                        case 2:
                            knb knbVar10 = vg2Var.N;
                            boolean z12 = !knbVar10.change_gift_settings;
                            knbVar10.change_gift_settings = z12;
                            ((bh2) view2).c(z12, true);
                            vg2Var.c.j3.O(true);
                            vg2Var.f0(true);
                            break;
                        case 3:
                            knb knbVar11 = vg2Var.N;
                            boolean z13 = !knbVar11.transfer_and_upgrade_gifts;
                            knbVar11.transfer_and_upgrade_gifts = z13;
                            ((bh2) view2).c(z13, true);
                            vg2Var.c.j3.O(true);
                            vg2Var.f0(true);
                            break;
                        case 4:
                            knb knbVar12 = vg2Var.N;
                            boolean z14 = !knbVar12.transfer_stars;
                            knbVar12.transfer_stars = z14;
                            ((bh2) view2).c(z14, true);
                            vg2Var.c.j3.O(true);
                            vg2Var.f0(true);
                            break;
                        default:
                            knb knbVar13 = vg2Var.N;
                            boolean z15 = !knbVar13.edit_username;
                            knbVar13.edit_username = z15;
                            ((bh2) view2).c(z15, true);
                            vg2Var.c.j3.O(true);
                            vg2Var.f0(true);
                            break;
                    }
                }
            });
            return;
        }
        if (i == p0) {
            final byte b5 = 3;
            e0(i, !this.N.transfer_and_upgrade_gifts, new Runnable(this) { // from class: ng2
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
                            knb knbVar8 = vg2Var.N;
                            boolean z102 = !knbVar8.view_gifts;
                            knbVar8.view_gifts = z102;
                            ((bh2) view2).c(z102, true);
                            vg2Var.c.j3.O(true);
                            vg2Var.f0(true);
                            break;
                        case 1:
                            knb knbVar9 = vg2Var.N;
                            boolean z11 = !knbVar9.sell_gifts;
                            knbVar9.sell_gifts = z11;
                            ((bh2) view2).c(z11, true);
                            vg2Var.c.j3.O(true);
                            vg2Var.f0(true);
                            break;
                        case 2:
                            knb knbVar10 = vg2Var.N;
                            boolean z12 = !knbVar10.change_gift_settings;
                            knbVar10.change_gift_settings = z12;
                            ((bh2) view2).c(z12, true);
                            vg2Var.c.j3.O(true);
                            vg2Var.f0(true);
                            break;
                        case 3:
                            knb knbVar11 = vg2Var.N;
                            boolean z13 = !knbVar11.transfer_and_upgrade_gifts;
                            knbVar11.transfer_and_upgrade_gifts = z13;
                            ((bh2) view2).c(z13, true);
                            vg2Var.c.j3.O(true);
                            vg2Var.f0(true);
                            break;
                        case 4:
                            knb knbVar12 = vg2Var.N;
                            boolean z14 = !knbVar12.transfer_stars;
                            knbVar12.transfer_stars = z14;
                            ((bh2) view2).c(z14, true);
                            vg2Var.c.j3.O(true);
                            vg2Var.f0(true);
                            break;
                        default:
                            knb knbVar13 = vg2Var.N;
                            boolean z15 = !knbVar13.edit_username;
                            knbVar13.edit_username = z15;
                            ((bh2) view2).c(z15, true);
                            vg2Var.c.j3.O(true);
                            vg2Var.f0(true);
                            break;
                    }
                }
            });
        } else if (i == q0) {
            final byte b6 = 4;
            e0(i, !this.N.transfer_stars, new Runnable(this) { // from class: ng2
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
                            knb knbVar8 = vg2Var.N;
                            boolean z102 = !knbVar8.view_gifts;
                            knbVar8.view_gifts = z102;
                            ((bh2) view2).c(z102, true);
                            vg2Var.c.j3.O(true);
                            vg2Var.f0(true);
                            break;
                        case 1:
                            knb knbVar9 = vg2Var.N;
                            boolean z11 = !knbVar9.sell_gifts;
                            knbVar9.sell_gifts = z11;
                            ((bh2) view2).c(z11, true);
                            vg2Var.c.j3.O(true);
                            vg2Var.f0(true);
                            break;
                        case 2:
                            knb knbVar10 = vg2Var.N;
                            boolean z12 = !knbVar10.change_gift_settings;
                            knbVar10.change_gift_settings = z12;
                            ((bh2) view2).c(z12, true);
                            vg2Var.c.j3.O(true);
                            vg2Var.f0(true);
                            break;
                        case 3:
                            knb knbVar11 = vg2Var.N;
                            boolean z13 = !knbVar11.transfer_and_upgrade_gifts;
                            knbVar11.transfer_and_upgrade_gifts = z13;
                            ((bh2) view2).c(z13, true);
                            vg2Var.c.j3.O(true);
                            vg2Var.f0(true);
                            break;
                        case 4:
                            knb knbVar12 = vg2Var.N;
                            boolean z14 = !knbVar12.transfer_stars;
                            knbVar12.transfer_stars = z14;
                            ((bh2) view2).c(z14, true);
                            vg2Var.c.j3.O(true);
                            vg2Var.f0(true);
                            break;
                        default:
                            knb knbVar13 = vg2Var.N;
                            boolean z15 = !knbVar13.edit_username;
                            knbVar13.edit_username = z15;
                            ((bh2) view2).c(z15, true);
                            vg2Var.c.j3.O(true);
                            vg2Var.f0(true);
                            break;
                    }
                }
            });
        } else if (i == r0) {
            e0(i, !this.N.manage_stories, new og2(this, b2));
        }
    }

    public final void m0() {
        s8d s8dVar;
        hub hubVar;
        if (this.a.y.f) {
            return;
        }
        if (!i0()) {
            finishFragment();
            return;
        }
        if (this.w.k(this.c)) {
            s8d s8dVar2 = this.Q;
            boolean z = s8dVar2 != null && ((hubVar = this.L) == null || hubVar.bot_id != s8dVar2.id);
            ArrayList arrayList = new ArrayList();
            hub hubVar2 = this.L;
            if (hubVar2 != null && ((s8dVar = this.Q) == null || hubVar2.bot_id != s8dVar.id)) {
                czd czdVar = new czd();
                czdVar.deleted = true;
                czdVar.bot = getMessagesController().s1(this.L.bot_id);
                czdVar.recipients = new xzb();
                arrayList.add(czdVar);
            }
            if (this.Q != null) {
                czd czdVar2 = new czd();
                czdVar2.deleted = false;
                czdVar2.rights = this.N;
                czdVar2.bot = getMessagesController().u1(this.Q);
                czdVar2.recipients = this.w.b();
                arrayList.add(czdVar2);
                hub hubVar3 = this.L;
                if (hubVar3 != null) {
                    hubVar3.bot_id = this.Q.id;
                    hubVar3.recipients = this.w.c();
                    this.L.rights = this.N;
                }
            }
            if (arrayList.isEmpty()) {
                finishFragment();
                return;
            }
            int[] iArr = {0};
            for (int i = 0; i < arrayList.size(); i++) {
                getConnectionsManager().sendRequest((TLMethod) arrayList.get(i), new pg2((Object) this, (Object) iArr, (Object) arrayList, z, (Object) s8dVar2, (byte) 0));
            }
        }
    }

    public final void n0() {
        boolean z = this.x;
        boolean e = this.d.e();
        boolean z2 = true;
        LongSparseArray longSparseArray = this.R;
        if (z != (e || this.y || longSparseArray.size() > 0)) {
            if (!this.d.e() && !this.y && longSparseArray.size() <= 0) {
                z2 = false;
            }
            this.x = z2;
            ViewPropertyAnimator duration = this.r.animate().alpha(z2 ? 0.0f : 1.0f).translationY(z2 ? -pm.M(8.0f) : 0.0f).setDuration(320L);
            t43 t43Var = t43.h;
            duration.setInterpolator(t43Var).start();
            this.s.animate().alpha(z2 ? 1.0f : 0.0f).translationY(z2 ? 0.0f : pm.M(8.0f)).setDuration(320L).setInterpolator(t43Var).start();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (i0()) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = rf6.M0(2131743248, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                bfVar.X = rf6.M0(2131752729, null);
                alertDialog$Builder.j(rf6.M0(2131754169, null), new rg2(this, (byte) 0));
                alertDialog$Builder.g(rf6.M0(2131747112, null), new rg2(this, (byte) 1));
                showDialog(bfVar);
                return false;
            }
        } else {
            if (this.Q != null || i0() || (this.d.d.isEmpty() && this.d.e.isEmpty())) {
                return super.onBackPressed(z);
            }
            if (z) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                String M02 = rf6.M0(2131752755, null);
                bf bfVar2 = alertDialog$Builder2.a;
                bfVar2.V = M02;
                bfVar2.X = rf6.M0(2131752756, null);
                alertDialog$Builder2.j(rf6.M0(2131752757, null), new rg2(this, (byte) 2));
                alertDialog$Builder2.g(rf6.M0(2131752532, null), null);
                showDialog(bfVar2);
            }
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        if (!this.W && !this.X) {
            this.W = true;
            e51.a(this.currentAccount).c(new af2(this, (byte) 24));
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            ug2 ug2Var = this.b;
            if (ug2Var != null) {
                ug2Var.b(getThemedColor(ave.t6));
                ImageView imageView = this.s;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
        try {
            super.onThemeColorsChanged();
        } catch (Exception e2) {
            qe4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
