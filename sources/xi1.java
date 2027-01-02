// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Vibrator;
import android.text.InputFilter;
import android.text.TextUtils;
import android.util.Property;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class xi1 extends e implements fq7, ip5 {
    public int A0;
    public TLRPC.FileLocation H;
    public String I;
    public LinearLayout J;
    public bh5 K;
    public EditTextBoldCursor L;
    public boolean M;
    public n39 N;
    public t1 O;
    public LinearLayout P;
    public LinearLayout Q;
    public LinearLayout R;
    public LinearLayout S;
    public s66 T;
    public s39 U;
    public s39 V;
    public mse W;
    public mse X;
    public qf1 Y;
    public bh5 Z;
    public vja a;
    public int a0;
    public by9 b;
    public String b0;
    public vi1 c;
    public k11 c0;
    public uba d;
    public boolean d0;
    public id0 e;
    public boolean e0;
    public c91 f;
    public boolean f0;
    public cvb g0;
    public ti1 h;
    public boolean h0;
    public mse i0;
    public final ArrayList j0;
    public dc6 k0;
    public final int l0;
    public final long m0;
    public AnimatorSet n;
    public boolean n0;
    public final Boolean o0;
    public qzb p0;
    public qzb q0;
    public ui1 r;
    public hbd r0;
    public final md0 s;
    public String s0;
    public double t0;
    public boolean u0;
    public boolean v0;
    public final jp5 w;
    public Integer w0;
    public EditTextBoldCursor x;
    public qjf x0;
    public TLRPC.FileLocation y;
    public bf y0;
    public final oi1 z0;

    public xi1(Bundle bundle) {
        super(bundle);
        this.j0 = new ArrayList();
        this.n0 = true;
        this.z0 = new oi1(this, (byte) 4);
        byte b = 0;
        int i = bundle.getInt("step", 0);
        this.l0 = i;
        if (bundle.containsKey("forcePublic")) {
            this.o0 = Boolean.valueOf(bundle.getBoolean("forcePublic", false));
        }
        if (i == 0) {
            this.s = new md0((ave) null);
            this.w = new jp5(1, true, true);
            d2e d2eVar = new d2e();
            d2eVar.username = "1";
            d2eVar.channel = new jyb();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(d2eVar, new pi1(this, (byte) 2));
            return;
        }
        if (i == 1) {
            boolean z = bundle.getBoolean("canCreatePublic", true);
            this.n0 = z;
            this.e0 = !z;
            if (!z && !this.h0) {
                this.h0 = true;
                u0();
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(new u2e(), new pi1(this, b));
            }
        }
        this.m0 = bundle.getLong("chat_id", 0L);
    }

    @Override // ip5
    public final boolean A() {
        return false;
    }

    @Override // ip5
    public final void M(float f) {
        ui1 ui1Var = this.r;
        if (ui1Var == null) {
            return;
        }
        ui1Var.setProgress(f);
    }

    @Override // ip5
    public final void N(qzb qzbVar, qzb qzbVar2, double d, String str, qnc qncVar, qnc qncVar2, boolean z, hbd hbdVar) {
        pm.h3(new ni1((e) this, qzbVar, qzbVar2, hbdVar, str, d, qncVar2, qncVar, (byte) 0));
    }

    @Override // ip5
    public final void V(boolean z, boolean z2) {
        ui1 ui1Var = this.r;
        if (ui1Var == null) {
            return;
        }
        ui1Var.setProgress(0.0f);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(eve.O7));
        hashSet.add(Integer.valueOf(eve.N7));
        hashSet.add(Integer.valueOf(eve.M7));
        hashSet.add(Integer.valueOf(eve.L7));
        hashSet.add(Integer.valueOf(eve.K7));
        hashSet.add(Integer.valueOf(eve.J7));
        hashSet.add(Integer.valueOf(eve.I7));
        hashSet.add(Integer.valueOf(eve.D7));
        hashSet.add(Integer.valueOf(eve.s6));
        hashSet.add(Integer.valueOf(eve.t6));
        hashSet.add(Integer.valueOf(eve.b7));
        hashSet.add(Integer.valueOf(eve.a7));
        hashSet.add(Integer.valueOf(eve.F6));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        vi1 vi1Var;
        final xi1 xi1Var = this;
        vi1 vi1Var2 = xi1Var.c;
        if (vi1Var2 != null) {
            vi1Var2.q();
        }
        char c = 1;
        char c2 = 1;
        char c3 = 1;
        char c4 = 1;
        char c5 = 1;
        char c6 = 1;
        xi1Var.setHasOwnBackground(true);
        xi1Var.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        xi1Var.simpleActionBar.setActionBarMenuOnItemClick(new u8(xi1Var, (byte) 23));
        sja sjaVar = xi1Var.simpleActionBar;
        int i = xi1Var.l0;
        xi1Var.a = sjaVar.D(1, md6.M0(i == 0 ? 2131751676 : xi1Var.x0 == null ? 2131747786 : 2131751277, null), null, null);
        t1 t1Var = new t1(context, (byte) 13);
        xi1Var.O = t1Var;
        t1Var.setOrientation(1);
        final byte b = 0;
        by9 by9Var = new by9(context, xi1Var.O, xi1Var.resourceProvider, false);
        xi1Var.b = by9Var;
        by9Var.setFillViewport(true);
        xi1Var.b.setDrawBackground(true);
        xi1Var.b.setOverScrollMode(0);
        xi1Var.b.addView(xi1Var.O, new FrameLayout.LayoutParams(-1, -2));
        byte b2 = 2;
        if (i == 0) {
            xi1Var.simpleActionBar.setTitle(md6.M0(2131747887, null));
            jz0 jz0Var = new jz0(xi1Var, context, c6 == true ? 1 : 0);
            jz0Var.setOnTouchListener(new s8((byte) 24));
            jz0Var.addView(xi1Var.b, f2i.g());
            xi1Var.fragmentView = jz0Var;
            FrameLayout frameLayout = new FrameLayout(context);
            xi1Var.O.addView(frameLayout, f2i.o(-1, -2));
            id0 id0Var = new id0(b2, context, xi1Var);
            xi1Var.e = id0Var;
            id0Var.setRoundRadius(pm.M(32.0f));
            md0 md0Var = xi1Var.s;
            md0Var.j(5L, null, null, null);
            xi1Var.e.setImageDrawable(md0Var);
            id0 id0Var2 = xi1Var.e;
            boolean z = md6.a0;
            frameLayout.addView(id0Var2, f2i.d(64, 64.0f, (z ? 5 : 3) | 48, z ? 0.0f : 16.0f, 12.0f, z ? 16.0f : 0.0f, 12.0f));
            Paint paint = new Paint(1);
            paint.setColor(1426063360);
            c91 c91Var = new c91((Object) xi1Var, context, (Object) paint, (byte) (c5 == true ? 1 : 0));
            xi1Var.f = c91Var;
            c91Var.setContentDescription(md6.M0(2131752136, null));
            c91 c91Var2 = xi1Var.f;
            boolean z2 = md6.a0;
            frameLayout.addView(c91Var2, f2i.d(64, 64.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 16.0f, 12.0f, z2 ? 16.0f : 0.0f, 12.0f));
            xi1Var.f.setOnClickListener(new ri1(xi1Var, c4 == true ? 1 : 0));
            xi1Var.N = new n39(R.raw.camera, pm.M(60.0f), pm.M(60.0f), false, null);
            ti1 ti1Var = new ti1(b, context, xi1Var);
            xi1Var.h = ti1Var;
            ti1Var.setScaleType(ImageView.ScaleType.CENTER);
            xi1Var.h.setAnimation(xi1Var.N);
            xi1Var.h.setEnabled(false);
            xi1Var.h.setClickable(false);
            xi1Var.h.setPadding(pm.M(0.0f), 0, 0, pm.M(1.0f));
            ti1 ti1Var2 = xi1Var.h;
            boolean z3 = md6.a0;
            frameLayout.addView(ti1Var2, f2i.d(64, 64.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 15.0f, 12.0f, z3 ? 15.0f : 0.0f, 12.0f));
            ui1 ui1Var = new ui1(xi1Var, context, b);
            xi1Var.r = ui1Var;
            ui1Var.setSize(pm.M(30.0f));
            xi1Var.r.setProgressColor(-1);
            xi1Var.r.setNoProgress(false);
            ui1 ui1Var2 = xi1Var.r;
            boolean z4 = md6.a0;
            frameLayout.addView(ui1Var2, f2i.d(64, 64.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 16.0f, 12.0f, z4 ? 16.0f : 0.0f, 12.0f));
            xi1Var.p0(false, false);
            vi1 vi1Var3 = new vi1(context, jz0Var, xi1Var, 0, false, null, (byte) 0);
            xi1Var = xi1Var;
            xi1Var.c = vi1Var3;
            vi1Var3.N = true;
            vi1Var3.setHint(md6.M0(2131751047, null));
            String str = xi1Var.I;
            if (str != null) {
                xi1Var.c.setText(str);
                xi1Var.I = null;
            }
            xi1Var.c.setFilters(new InputFilter[]{new InputFilter.LengthFilter(100)});
            xi1Var.c.getEditText().setSingleLine(true);
            xi1Var.c.getEditText().setImeOptions(5);
            xi1Var.c.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener(xi1Var) { // from class: si1
                public final /* synthetic */ xi1 b;

                {
                    this.b = xi1Var;
                }

                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                    byte b3 = b;
                    xi1 xi1Var2 = this.b;
                    switch (b3) {
                        case 0:
                            if (i2 == 5 && !TextUtils.isEmpty(xi1Var2.c.getEditText().getText())) {
                                xi1Var2.x.requestFocus();
                                break;
                            }
                            break;
                        default:
                            if (i2 == 6) {
                                xi1Var2.n0();
                                break;
                            }
                            break;
                    }
                    return true;
                }
            });
            xi1Var.c.getEditText().addTextChangedListener(new wi1(xi1Var, b));
            vi1 vi1Var4 = xi1Var.c;
            boolean z5 = md6.a0;
            frameLayout.addView(vi1Var4, f2i.d(-1, -2.0f, 16, z5 ? 5.0f : 96.0f, 0.0f, z5 ? 96.0f : 5.0f, 0.0f));
            xi1Var.O.addView(new uba(context, (s98) null), f2i.o(-1, -2));
            FrameLayout frameLayout2 = new FrameLayout(context);
            xi1Var.O.addView(frameLayout2, f2i.o(-1, -2));
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
            xi1Var.x = editTextBoldCursor;
            editTextBoldCursor.setTextSize(1, 16.0f);
            fwe.D(xi1Var.x, eve.B6, null);
            EditTextBoldCursor editTextBoldCursor2 = xi1Var.x;
            int i2 = eve.A6;
            fwe.X(editTextBoldCursor2, i2, null);
            xi1Var.x.setBackgroundDrawable(null);
            xi1Var.x.setPadding(0, 0, 0, pm.M(6.0f));
            xi1Var.x.setGravity(md6.a0 ? 5 : 3);
            xi1Var.x.setInputType(180225);
            xi1Var.x.setImeOptions(6);
            xi1Var.x.setFilters(new InputFilter[]{new InputFilter.LengthFilter(jq7.E1)});
            xi1Var.x.setHint(md6.M0(2131751382, null));
            fwe.v(xi1Var.x, i2, null);
            xi1Var.x.setCursorSize(pm.M(20.0f));
            xi1Var.x.setCursorWidth(1.5f);
            frameLayout2.addView(xi1Var.x, f2i.d(-1, -2.0f, 48, 21.0f, 15.0f, 21.0f, 9.0f));
            EditTextBoldCursor editTextBoldCursor3 = xi1Var.x;
            final char c7 = c3 == true ? 1 : 0;
            editTextBoldCursor3.setOnEditorActionListener(new TextView.OnEditorActionListener(xi1Var) { // from class: si1
                public final /* synthetic */ xi1 b;

                {
                    this.b = xi1Var;
                }

                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i22, KeyEvent keyEvent) {
                    byte b3 = c7;
                    xi1 xi1Var2 = this.b;
                    switch (b3) {
                        case 0:
                            if (i22 == 5 && !TextUtils.isEmpty(xi1Var2.c.getEditText().getText())) {
                                xi1Var2.x.requestFocus();
                                break;
                            }
                            break;
                        default:
                            if (i22 == 6) {
                                xi1Var2.n0();
                                break;
                            }
                            break;
                    }
                    return true;
                }
            });
            mse mseVar = new mse(context, xi1Var.resourceProvider);
            xi1Var.X = mseVar;
            mseVar.setText(md6.M0(2131751385, null));
            xi1Var.O.addView(xi1Var.X, f2i.o(-1, -2));
            vja vjaVar = xi1Var.a;
            if (vjaVar != null && i == 0 && (vi1Var = xi1Var.c) != null) {
                vjaVar.a(vi1Var.a.length() > 0, false);
            }
        } else if (i == 1) {
            FrameLayout frameLayout3 = new FrameLayout(context);
            frameLayout3.addView(xi1Var.b, f2i.g());
            xi1Var.fragmentView = frameLayout3;
            rd7 messagesController = xi1Var.getMessagesController();
            long j = xi1Var.m0;
            jlb O0 = messagesController.O0(Long.valueOf(j));
            boolean z6 = O0 != null && (!lc2.T(O0) || lc2.n0(O0));
            xi1Var.M = z6;
            xi1Var.simpleActionBar.setTitle(md6.M0(z6 ? 2131749042 : 2131752222, null));
            bh5 bh5Var = new bh5(context, 23);
            xi1Var.K = bh5Var;
            bh5Var.setHeight(46);
            xi1Var.K.setText(md6.M0(xi1Var.M ? 2131749033 : 2131752200, null));
            xi1Var.O.addView(xi1Var.K);
            LinearLayout linearLayout = new LinearLayout(context);
            xi1Var.J = linearLayout;
            linearLayout.setOrientation(1);
            xi1Var.O.addView(xi1Var.J, f2i.o(-1, -2));
            xi1Var.U = new s39(context, false);
            Boolean bool = xi1Var.o0;
            if (bool != null && !bool.booleanValue()) {
                xi1Var.e0 = true;
            }
            boolean z7 = xi1Var.M;
            s39 s39Var = xi1Var.U;
            if (z7) {
                s39Var.b(md6.M0(2131748244, null), md6.M0(2131748243, null), false, !xi1Var.e0);
            } else {
                s39Var.b(md6.M0(2131752247, null), md6.M0(2131752244, null), false, !xi1Var.e0);
            }
            xi1Var.U.setOnClickListener(new ri1(xi1Var, b2));
            if (bool == null || bool.booleanValue()) {
                xi1Var.J.addView(xi1Var.U, f2i.o(-1, -2));
            }
            xi1Var.V = new s39(context, false);
            if (bool != null && bool.booleanValue()) {
                xi1Var.e0 = false;
            }
            boolean z8 = xi1Var.M;
            s39 s39Var2 = xi1Var.V;
            if (z8) {
                s39Var2.b(md6.M0(2131748247, null), md6.M0(2131748246, null), false, xi1Var.e0);
            } else {
                s39Var2.b(md6.M0(2131752258, null), md6.M0(2131752257, null), false, xi1Var.e0);
            }
            xi1Var.V.setOnClickListener(new ri1(xi1Var, (byte) 3));
            if (bool == null || !bool.booleanValue()) {
                xi1Var.J.addView(xi1Var.V, f2i.o(-1, -2));
            }
            uba ubaVar = new uba(context, (s98) null);
            xi1Var.d = ubaVar;
            xi1Var.O.addView(ubaVar, f2i.o(-1, -2));
            LinearLayout linearLayout2 = new LinearLayout(context);
            xi1Var.Q = linearLayout2;
            linearLayout2.setOrientation(1);
            xi1Var.O.addView(xi1Var.Q, f2i.o(-1, -2));
            bh5 bh5Var2 = new bh5(context, 23);
            xi1Var.Z = bh5Var2;
            xi1Var.Q.addView(bh5Var2);
            LinearLayout linearLayout3 = new LinearLayout(context);
            xi1Var.R = linearLayout3;
            linearLayout3.setOrientation(0);
            xi1Var.Q.addView(xi1Var.R, f2i.k(23.0f, 7.0f, 23.0f, 0.0f, -1, 36));
            EditTextBoldCursor editTextBoldCursor4 = new EditTextBoldCursor(context);
            xi1Var.L = editTextBoldCursor4;
            editTextBoldCursor4.setText(rd7.w1(xi1Var.currentAccount).S2 + "/");
            xi1Var.L.setTextSize(1, 18.0f);
            EditTextBoldCursor editTextBoldCursor5 = xi1Var.L;
            int i3 = eve.B6;
            fwe.D(editTextBoldCursor5, i3, null);
            EditTextBoldCursor editTextBoldCursor6 = xi1Var.L;
            int i4 = eve.A6;
            fwe.X(editTextBoldCursor6, i4, null);
            xi1Var.L.setMaxLines(1);
            xi1Var.L.setLines(1);
            xi1Var.L.setEnabled(false);
            xi1Var.L.setBackgroundDrawable(null);
            xi1Var.L.setPadding(0, 0, 0, 0);
            xi1Var.L.setSingleLine(true);
            xi1Var.L.setInputType(163840);
            xi1Var.L.setImeOptions(6);
            xi1Var.R.addView(xi1Var.L, f2i.o(-2, 36));
            EditTextBoldCursor editTextBoldCursor7 = new EditTextBoldCursor(context);
            xi1Var.x = editTextBoldCursor7;
            editTextBoldCursor7.setTextSize(1, 18.0f);
            fwe.D(xi1Var.x, i3, null);
            fwe.X(xi1Var.x, i4, null);
            xi1Var.x.setMaxLines(1);
            xi1Var.x.setLines(1);
            xi1Var.x.setBackgroundDrawable(null);
            xi1Var.x.setPadding(0, 0, 0, 0);
            xi1Var.x.setSingleLine(true);
            xi1Var.x.setInputType(163872);
            xi1Var.x.setImeOptions(6);
            xi1Var.x.setHint(md6.M0(2131752190, null));
            fwe.v(xi1Var.x, i4, null);
            xi1Var.x.setCursorSize(pm.M(20.0f));
            xi1Var.x.setCursorWidth(1.5f);
            xi1Var.R.addView(xi1Var.x, f2i.o(-1, 36));
            xi1Var.x.addTextChangedListener(new wi1(xi1Var, c2 == true ? 1 : 0));
            LinearLayout linearLayout4 = new LinearLayout(context);
            xi1Var.S = linearLayout4;
            linearLayout4.setOrientation(1);
            xi1Var.Q.addView(xi1Var.S, f2i.o(-1, -2));
            s66 s66Var = new s66(context, xi1Var, null, true, lc2.T(xi1Var.getMessagesController().O0(Long.valueOf(j))));
            xi1Var.T = s66Var;
            s66Var.b(true);
            xi1Var.T.e(0, null, false);
            xi1Var.S.addView(xi1Var.T);
            qf1 qf1Var = new qf1((byte) (c == true ? 1 : 0), context, (Object) xi1Var);
            xi1Var.Y = qf1Var;
            fwe.G(qf1Var, eve.D6, null);
            fwe.C(xi1Var.Y, eve.E6, null);
            xi1Var.Y.setTextSize(1, 15.0f);
            xi1Var.Y.setGravity(md6.a0 ? 5 : 3);
            xi1Var.Y.setVisibility(8);
            xi1Var.Y.setPadding(pm.M(3.0f), 0, pm.M(3.0f), 0);
            xi1Var.Q.addView(xi1Var.Y, f2i.t(-2, -2, md6.a0 ? 5 : 3, 20, 3, 20, 7));
            mse mseVar2 = new mse(context, xi1Var.resourceProvider);
            xi1Var.W = mseVar2;
            xi1Var.O.addView(mseVar2, f2i.o(-1, -2));
            dc6 dc6Var = new dc6(context);
            xi1Var.k0 = dc6Var;
            xi1Var.O.addView(dc6Var, f2i.o(-1, -2));
            LinearLayout linearLayout5 = new LinearLayout(context);
            xi1Var.P = linearLayout5;
            linearLayout5.setOrientation(1);
            xi1Var.O.addView(xi1Var.P, f2i.o(-1, -2));
            mse mseVar3 = new mse(context, xi1Var.resourceProvider);
            xi1Var.i0 = mseVar3;
            xi1Var.O.addView(mseVar3, f2i.o(-1, -2));
            xi1Var.u0();
        }
        return xi1Var.fragmentView;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.U) {
            bf bfVar = this.y0;
            if (bfVar != null) {
                try {
                    bfVar.dismiss();
                    this.y0 = null;
                } catch (Exception e) {
                    xc4.g(e, true);
                }
            }
            t0(false);
            this.v0 = false;
            return;
        }
        if (i == jq7.T) {
            bf bfVar2 = this.y0;
            if (bfVar2 != null) {
                try {
                    bfVar2.dismiss();
                    this.y0 = null;
                } catch (Exception e2) {
                    xc4.g(e2, true);
                }
            }
            long longValue = ((Long) objArr[0]).longValue();
            Bundle bundle = new Bundle();
            bundle.putInt("step", 1);
            bundle.putLong("chat_id", longValue);
            bundle.putBoolean("canCreatePublic", this.n0);
            Boolean bool = this.o0;
            if (bool != null) {
                bundle.putBoolean("forcePublic", bool.booleanValue());
            }
            if (this.p0 != null || this.q0 != null || this.r0 != null) {
                rd7.w1(this.currentAccount).z(longValue, null, this.p0, this.q0, this.r0, this.t0, this.s0, this.y, this.H, null);
            }
            xi1 xi1Var = new xi1(bundle);
            xi1Var.x0 = this.x0;
            presentFragment(xi1Var, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void dismissCurrentDialog() {
        jp5 jp5Var = this.w;
        if (jp5Var == null || !jp5Var.f(this.visibleDialog)) {
            super.dismissCurrentDialog();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean dismissDialogOnPause(Dialog dialog) {
        jp5 jp5Var = this.w;
        return (jp5Var == null || dialog != jp5Var.c) && super.dismissDialogOnPause(dialog);
    }

    @Override // ip5
    public final boolean g() {
        return true;
    }

    @Override // ip5
    public final rf8 getCloseIntoObject() {
        return null;
    }

    @Override // ip5
    public final String getInitialSearchString() {
        return this.c.getText().toString();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final by9 getScrollViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        vi1 vi1Var = this.c;
        int i = eve.e6;
        arrayList.add(new hwe(vi1Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i));
        vi1 vi1Var2 = this.c;
        int i2 = eve.f6;
        arrayList.add(new hwe(vi1Var2, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i2));
        arrayList.add(new hwe(this.x, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i));
        arrayList.add(new hwe(this.x, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i2));
        LinearLayout linearLayout = this.S;
        int i3 = eve.c6;
        arrayList.add(new hwe(linearLayout, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i3));
        arrayList.add(new hwe(this.k0, 0, new Class[]{dc6.class}, new String[]{"progressBar"}, (Drawable[]) null, (gwe) null, eve.b6));
        arrayList.add(new hwe(this.U, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i3));
        arrayList.add(new hwe(this.V, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i3));
        return arrayList;
    }

    public final void h0() {
        int v0 = eve.v0(null, eve.O7, false) + ((eve.v0(null, eve.N7, false) + ((eve.v0(null, eve.M7, false) + ((eve.v0(null, eve.L7, false) + ((eve.v0(null, eve.K7, false) + ((eve.v0(null, eve.J7, false) + ((eve.v0(null, eve.I7, false) + (eve.v0(null, eve.D7, false) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
        if (v0 != this.A0) {
            this.A0 = v0;
            LinearLayout linearLayout = this.P;
            if (linearLayout != null) {
                int childCount = linearLayout.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = this.P.getChildAt(i);
                    if (childAt instanceof nb) {
                        nb nbVar = (nb) childAt;
                        nbVar.d.o(nbVar.f);
                        nbVar.a.invalidate();
                    }
                }
            }
        }
    }

    public final void i0(String str) {
        if (str == null || str.length() <= 0) {
            this.Y.setVisibility(8);
        } else {
            this.Y.setVisibility(0);
        }
        k11 k11Var = this.c0;
        if (k11Var != null) {
            pm.r(k11Var);
            this.c0 = null;
            this.b0 = null;
            if (this.a0 != 0) {
                ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.a0, true);
            }
        }
        this.d0 = false;
        if (str != null) {
            if (str.startsWith("_") || str.endsWith("_")) {
                this.Y.setText(md6.M0(2131748545, null));
                qf1 qf1Var = this.Y;
                int i = eve.j7;
                qf1Var.setTag(Integer.valueOf(i));
                fwe.X(this.Y, i, null);
                return;
            }
            for (int i2 = 0; i2 < str.length(); i2++) {
                char charAt = str.charAt(i2);
                if (i2 == 0 && charAt >= '0' && charAt <= '9') {
                    this.Y.setText(md6.M0(2131748541, null));
                    qf1 qf1Var2 = this.Y;
                    int i3 = eve.j7;
                    qf1Var2.setTag(Integer.valueOf(i3));
                    fwe.X(this.Y, i3, null);
                    return;
                }
                if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                    this.Y.setText(md6.M0(2131748545, null));
                    qf1 qf1Var3 = this.Y;
                    int i4 = eve.j7;
                    qf1Var3.setTag(Integer.valueOf(i4));
                    fwe.X(this.Y, i4, null);
                    return;
                }
            }
        }
        if (str == null || str.length() < 4) {
            this.Y.setText(md6.M0(2131748543, null));
            qf1 qf1Var4 = this.Y;
            int i5 = eve.j7;
            qf1Var4.setTag(Integer.valueOf(i5));
            fwe.X(this.Y, i5, null);
            return;
        }
        int length = str.length();
        qf1 qf1Var5 = this.Y;
        if (length > 32) {
            qf1Var5.setText(md6.M0(2131748544, null));
            qf1 qf1Var6 = this.Y;
            int i6 = eve.j7;
            qf1Var6.setTag(Integer.valueOf(i6));
            fwe.X(this.Y, i6, null);
            return;
        }
        qf1Var5.setText(md6.M0(2131748558, null));
        qf1 qf1Var7 = this.Y;
        int i7 = eve.z6;
        qf1Var7.setTag(Integer.valueOf(i7));
        fwe.X(this.Y, i7, null);
        this.b0 = str;
        k11 k11Var2 = new k11(this, str, (byte) 29);
        this.c0 = k11Var2;
        pm.i3(k11Var2, 300L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(String str) {
        d2e d2eVar = new d2e();
        d2eVar.username = str;
        d2eVar.channel = rd7.w1(this.currentAccount).j1(this.m0);
        this.a0 = ConnectionsManager.getInstance(this.currentAccount).sendRequest(d2eVar, new to0((Object) this, (Object) str, (Object) d2eVar, (byte) 14), 2);
    }

    public final void k0(jlb jlbVar) {
        g4e g4eVar = new g4e();
        g4eVar.channel = rd7.k1(jlbVar);
        g4eVar.username = "";
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(g4eVar, new pi1(this, (byte) 1), 64);
    }

    public final void l0(View view) {
        jlb currentChannel = ((nb) view.getParent()).getCurrentChannel();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = md6.M0(R.string.AppName, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        boolean z = currentChannel.megagroup;
        int i = this.currentAccount;
        if (z) {
            bfVar.X = pm.X2(md6.a0("RevokeLinkAlert", null, 2131745550, rd7.w1(i).S2 + "/" + lc2.K(false, currentChannel), currentChannel.title));
        } else {
            bfVar.X = pm.X2(md6.a0("RevokeLinkAlertChannel", null, 2131745549, rd7.w1(i).S2 + "/" + lc2.K(false, currentChannel), currentChannel.title));
        }
        alertDialog$Builder.g(md6.M0(2131752532, null), null);
        alertDialog$Builder.j(md6.M0(2131745552, null), new j11((Object) this, (Object) currentChannel, (byte) 10));
        showDialog(bfVar);
    }

    public final /* synthetic */ void m0(bf bfVar) {
        this.v0 = false;
        this.u0 = false;
        if (this.w0 != null) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.w0.intValue(), true);
            this.w0 = null;
        }
        t0(false);
        bfVar.dismiss();
    }

    public final void n0() {
        oi1 oi1Var = this.z0;
        int i = this.l0;
        if (i == 0) {
            if (getParentActivity() != null) {
                if (this.v0) {
                    r0();
                    return;
                }
                if (this.c.a.length() == 0) {
                    Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
                    if (vibrator != null) {
                        vibrator.vibrate(200L);
                    }
                    pm.E3(this.c);
                    return;
                }
                this.v0 = true;
                pm.i3(oi1Var, 200L);
                if (this.w.g()) {
                    this.u0 = true;
                    return;
                } else {
                    this.w0 = Integer.valueOf(rd7.w1(this.currentAccount).S(this.c.getText().toString(), new ArrayList(), this.x.getText().toString(), 2, false, null, null, -1, this));
                    return;
                }
            }
            return;
        }
        if (i == 1) {
            boolean z = this.e0;
            byte b = 2;
            long j = this.m0;
            if (z) {
                qjf qjfVar = this.x0;
                if (qjfVar != null) {
                    qjfVar.a(this, Long.valueOf(j));
                }
            } else {
                if (this.x.length() == 0) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = md6.M0(2131752245, null);
                    bf bfVar = alertDialog$Builder.a;
                    bfVar.V = M0;
                    bfVar.X = md6.M0(2131752246, null);
                    alertDialog$Builder.j(md6.M0(2131751964, null), null);
                    showDialog(bfVar);
                    return;
                }
                if (!this.d0) {
                    Vibrator vibrator2 = (Vibrator) getParentActivity().getSystemService("vibrator");
                    if (vibrator2 != null) {
                        vibrator2.vibrate(200L);
                    }
                    pm.E3(this.Y);
                    return;
                }
                pm.i3(oi1Var, 200L);
                rd7 w1 = rd7.w1(this.currentAccount);
                String str = this.b0;
                oi1 oi1Var2 = new oi1(this, b);
                oi1 oi1Var3 = new oi1(this, (byte) 3);
                g4e g4eVar = new g4e();
                long j2 = this.m0;
                g4eVar.channel = w1.j1(j2);
                g4eVar.username = str;
                w1.getConnectionsManager().sendRequest(g4eVar, new a87(w1, j2, str, oi1Var2, this, g4eVar, oi1Var3), 64);
            }
            if (this.x0 == null) {
                Bundle bundle = new Bundle();
                bundle.putInt("step", 2);
                bundle.putLong("chatId", j);
                bundle.putInt("chatType", 2);
                presentFragment(new qe5(bundle), true);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        jp5 jp5Var = this.w;
        if (jp5Var != null) {
            jp5Var.h(i, i2, intent);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        vi1 vi1Var = this.c;
        if (vi1Var == null || !vi1Var.e) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        vi1Var.m(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        jq7.f(this.currentAccount).b(this, jq7.T);
        jq7.f(this.currentAccount).b(this, jq7.U);
        if (this.l0 == 1 && !this.f0 && this.g0 == null) {
            rd7 messagesController = getMessagesController();
            long j = this.m0;
            nlb P0 = messagesController.P0(j);
            if (P0 != null) {
                this.g0 = P0.exported_invite;
            }
            if (this.g0 == null) {
                this.f0 = true;
                mae maeVar = new mae();
                maeVar.peer = getMessagesController().n1(-j);
                maeVar.admin_id = getMessagesController().u1(getUserConfig().f());
                maeVar.limit = 1;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(maeVar, new pi1(this, (byte) 3));
            }
        }
        jp5 jp5Var = this.w;
        if (jp5Var != null) {
            jp5Var.a = this;
            jp5Var.b = this;
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.w0 != null) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.w0.intValue(), true);
            this.w0 = null;
        }
        jq7.f(this.currentAccount).n(this, jq7.T);
        jq7.f(this.currentAccount).n(this, jq7.U);
        jp5 jp5Var = this.w;
        if (jp5Var != null) {
            jp5Var.c();
        }
        pm.C2(getParentActivity(), this.classGuid);
        vi1 vi1Var = this.c;
        if (vi1Var != null) {
            vi1Var.q();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        vi1 vi1Var = this.c;
        if (vi1Var != null) {
            vi1Var.u();
        }
        jp5 jp5Var = this.w;
        if (jp5Var != null) {
            jp5Var.i();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        jp5 jp5Var = this.w;
        if (jp5Var != null) {
            jp5Var.j(i, strArr, iArr);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        vi1 vi1Var = this.c;
        if (vi1Var != null) {
            vi1Var.v();
        }
        pm.a3(getParentActivity(), this.classGuid);
        jp5 jp5Var = this.w;
        if (jp5Var != null) {
            jp5Var.k();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            h0();
        } catch (Exception e) {
            xc4.g(e, true);
        }
        try {
            dc6 dc6Var = this.k0;
            if (dc6Var == null || dc6Var.getChildCount() <= 0 || !(this.k0.getChildAt(0) instanceof RadialProgressView)) {
                return;
            }
            ((RadialProgressView) this.k0.getChildAt(0)).setProgressColor(eve.v0(null, eve.b6, false));
        } catch (Exception e2) {
            xc4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z || this.l0 == 1) {
            return;
        }
        this.c.requestFocus();
        vi1 vi1Var = this.c;
        uu3 uu3Var = vi1Var.a;
        uu3Var.requestFocus();
        yu3 yu3Var = vi1Var.T;
        if (yu3Var != null) {
            ((f12) ((mm9) yu3Var).b).v(uu3Var);
        } else {
            pm.J3(uu3Var);
        }
    }

    public final void p0(boolean z, boolean z2) {
        if (this.h == null) {
            return;
        }
        AnimatorSet animatorSet = this.n;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.n.cancel();
            this.n = null;
        }
        if (!z2) {
            ti1 ti1Var = this.h;
            if (z) {
                ti1Var.setAlpha(1.0f);
                this.h.setVisibility(4);
                this.r.setAlpha(1.0f);
                this.r.setVisibility(0);
                return;
            }
            ti1Var.setAlpha(1.0f);
            this.h.setVisibility(0);
            this.r.setAlpha(0.0f);
            this.r.setVisibility(4);
            return;
        }
        this.n = new AnimatorSet();
        if (z) {
            this.r.setVisibility(0);
            AnimatorSet animatorSet2 = this.n;
            ti1 ti1Var2 = this.h;
            Property property = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(ti1Var2, (Property<ti1, Float>) property, 0.0f), ObjectAnimator.ofFloat(this.r, (Property<ui1, Float>) property, 1.0f));
        } else {
            if (this.h.getVisibility() != 0) {
                this.h.setAlpha(0.0f);
            }
            this.h.setVisibility(0);
            AnimatorSet animatorSet3 = this.n;
            ti1 ti1Var3 = this.h;
            Property property2 = View.ALPHA;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(ti1Var3, (Property<ti1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.r, (Property<ui1, Float>) property2, 0.0f));
        }
        this.n.setDuration(180L);
        this.n.addListener(new a8((Object) this, z, (byte) 12));
        this.n.start();
    }

    public final void r0() {
        if (this.y0 != null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = md6.M0(2131744215, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = md6.M0(2131744216, null);
        alertDialog$Builder.j(md6.M0(2131742559, null), null);
        alertDialog$Builder.g(md6.M0(2131744224, null), new rc1((Object) this, (byte) 4));
        this.y0 = alertDialog$Builder.o();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        if (this.l0 == 0) {
            jp5 jp5Var = this.w;
            if (jp5Var != null) {
                jp5Var.f = bundle.getString("path");
            }
            String string = bundle.getString("nameTextView");
            if (string != null) {
                vi1 vi1Var = this.c;
                if (vi1Var != null) {
                    vi1Var.setText(string);
                } else {
                    this.I = string;
                }
            }
        }
    }

    public final void s0() {
        if (getParentActivity() == null) {
            return;
        }
        u56 u56Var = new u56(2, this.currentAccount, null, getParentActivity(), this);
        u56Var.p2 = true;
        u56Var.B2 = new oi1(this, (byte) 1);
        showDialog(u56Var);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        if (this.l0 == 0) {
            jp5 jp5Var = this.w;
            if (jp5Var != null && (str = jp5Var.f) != null) {
                bundle.putString("path", str);
            }
            vi1 vi1Var = this.c;
            if (vi1Var != null) {
                String obj = vi1Var.getText().toString();
                if (obj.length() != 0) {
                    bundle.putString("nameTextView", obj);
                }
            }
        }
    }

    public final void t0(boolean z) {
        if (!z) {
            pm.r(this.z0);
        }
        vja vjaVar = this.a;
        if (vjaVar != null) {
            vjaVar.b(z);
        }
    }

    public final void u0() {
        if (this.d == null) {
            return;
        }
        int i = 8;
        if (this.e0 || this.n0) {
            mse mseVar = this.W;
            int i2 = eve.v6;
            mseVar.setTag(Integer.valueOf(i2));
            fwe.X(this.W.getTextView(), i2, null);
            this.d.setVisibility(0);
            this.i0.setVisibility(8);
            this.P.setVisibility(8);
            this.Q.setVisibility(0);
            this.k0.setVisibility(8);
            boolean z = this.M;
            mse mseVar2 = this.W;
            boolean z2 = this.e0;
            if (z) {
                mseVar2.setText(md6.M0(z2 ? 2131748245 : 2131748242, null));
                this.Z.setText(this.e0 ? md6.M0(2131752334, null) : md6.M0(2131752316, null));
            } else {
                mseVar2.setText(md6.M0(z2 ? 2131752256 : 2131752191, null));
                this.Z.setText(this.e0 ? md6.M0(2131752334, null) : md6.M0(2131752316, null));
            }
            this.R.setVisibility(this.e0 ? 8 : 0);
            this.S.setVisibility(this.e0 ? 0 : 8);
            this.Q.setPadding(0, 0, 0, this.e0 ? 0 : pm.M(7.0f));
            s66 s66Var = this.T;
            cvb cvbVar = this.g0;
            s66Var.setLink(cvbVar != null ? cvbVar.link : null);
            qf1 qf1Var = this.Y;
            if (!this.e0 && qf1Var.length() != 0) {
                i = 0;
            }
            qf1Var.setVisibility(i);
        } else {
            this.W.setText(md6.M0(2131752476, null));
            mse mseVar3 = this.W;
            int i3 = eve.j7;
            mseVar3.setTag(Integer.valueOf(i3));
            fwe.X(this.W.getTextView(), i3, null);
            this.Q.setVisibility(8);
            this.d.setVisibility(8);
            boolean z3 = this.h0;
            dc6 dc6Var = this.k0;
            if (z3) {
                dc6Var.setVisibility(0);
                this.P.setVisibility(8);
                this.i0.setVisibility(8);
            } else {
                dc6Var.setVisibility(8);
                this.P.setVisibility(0);
                this.i0.setVisibility(0);
            }
        }
        this.U.a(!this.e0);
        this.V.a(this.e0);
        this.x.clearFocus();
        pm.x1(this.x);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // ip5
    public final void b0() {
    }
}
