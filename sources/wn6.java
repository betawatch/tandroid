// default package

import android.animation.Animator;
import android.app.Activity;
import android.content.Context;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import org.telegram.messenger.ApplicationLoaderImpl;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class wn6 extends fqc implements ut7, wa4 {
    public static final int[] c0 = {1, 0, 2, 3, 4, 5};
    public gic G;
    public hic H;
    public FrameLayout I;
    public yn6 J;
    public lm0 K;
    public tn6 L;
    public Integer M;
    public xl3 N;
    public t35[] O;
    public int P;
    public int Q;
    public int R;
    public zfa S;
    public boolean T;
    public uk5 U;
    public boolean V;
    public final n35 W;
    public final q35 X;
    public final q35 Y;
    public boolean w;
    public boolean x;
    public boolean y;
    public final boolean[] E = new boolean[4];
    public final in0 F = new in0(0, this, n63.h, 380, true);
    public final RectF Z = new RectF();
    public final RectF a0 = new RectF();
    public final rn6 b0 = new rn6(this, 0);

    public wn6() {
        if (Build.VERSION.SDK_INT >= 31) {
            q35 q35Var = new q35(null);
            r41 r41Var = new r41(this, false);
            if (q35Var.c == null) {
                q35Var.c = new gh9(q35Var.b, r41Var);
            }
            this.X = q35Var;
            q35 q35Var2 = new q35(null);
            r41 r41Var2 = new r41(this, true);
            if (q35Var2.c == null) {
                q35Var2.c = new gh9(q35Var2.b, r41Var2);
            }
            this.Y = q35Var2;
        } else {
            this.X = null;
            this.Y = null;
        }
        this.W = new n35();
        this.w = getMessagesController().F3();
        this.x = getMessagesController().w();
        yy yyVar = new yy(this, (byte) 11);
        setBulletinDelegate(yyVar);
        z31.a(this.b, yyVar);
    }

    @Override // fqc
    public final e a0(int i) {
        boolean z = this.w;
        if (i == (!z ? 1 : 0)) {
            if (z) {
                return new rr7();
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean("needPhonebook", true);
            bundle.putBoolean("needFinishFragment", false);
            bundle.putBoolean("hasMainTabs", true);
            return new ContactsActivity(bundle);
        }
        if (i == 2) {
            if (!this.x) {
                return new yia(gu2.k("hasMainTabs", true));
            }
            Bundle bundle2 = new Bundle();
            bundle2.putBoolean("needFinishFragment", false);
            bundle2.putBoolean("hasMainTabs", true);
            return new oa1(bundle2);
        }
        if (i == z) {
            xl3 xl3Var = new xl3(gu2.k("hasMainTabs", true));
            this.N = xl3Var;
            xl3Var.K3 = new pm4(this);
            return xl3Var;
        }
        if (i != 3) {
            return null;
        }
        Bundle bundle3 = new Bundle();
        bundle3.putLong("user_id", uic.h(this.currentAccount).e());
        bundle3.putBoolean("my_profile", true);
        bundle3.putBoolean("hasMainTabs", true);
        return new ProfileActivity(bundle3, null);
    }

    @Override // fqc, org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(svb.h5));
        hashSet.add(Integer.valueOf(svb.d6));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        e c02 = c0();
        return c02 != null && c02.canBeginSlide();
    }

    @Override // fqc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        super.createView(context);
        yn6 yn6Var = new yn6(context, this.resourceProvider);
        this.J = yn6Var;
        final byte b = 0;
        yn6Var.setClipChildren(false);
        this.J.setPadding(ul.M(12.0f), ul.M(12.0f), ul.M(12.0f), ul.M(12.0f));
        this.J.setMaxWidth(ul.M(344.0f));
        t35[] t35VarArr = new t35[6];
        this.O = t35VarArr;
        t35VarArr[0] = t35.c(context, this.resourceProvider, s35.r, 2131748451);
        final byte b2 = 1;
        this.O[1] = t35.c(context, this.resourceProvider, s35.h, 2131747941);
        final byte b3 = 2;
        this.O[2] = t35.c(context, this.resourceProvider, s35.f, 2131748450);
        final byte b4 = 3;
        this.O[3] = t35.c(context, this.resourceProvider, s35.s, 2131745168);
        final byte b5 = 4;
        this.O[4] = t35.c(context, this.resourceProvider, s35.n, 2131748452);
        t35[] t35VarArr2 = this.O;
        nvb nvbVar = this.resourceProvider;
        int i = this.currentAccount;
        t35 t35Var = new t35(context);
        t35Var.a.setText(fg6.M0(2131748449, null));
        t35Var.b.setVisibility(8);
        TLRPC.User X1 = qh7.s1(i).X1(Long.valueOf(uic.h(i).e()));
        uc0 uc0Var = new uc0(0, X1);
        gf0 gf0Var = new gf0(context);
        gf0Var.g(X1, uc0Var);
        gf0Var.setRoundRadius(ul.M(11.0f));
        t35Var.c = gf0Var;
        t35Var.addView(gf0Var, n0f.d(22, 22.0f, 49, 0.0f, 5.0f, 0.0f, 0.0f));
        t35Var.x = svb.w0(svb.Rl, nvbVar);
        t35Var.s = svb.w0(svb.Pl, nvbVar);
        t35Var.w = svb.w0(svb.Ql, nvbVar);
        t35Var.a();
        t35VarArr2[5] = t35Var;
        this.O[0].setOnLongClickListener(new View.OnLongClickListener(this) { // from class: sn6
            public final /* synthetic */ wn6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                byte b6 = b;
                byte b7 = 3;
                int i2 = 0;
                wn6 wn6Var = this.b;
                switch (b6) {
                    case 0:
                        break;
                    case 1:
                        SparseArray sparseArray = wn6Var.a;
                        if (wn6Var.getParentActivity() != null && wn6Var.getParentActivity() != null && wn6Var.w) {
                            view.performHapticFeedback(0, 2);
                            int size = sparseArray.size();
                            while (true) {
                                if (i2 < size) {
                                    e eVar = ((dqc) sparseArray.valueAt(i2)).a;
                                    if (eVar instanceof rr7) {
                                        rr7 rr7Var = (rr7) eVar;
                                        rr7Var.presentFragment(new ss7(new xu4(rr7Var, (byte) 16)));
                                    } else {
                                        i2++;
                                    }
                                } else {
                                    wn6Var.presentFragment(new ss7(null));
                                }
                            }
                            break;
                        }
                        break;
                    case 2:
                        if (wn6Var.getParentActivity() != null && wn6Var.getParentActivity() != null) {
                            sy5 K = sy5.K(wn6Var, view);
                            K.b(R.drawable.msg_contact_add, fg6.M0(2131748027, null), new rn6(wn6Var, (byte) 5), false);
                            K.b(R.drawable.msg_calls, fg6.M0(2131743033, null), new rn6(wn6Var, (byte) 6), false);
                            K.u = true;
                            K.v = true;
                            K.d0(0.0f, -ul.M(4.0f));
                            K.i = (byte) 3;
                            ShapeDrawable b0 = svb.b0(ul.M(28.0f), wn6Var.getThemedColor(svb.d6));
                            b0.getPaint().setShadowLayer(ul.M(6.0f), 0.0f, ul.M(1.0f), svb.r1(0.15f, -16777216));
                            K.Z(b0);
                            K.c0();
                            break;
                        }
                        break;
                    case 3:
                        if (wn6Var.getParentActivity() != null && wn6Var.getParentActivity() != null) {
                            sy5 K2 = sy5.K(wn6Var, view);
                            K2.b(R.drawable.menu_call_create, fg6.M0(2131749237, null), new rn6(wn6Var, b7), false);
                            K2.b(R.drawable.msg_archive_hide, fg6.M0(2131749069, null), new rn6(wn6Var, (byte) 4), false);
                            K2.u = true;
                            K2.v = true;
                            K2.d0(0.0f, -ul.M(4.0f));
                            ShapeDrawable b02 = svb.b0(ul.M(28.0f), wn6Var.getThemedColor(svb.d6));
                            b02.getPaint().setShadowLayer(ul.M(6.0f), 0.0f, ul.M(1.0f), svb.r1(0.15f, -16777216));
                            K2.Z(b02);
                            K2.c0();
                            break;
                        }
                        break;
                    default:
                        wn6Var.r0(view);
                        break;
                }
                return true;
            }
        });
        this.O[1].setOnLongClickListener(new View.OnLongClickListener(this) { // from class: sn6
            public final /* synthetic */ wn6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                byte b6 = b2;
                byte b7 = 3;
                int i2 = 0;
                wn6 wn6Var = this.b;
                switch (b6) {
                    case 0:
                        break;
                    case 1:
                        SparseArray sparseArray = wn6Var.a;
                        if (wn6Var.getParentActivity() != null && wn6Var.getParentActivity() != null && wn6Var.w) {
                            view.performHapticFeedback(0, 2);
                            int size = sparseArray.size();
                            while (true) {
                                if (i2 < size) {
                                    e eVar = ((dqc) sparseArray.valueAt(i2)).a;
                                    if (eVar instanceof rr7) {
                                        rr7 rr7Var = (rr7) eVar;
                                        rr7Var.presentFragment(new ss7(new xu4(rr7Var, (byte) 16)));
                                    } else {
                                        i2++;
                                    }
                                } else {
                                    wn6Var.presentFragment(new ss7(null));
                                }
                            }
                            break;
                        }
                        break;
                    case 2:
                        if (wn6Var.getParentActivity() != null && wn6Var.getParentActivity() != null) {
                            sy5 K = sy5.K(wn6Var, view);
                            K.b(R.drawable.msg_contact_add, fg6.M0(2131748027, null), new rn6(wn6Var, (byte) 5), false);
                            K.b(R.drawable.msg_calls, fg6.M0(2131743033, null), new rn6(wn6Var, (byte) 6), false);
                            K.u = true;
                            K.v = true;
                            K.d0(0.0f, -ul.M(4.0f));
                            K.i = (byte) 3;
                            ShapeDrawable b0 = svb.b0(ul.M(28.0f), wn6Var.getThemedColor(svb.d6));
                            b0.getPaint().setShadowLayer(ul.M(6.0f), 0.0f, ul.M(1.0f), svb.r1(0.15f, -16777216));
                            K.Z(b0);
                            K.c0();
                            break;
                        }
                        break;
                    case 3:
                        if (wn6Var.getParentActivity() != null && wn6Var.getParentActivity() != null) {
                            sy5 K2 = sy5.K(wn6Var, view);
                            K2.b(R.drawable.menu_call_create, fg6.M0(2131749237, null), new rn6(wn6Var, b7), false);
                            K2.b(R.drawable.msg_archive_hide, fg6.M0(2131749069, null), new rn6(wn6Var, (byte) 4), false);
                            K2.u = true;
                            K2.v = true;
                            K2.d0(0.0f, -ul.M(4.0f));
                            ShapeDrawable b02 = svb.b0(ul.M(28.0f), wn6Var.getThemedColor(svb.d6));
                            b02.getPaint().setShadowLayer(ul.M(6.0f), 0.0f, ul.M(1.0f), svb.r1(0.15f, -16777216));
                            K2.Z(b02);
                            K2.c0();
                            break;
                        }
                        break;
                    default:
                        wn6Var.r0(view);
                        break;
                }
                return true;
            }
        });
        this.O[2].setOnLongClickListener(new View.OnLongClickListener(this) { // from class: sn6
            public final /* synthetic */ wn6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                byte b6 = b3;
                byte b7 = 3;
                int i2 = 0;
                wn6 wn6Var = this.b;
                switch (b6) {
                    case 0:
                        break;
                    case 1:
                        SparseArray sparseArray = wn6Var.a;
                        if (wn6Var.getParentActivity() != null && wn6Var.getParentActivity() != null && wn6Var.w) {
                            view.performHapticFeedback(0, 2);
                            int size = sparseArray.size();
                            while (true) {
                                if (i2 < size) {
                                    e eVar = ((dqc) sparseArray.valueAt(i2)).a;
                                    if (eVar instanceof rr7) {
                                        rr7 rr7Var = (rr7) eVar;
                                        rr7Var.presentFragment(new ss7(new xu4(rr7Var, (byte) 16)));
                                    } else {
                                        i2++;
                                    }
                                } else {
                                    wn6Var.presentFragment(new ss7(null));
                                }
                            }
                            break;
                        }
                        break;
                    case 2:
                        if (wn6Var.getParentActivity() != null && wn6Var.getParentActivity() != null) {
                            sy5 K = sy5.K(wn6Var, view);
                            K.b(R.drawable.msg_contact_add, fg6.M0(2131748027, null), new rn6(wn6Var, (byte) 5), false);
                            K.b(R.drawable.msg_calls, fg6.M0(2131743033, null), new rn6(wn6Var, (byte) 6), false);
                            K.u = true;
                            K.v = true;
                            K.d0(0.0f, -ul.M(4.0f));
                            K.i = (byte) 3;
                            ShapeDrawable b0 = svb.b0(ul.M(28.0f), wn6Var.getThemedColor(svb.d6));
                            b0.getPaint().setShadowLayer(ul.M(6.0f), 0.0f, ul.M(1.0f), svb.r1(0.15f, -16777216));
                            K.Z(b0);
                            K.c0();
                            break;
                        }
                        break;
                    case 3:
                        if (wn6Var.getParentActivity() != null && wn6Var.getParentActivity() != null) {
                            sy5 K2 = sy5.K(wn6Var, view);
                            K2.b(R.drawable.menu_call_create, fg6.M0(2131749237, null), new rn6(wn6Var, b7), false);
                            K2.b(R.drawable.msg_archive_hide, fg6.M0(2131749069, null), new rn6(wn6Var, (byte) 4), false);
                            K2.u = true;
                            K2.v = true;
                            K2.d0(0.0f, -ul.M(4.0f));
                            ShapeDrawable b02 = svb.b0(ul.M(28.0f), wn6Var.getThemedColor(svb.d6));
                            b02.getPaint().setShadowLayer(ul.M(6.0f), 0.0f, ul.M(1.0f), svb.r1(0.15f, -16777216));
                            K2.Z(b02);
                            K2.c0();
                            break;
                        }
                        break;
                    default:
                        wn6Var.r0(view);
                        break;
                }
                return true;
            }
        });
        this.O[4].setOnLongClickListener(new View.OnLongClickListener(this) { // from class: sn6
            public final /* synthetic */ wn6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                byte b6 = b4;
                byte b7 = 3;
                int i2 = 0;
                wn6 wn6Var = this.b;
                switch (b6) {
                    case 0:
                        break;
                    case 1:
                        SparseArray sparseArray = wn6Var.a;
                        if (wn6Var.getParentActivity() != null && wn6Var.getParentActivity() != null && wn6Var.w) {
                            view.performHapticFeedback(0, 2);
                            int size = sparseArray.size();
                            while (true) {
                                if (i2 < size) {
                                    e eVar = ((dqc) sparseArray.valueAt(i2)).a;
                                    if (eVar instanceof rr7) {
                                        rr7 rr7Var = (rr7) eVar;
                                        rr7Var.presentFragment(new ss7(new xu4(rr7Var, (byte) 16)));
                                    } else {
                                        i2++;
                                    }
                                } else {
                                    wn6Var.presentFragment(new ss7(null));
                                }
                            }
                            break;
                        }
                        break;
                    case 2:
                        if (wn6Var.getParentActivity() != null && wn6Var.getParentActivity() != null) {
                            sy5 K = sy5.K(wn6Var, view);
                            K.b(R.drawable.msg_contact_add, fg6.M0(2131748027, null), new rn6(wn6Var, (byte) 5), false);
                            K.b(R.drawable.msg_calls, fg6.M0(2131743033, null), new rn6(wn6Var, (byte) 6), false);
                            K.u = true;
                            K.v = true;
                            K.d0(0.0f, -ul.M(4.0f));
                            K.i = (byte) 3;
                            ShapeDrawable b0 = svb.b0(ul.M(28.0f), wn6Var.getThemedColor(svb.d6));
                            b0.getPaint().setShadowLayer(ul.M(6.0f), 0.0f, ul.M(1.0f), svb.r1(0.15f, -16777216));
                            K.Z(b0);
                            K.c0();
                            break;
                        }
                        break;
                    case 3:
                        if (wn6Var.getParentActivity() != null && wn6Var.getParentActivity() != null) {
                            sy5 K2 = sy5.K(wn6Var, view);
                            K2.b(R.drawable.menu_call_create, fg6.M0(2131749237, null), new rn6(wn6Var, b7), false);
                            K2.b(R.drawable.msg_archive_hide, fg6.M0(2131749069, null), new rn6(wn6Var, (byte) 4), false);
                            K2.u = true;
                            K2.v = true;
                            K2.d0(0.0f, -ul.M(4.0f));
                            ShapeDrawable b02 = svb.b0(ul.M(28.0f), wn6Var.getThemedColor(svb.d6));
                            b02.getPaint().setShadowLayer(ul.M(6.0f), 0.0f, ul.M(1.0f), svb.r1(0.15f, -16777216));
                            K2.Z(b02);
                            K2.c0();
                            break;
                        }
                        break;
                    default:
                        wn6Var.r0(view);
                        break;
                }
                return true;
            }
        });
        this.O[5].setOnLongClickListener(new View.OnLongClickListener(this) { // from class: sn6
            public final /* synthetic */ wn6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                byte b6 = b5;
                byte b7 = 3;
                int i2 = 0;
                wn6 wn6Var = this.b;
                switch (b6) {
                    case 0:
                        break;
                    case 1:
                        SparseArray sparseArray = wn6Var.a;
                        if (wn6Var.getParentActivity() != null && wn6Var.getParentActivity() != null && wn6Var.w) {
                            view.performHapticFeedback(0, 2);
                            int size = sparseArray.size();
                            while (true) {
                                if (i2 < size) {
                                    e eVar = ((dqc) sparseArray.valueAt(i2)).a;
                                    if (eVar instanceof rr7) {
                                        rr7 rr7Var = (rr7) eVar;
                                        rr7Var.presentFragment(new ss7(new xu4(rr7Var, (byte) 16)));
                                    } else {
                                        i2++;
                                    }
                                } else {
                                    wn6Var.presentFragment(new ss7(null));
                                }
                            }
                            break;
                        }
                        break;
                    case 2:
                        if (wn6Var.getParentActivity() != null && wn6Var.getParentActivity() != null) {
                            sy5 K = sy5.K(wn6Var, view);
                            K.b(R.drawable.msg_contact_add, fg6.M0(2131748027, null), new rn6(wn6Var, (byte) 5), false);
                            K.b(R.drawable.msg_calls, fg6.M0(2131743033, null), new rn6(wn6Var, (byte) 6), false);
                            K.u = true;
                            K.v = true;
                            K.d0(0.0f, -ul.M(4.0f));
                            K.i = (byte) 3;
                            ShapeDrawable b0 = svb.b0(ul.M(28.0f), wn6Var.getThemedColor(svb.d6));
                            b0.getPaint().setShadowLayer(ul.M(6.0f), 0.0f, ul.M(1.0f), svb.r1(0.15f, -16777216));
                            K.Z(b0);
                            K.c0();
                            break;
                        }
                        break;
                    case 3:
                        if (wn6Var.getParentActivity() != null && wn6Var.getParentActivity() != null) {
                            sy5 K2 = sy5.K(wn6Var, view);
                            K2.b(R.drawable.menu_call_create, fg6.M0(2131749237, null), new rn6(wn6Var, b7), false);
                            K2.b(R.drawable.msg_archive_hide, fg6.M0(2131749069, null), new rn6(wn6Var, (byte) 4), false);
                            K2.u = true;
                            K2.v = true;
                            K2.d0(0.0f, -ul.M(4.0f));
                            ShapeDrawable b02 = svb.b0(ul.M(28.0f), wn6Var.getThemedColor(svb.d6));
                            b02.getPaint().setShadowLayer(ul.M(6.0f), 0.0f, ul.M(1.0f), svb.r1(0.15f, -16777216));
                            K2.Z(b02);
                            K2.c0();
                            break;
                        }
                        break;
                    default:
                        wn6Var.r0(view);
                        break;
                }
                return true;
            }
        });
        this.J.Q.add(this.O[0]);
        this.J.Q.add(this.O[1]);
        this.J.Q.add(this.O[2]);
        this.J.Q.add(this.O[4]);
        this.J.Q.add(this.O[5]);
        for (int i2 = 0; i2 < 6; i2++) {
            int i3 = c0[i2];
            t35 t35Var2 = this.O[i3];
            t35Var2.setOnClickListener(new w0(this, i3, (byte) 11));
            this.J.addView(this.O[i3]);
            this.J.j(t35Var2, true, false);
        }
        k0(false);
        u0(this.c.getCurrentPosition(), false);
        int themedColor = getThemedColor(svb.d6);
        n35 n35Var = this.W;
        n35Var.a(themedColor);
        wqc wqcVar = new wqc(this.b);
        l35 l35Var = this.X;
        if (l35Var == null) {
            l35Var = n35Var;
        }
        l35 l35Var2 = this.Y;
        if (l35Var2 == null) {
            l35Var2 = n35Var;
        }
        nm0 nm0Var = new nm0(l35Var, l35Var2, n35Var);
        p66 p66Var = this.b;
        nm0Var.h = wqcVar;
        nm0Var.i = p66Var;
        nm0Var.k = true;
        lm0 c = nm0Var.c(this.J, c2e.g(this.resourceProvider), false);
        this.K = c;
        c.s(ul.M(28.0f));
        this.K.r(ul.M(7.666f));
        this.J.setBackground(this.K);
        nm0 nm0Var2 = new nm0(n35Var, n35Var, n35Var);
        p66 p66Var2 = this.b;
        nm0Var2.h = wqcVar;
        nm0Var2.i = p66Var2;
        this.L = new tn6(context);
        um0 um0Var = new um0(nm0Var2.c(this.L, null, false));
        um0Var.b(ul.M(60.0f), true);
        this.L.setBackground(um0Var);
        this.b.addView(this.L, n0f.e(-1, 0, 80));
        FrameLayout frameLayout = new FrameLayout(context);
        this.I = frameLayout;
        frameLayout.setOnClickListener(new b20(b2));
        this.I.addView(this.J, n0f.e(-1, 72, 81));
        this.I.setClipToPadding(false);
        this.b.addView(this.I, n0f.e(-1, -2, 80));
        hic hicVar = new hic(context);
        this.H = hicVar;
        this.b.addView(hicVar, n0f.e(-1, -2, 80));
        a aVar = a.a;
        Activity parentActivity = getParentActivity();
        hic hicVar2 = this.H;
        ((ApplicationLoaderImpl) aVar).getClass();
        gic gicVar = new gic(parentActivity, hicVar2);
        this.G = gicVar;
        gicVar.updateAppUpdateViews(this.currentAccount, false);
        m0(false);
        return this.b;
    }

    public final void d0() {
        q35 q35Var;
        View view;
        int i = Build.VERSION.SDK_INT;
        if (i < 31 || (q35Var = this.X) == null || (view = this.fragmentView) == null) {
            return;
        }
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = this.fragmentView.getMeasuredHeight();
        f0();
        k35 f = t25.f();
        if (!f.a) {
            q35Var = null;
        } else if (!f.b || i < 33) {
            q35Var = this.Y;
        }
        if (q35Var != null) {
            q35Var.m(measuredWidth, measuredHeight);
            q35Var.c.a();
        }
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        t35 t35Var;
        LaunchActivity launchActivity;
        if (i == yt7.L4 || i == 2) {
            View view = this.fragmentView;
            m0(view != null && view.isAttachedToWindow());
            return;
        }
        if (i == yt7.W4) {
            gic gicVar = this.G;
            if (gicVar != null) {
                gicVar.updateFileProgress(null);
                this.G.updateAppUpdateViews(this.currentAccount, true);
                return;
            }
            return;
        }
        if (i == yt7.a2) {
            TLRPC.TL_help_appUpdate tL_help_appUpdate = fma.e1;
            if (tL_help_appUpdate == null || tL_help_appUpdate.document == null) {
                return;
            }
            a.t();
            return;
        }
        if (i == yt7.b2) {
            TLRPC.TL_help_appUpdate tL_help_appUpdate2 = fma.e1;
            if (tL_help_appUpdate2 == null || tL_help_appUpdate2.document == null) {
                return;
            }
            a.t();
            return;
        }
        if (i == yt7.Z1) {
            gic gicVar2 = this.G;
            if (gicVar2 != null) {
                gicVar2.updateFileProgress(objArr);
                return;
            }
            return;
        }
        if (i == yt7.V4) {
            gic gicVar3 = this.G;
            if (gicVar3 == null || (launchActivity = LaunchActivity.H1) == null) {
                return;
            }
            gicVar3.updateAppUpdateViews(this.currentAccount, launchActivity.e0.size() == 1);
            return;
        }
        if (i == yt7.y4) {
            int currentPosition = this.c.getCurrentPosition();
            SparseArray sparseArray = this.a;
            int size = sparseArray.size();
            for (int i3 = 0; i3 < size; i3++) {
                dqc dqcVar = (dqc) sparseArray.valueAt(i3);
                if (sparseArray.keyAt(i3) != currentPosition && dqcVar != null) {
                    dqcVar.a.clearViews();
                }
            }
            return;
        }
        if (i == yt7.l0) {
            t35[] t35VarArr = this.O;
            if (t35VarArr == null || (t35Var = t35VarArr[5]) == null) {
                return;
            }
            int i4 = this.currentAccount;
            TLRPC.User X1 = qh7.s1(i4).X1(Long.valueOf(uic.h(i4).e()));
            t35Var.c.g(X1, new uc0(0, X1));
            return;
        }
        if (i == yt7.U5) {
            g0();
        } else if (i == yt7.T3 || i == yt7.k5 || i == yt7.T5) {
            h0();
        }
    }

    public final void e0() {
        int themedColor = getThemedColor(svb.a7);
        int themedColor2 = getThemedColor(svb.d6);
        eqc eqcVar = this.c;
        this.W.a(qo2.f(eqcVar != null ? eqcVar.n(this.w ? 1 : 0) : 1.0f, themedColor, themedColor2));
        tn6 tn6Var = this.L;
        if (tn6Var != null) {
            tn6Var.invalidate();
        }
        lm0 lm0Var = this.K;
        if (lm0Var != null) {
            lm0Var.updateColors();
        }
        d0();
        tn6 tn6Var2 = this.L;
        if (tn6Var2 != null) {
            tn6Var2.invalidate();
        }
        yn6 yn6Var = this.J;
        if (yn6Var != null) {
            yn6Var.invalidate();
        }
        t35[] t35VarArr = this.O;
        if (t35VarArr != null) {
            for (t35 t35Var : t35VarArr) {
                t35Var.g();
            }
        }
    }

    public final void f0() {
        if (Build.VERSION.SDK_INT < 31 || this.X == null || this.b == null) {
            return;
        }
        hic hicVar = this.H;
        int height = ((this.b.getHeight() - this.P) - ((hicVar == null || !hicVar.a()) ? 0 : ul.M(44.0f))) - ul.M(8.0f);
        int M = height - ul.M(56.0f);
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            e eVar = ((dqc) sparseArray.valueAt(i)).a;
            View view = eVar.fragmentView;
            if (view != null && view.getWidth() > 0) {
                if (M >= view.getHeight()) {
                    eVar.setParentGlass(null, null);
                } else {
                    float M2 = M - ul.M(1.0f);
                    float width = view.getWidth();
                    float M3 = ul.M(1.0f) + height;
                    RectF rectF = this.a0;
                    rectF.set(0.0f, M2, width, M3);
                    eVar.setParentGlass(rectF, this.b0);
                }
            }
        }
    }

    public final void g0() {
        t35 t35Var;
        if (this.J == null || (t35Var = this.O[2]) == null) {
            return;
        }
        if (this.w) {
            t35Var.e(null, true, false);
            return;
        }
        boolean w = nx2.w();
        if (w) {
            qh7.f1().edit().putBoolean("askAboutContacts2", true).apply();
        }
        if (uic.h(this.currentAccount).V && !w && qh7.f1().getBoolean("askAboutContacts2", true)) {
            this.O[2].e("!", true, true);
        } else {
            this.O[2].e(null, true, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Animator getCustomSlideTransition(boolean z, boolean z2, float f) {
        e c02 = c0();
        if (c02 != null) {
            return c02.getCustomSlideTransition(z, z2, f);
        }
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final rv3 getEdgeToEdgeSupportMode() {
        return rv3.c;
    }

    @Override // fqc, org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return super.getThemeDescriptions();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void h0() {
        int currentPosition;
        eqc eqcVar;
        boolean F3 = getMessagesController().F3();
        boolean w = getMessagesController().w();
        Object[] objArr = F3 != this.w;
        Object[] objArr2 = w != this.x;
        if ((objArr == true || objArr2 == true) && !this.T) {
            if (objArr == true && this.fragmentView != null && (eqcVar = this.c) != null && (eqcVar.I || eqcVar.r())) {
                this.y = true;
                return;
            }
            this.w = F3;
            this.x = w;
            boolean[] zArr = this.E;
            if (objArr != false) {
                SparseArray sparseArray = this.a;
                dqc dqcVar = (dqc) sparseArray.get(0);
                dqc dqcVar2 = (dqc) sparseArray.get(1);
                sparseArray.remove(0);
                sparseArray.remove(1);
                if (dqcVar != null) {
                    sparseArray.put(1, dqcVar);
                }
                if (dqcVar2 != null) {
                    sparseArray.put(0, dqcVar2);
                }
                int i = this.d;
                if (i == 0) {
                    this.d = 1;
                } else if (i == 1) {
                    this.d = 0;
                }
                eqc eqcVar2 = this.c;
                if (eqcVar2 != null && this.fragmentView != null && ((currentPosition = eqcVar2.getCurrentPosition()) == 0 || currentPosition == 1)) {
                    this.c.setPosition(currentPosition == 0 ? 1 : 0);
                }
                boolean z = zArr[0];
                zArr[0] = zArr[1];
                zArr[1] = z;
                zArr[!this.w ? 1 : 0] = true;
            }
            if (objArr2 != false) {
                zArr[2] = true;
            }
            View view = this.fragmentView;
            if (view != null && this.J != null) {
                k0(view.isAttachedToWindow());
                g0();
                if (objArr != false) {
                    u0(this.c.getCurrentPosition(), false);
                }
            }
            i0(false);
        }
    }

    public final void i0(boolean z) {
        eqc eqcVar;
        View view = this.fragmentView;
        boolean[] zArr = this.E;
        if (view == null || (eqcVar = this.c) == null) {
            for (int i = 0; i < zArr.length; i++) {
                if (zArr[i]) {
                    b0(i);
                    zArr[i] = false;
                }
            }
            return;
        }
        if (eqcVar.I || eqcVar.r() || this.c.getViewPages()[1] != null) {
            return;
        }
        int currentPosition = this.c.getCurrentPosition();
        for (int i2 = 0; i2 < zArr.length; i2++) {
            if (zArr[i2]) {
                if (currentPosition != i2) {
                    b0(i2);
                    zArr[i2] = false;
                } else if (z) {
                    ul.e3(new rn6(this, (byte) 8));
                } else {
                    this.c.E(this.w ? 1 : 0);
                    u0(this.w ? 1 : 0, true);
                }
            }
        }
    }

    public final void j0() {
        eqc eqcVar = this.c;
        if (eqcVar == null || this.L == null) {
            return;
        }
        float a = 1.0f - t1f.a(Math.abs(3.0f - eqcVar.getPositionAnimated()), 0.0f, 1.0f);
        float T1 = (1.0f - ((1.0f - ul.T1(0.0f, 1.0f, ul.R0(this.P))) * a)) * this.F.e;
        this.L.setAlpha(T1);
        this.L.setTranslationY(a * ul.M(48.0f));
        this.L.setVisibility(T1 > 0.0f ? 0 : 8);
    }

    public final void k0(boolean z) {
        yn6 yn6Var = this.J;
        if (yn6Var != null) {
            yn6Var.j(this.O[1], this.w, z);
            this.J.j(this.O[2], !this.w, z);
            this.J.j(this.O[3], !this.x, z);
            this.J.j(this.O[4], this.x, z);
        }
    }

    public final void l0() {
        int M = ul.M(40.0f) + (-(this.H.a() ? ul.M(44.0f) : 0));
        float f = this.F.e;
        this.I.setTranslationY(ul.W1(f, M, r0));
        this.J.setClickable(f > 1.0f);
        this.J.setEnabled(f > 1.0f);
        this.J.setAlpha(f);
        this.J.setVisibility(f <= 0.0f ? 8 : 0);
    }

    public final void m0(boolean z) {
        if (this.J == null) {
            return;
        }
        int i = gk7.a0(this.currentAccount).L;
        if (i <= 0) {
            this.O[0].e(null, false, z);
        } else {
            this.O[0].e(fg6.E(i, ','), false, z);
        }
    }

    public final int n0(int i) {
        return i != 0 ? (i == 1 || i == 2) ? !this.w ? 1 : 0 : (i == 3 || i == 4) ? 2 : 3 : this.w ? 1 : 0;
    }

    public final /* synthetic */ void o0(int i, sy5 sy5Var) {
        if (this.currentAccount != i) {
            sy5Var.v();
            LaunchActivity launchActivity = LaunchActivity.H1;
            if (launchActivity != null) {
                launchActivity.N0(i);
            }
        }
    }

    @Override // fqc, org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        boolean z2;
        boolean onBackPressed = super.onBackPressed(z);
        if (!onBackPressed || this.c.getCurrentPosition() == (z2 = this.w)) {
            return onBackPressed;
        }
        if (!z) {
            return false;
        }
        this.c.E(z2 ? 1 : 0);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBeginSlide() {
        super.onBeginSlide();
        e c02 = c0();
        if (c02 != null) {
            c02.onBeginSlide();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        zfa zfaVar = new zfa(yt7.f(this.currentAccount), this);
        zfaVar.b(yt7.a2);
        zfaVar.b(yt7.Z1);
        zfaVar.b(yt7.b2);
        zfaVar.b(yt7.L4);
        zfaVar.b(2);
        zfaVar.b(yt7.l0);
        zfaVar.b(yt7.U5);
        zfaVar.b(yt7.T3);
        zfaVar.b(yt7.k5);
        zfaVar.b(yt7.T5);
        zfaVar.e(yt7.V4);
        zfaVar.e(yt7.W4);
        zfaVar.e(yt7.y4);
        this.S = zfaVar;
        h0();
        return super.onFragmentCreate();
    }

    @Override // fqc, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        this.T = true;
        setBulletinDelegate(null);
        z31.h(this.b);
        zfa zfaVar = this.S;
        if (zfaVar != null) {
            zfaVar.a();
            this.S = null;
        }
        super.onFragmentDestroy();
    }

    @Override // fqc, org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        uk5 uk5Var = this.U;
        if (uk5Var != null) {
            uk5Var.f(true);
        }
    }

    @Override // fqc, org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        e0();
        g0();
        m0(true);
        h0();
        i0(false);
        if (this.V) {
            return;
        }
        if (this.U == null && wk5.r.c()) {
            ul.f3(new rn6(this, (byte) 9), 1500L);
        }
        this.V = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onSlideProgress(boolean z, float f) {
        e c02 = c0();
        if (c02 != null) {
            c02.onSlideProgress(z, f);
        }
    }

    @Override // fqc, org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            e0();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    public final void p0() {
        int i = 0;
        Integer num = null;
        for (int i2 = 3; i2 >= 0; i2--) {
            if (!uic.h(i2).o()) {
                i++;
                if (num == null) {
                    num = Integer.valueOf(i2);
                }
            }
        }
        if (!uic.n()) {
            i--;
        }
        if (i > 0 && num != null) {
            presentFragment(new im6(num.intValue()));
        } else {
            if (uic.n()) {
                return;
            }
            showDialog(new z86(7, this.currentAccount, null, getParentActivity(), this));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void prepareFragmentToSlide(boolean z, boolean z2) {
        e c02 = c0();
        if (c02 != null) {
            c02.prepareFragmentToSlide(z, z2);
        }
    }

    @Override // wa4
    public final void q(int i, float f, float f2, xa4 xa4Var) {
        if (i == 0) {
            l0();
            j0();
        }
    }

    public final void q0() {
        uic userConfig = getUserConfig();
        if (userConfig.X) {
            userConfig.X = false;
            userConfig.u(false);
        }
        yt7.f(this.currentAccount).k(yt7.T5, new Object[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void r0(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.clear();
        int i = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            if (uic.h(i2).o()) {
                arrayList.add(Integer.valueOf(i2));
            }
        }
        Collections.sort(arrayList, new sd6((byte) 1));
        sy5 K = sy5.K(this, view);
        byte b = 2;
        if (uic.c() < 4) {
            K.b(R.drawable.msg_addbot, fg6.M0(2131754477, null), new rn6(this, b), false);
        }
        if (arrayList.size() > 0) {
            if (K.A() > 0) {
                K.k();
            }
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                int intValue = ((Integer) obj).intValue();
                boolean z = this.currentAccount == intValue ? 1 : i;
                LinearLayout linearLayout = new LinearLayout(getParentActivity());
                linearLayout.setOrientation(i);
                int i4 = svb.i6;
                Drawable Y = svb.Y(getThemedColor(i4), i, i);
                mwb M = qwb.M(i4);
                nvb resourceProvider = getResourceProvider();
                linearLayout.setBackground(Y);
                qwb.j(linearLayout, Y, null, M, resourceProvider);
                TLRPC.User f = uic.h(intValue).f();
                uc0 uc0Var = new uc0((nvb) null);
                uc0Var.q(f);
                jl3 jl3Var = new jl3(this, getParentActivity(), z);
                linearLayout.addView(jl3Var, n0f.t(34, 34, 16, 12, 0, 0, 0));
                gf0 gf0Var = new gf0(getParentActivity());
                if (z != 0) {
                    gf0Var.setScaleX(0.833f);
                    gf0Var.setScaleY(0.833f);
                }
                gf0Var.setRoundRadius(ul.M(16.0f));
                gf0Var.getImageReceiver().d = intValue;
                gf0Var.g(f, uc0Var);
                jl3Var.addView(gf0Var, n0f.t(32, 32, 17, 1, 1, 1, 1));
                TextView textView = new TextView(getParentActivity());
                textView.setTextSize(1, 16.0f);
                qwb.X(textView, svb.j5, getResourceProvider());
                textView.setText(ijc.r(f));
                textView.setMaxLines(2);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                linearLayout.addView(textView, n0f.q(0, -2, 1.0f, 16, 13, 0, 14, 0));
                linearLayout.setOnClickListener(new oe((Object) this, intValue, (Object) K, (byte) 9));
                K.r(linearLayout, n0f.o(yt7.G3, 48));
                i = 0;
            }
        }
        K.u = true;
        K.v = true;
        K.d0(0.0f, -ul.M(4.0f));
        ShapeDrawable b0 = svb.b0(ul.M(28.0f), getThemedColor(svb.d6));
        b0.getPaint().setShadowLayer(ul.M(6.0f), 0.0f, ul.M(1.0f), svb.r1(0.15f, -16777216));
        K.Z(b0);
        K.c0();
        wk5.r.a();
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public final boolean s0(android.view.View r29) {
        /*
            Method dump skipped, instructions count: 582
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: wn6.s0(android.view.View):boolean");
    }

    public final xl3 t0(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putBoolean("hasMainTabs", true);
        xl3 xl3Var = new xl3(bundle);
        this.N = xl3Var;
        xl3Var.K3 = new pm4(this);
        boolean z = this.w;
        this.a.put(z ? 1 : 0, new dqc(xl3Var));
        return this.N;
    }

    public final void u0(int i, boolean z) {
        int i2 = 0;
        while (true) {
            t35[] t35VarArr = this.O;
            if (i2 >= t35VarArr.length) {
                return;
            }
            t35VarArr[i2].f(n0(i2) == i, z);
            i2++;
        }
    }

    public final void v0(boolean z, float f) {
        for (int i = 0; i < this.O.length; i++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(n0(i) - f));
            t35 t35Var = this.O[i];
            t35Var.K = max;
            t35Var.J = z;
            t35Var.invalidate();
        }
        this.J.invalidate();
    }

    @Override // wa4
    public final void J(float f, int i) {
    }
}
