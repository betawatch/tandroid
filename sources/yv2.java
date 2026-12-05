// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Paint;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Property;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class yv2 extends e implements nt7, as5 {
    public dsb E;
    public wv2 F;
    public dsb G;
    public tg7 H;
    public long I;
    public boolean J;
    public boolean K;
    public boolean L;
    public String M;
    public String N;
    public String O;
    public xv2 P;
    public final bs5 Q;
    public TLRPC.FileLocation R;
    public byte S;
    public byte T;
    public TLRPC.Photo U;
    public bf0 V;
    public FrameLayout W;
    public fhc X;
    public boolean Y;
    public boolean Z;
    public qsa a;
    public e97 a0;
    public dw3 b;
    public dw3 c;
    public dw3 d;
    public bf0 e;
    public TextView f;
    public TextView h;
    public pc0 n;
    public final hvb r;
    public RadialProgressView s;
    public z81 w;
    public AnimatorSet x;
    public dsb y;

    public yv2(Bundle bundle, hvb hvbVar) {
        super(bundle);
        this.Y = false;
        this.Z = true;
        this.r = hvbVar;
        this.Q = new bs5(0, true, true);
    }

    @Override // as5
    public final void I(float f) {
        RadialProgressView radialProgressView = this.s;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(f);
    }

    @Override // as5
    public final void P(boolean z, boolean z2) {
        RadialProgressView radialProgressView = this.s;
        if (radialProgressView == null) {
            return;
        }
        this.T = this.S;
        radialProgressView.setProgress(0.0f);
    }

    @Override // as5
    public final void U() {
        pl.e3(new mv2(this, (byte) 0));
    }

    @Override // as5
    public final void V(final TLRPC.InputFile inputFile, final TLRPC.InputFile inputFile2, final double d, String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, final boolean z, final TLRPC.VideoSize videoSize) {
        pl.e3(new Runnable() { // from class: nv2
            @Override // java.lang.Runnable
            public final void run() {
                yv2.this.f0(photoSize2, inputFile, inputFile2, photoSize, videoSize, d, z);
            }
        });
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(lvb.U7));
        hashSet.add(Integer.valueOf(lvb.T7));
        hashSet.add(Integer.valueOf(lvb.S7));
        hashSet.add(Integer.valueOf(lvb.R7));
        hashSet.add(Integer.valueOf(lvb.Q7));
        hashSet.add(Integer.valueOf(lvb.P7));
        hashSet.add(Integer.valueOf(lvb.O7));
        hashSet.add(Integer.valueOf(lvb.J7));
        hashSet.add(Integer.valueOf(lvb.l6));
        hashSet.add(Integer.valueOf(lvb.k6));
        hashSet.add(Integer.valueOf(lvb.H6));
        hashSet.add(Integer.valueOf(lvb.t8));
        hashSet.add(Integer.valueOf(lvb.A8));
    }

    public final String b0() {
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.I));
        return (X1 == null || TextUtils.isEmpty(X1.phone)) ? this.M : X1.phone;
    }

    public final /* synthetic */ void c0(TL_account.TL_birthday tL_birthday) {
        TLRPC.TL_users_suggestBirthday tL_users_suggestBirthday = new TLRPC.TL_users_suggestBirthday();
        tL_users_suggestBirthday.id = getMessagesController().o1(this.I);
        tL_users_suggestBirthday.birthday = tL_birthday;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_users_suggestBirthday, new gf(this, (byte) 15));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        final byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        boolean z = this.J;
        nsa nsaVar = this.simpleActionBar;
        if (z) {
            nsaVar.setTitle(ag6.M0(2131748026, null));
        } else {
            nsaVar.setTitle(ag6.M0(2131751239, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new uv2(this));
        this.a = this.simpleActionBar.C(1, ag6.M0(this.J ? 2131751710 : 2131745618, null), null, null);
        FrameLayout frameLayout = new FrameLayout(context);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.W = frameLayout2;
        int i = lvb.d6;
        hvb hvbVar = this.r;
        jwb.h(i, hvbVar, frameLayout2);
        bf0 bf0Var = new bf0(context);
        this.e = bf0Var;
        bf0Var.setRoundRadius(pl.M(32.0f));
        this.W.addView(this.e, j0f.d(64, 64.0f, (ag6.a0 ? 5 : 3) | 48, 16.0f, 13.0f, 16.0f, 13.0f));
        Paint paint = new Paint(1);
        paint.setColor(1426063360);
        z81 z81Var = new z81((Object) this, context, (Object) paint, (byte) 6);
        this.w = z81Var;
        this.W.addView(z81Var, j0f.d(64, 64.0f, (ag6.a0 ? 5 : 3) | 48, 16.0f, 13.0f, 16.0f, 13.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.s = radialProgressView;
        radialProgressView.setSize(pl.M(30.0f));
        this.s.setProgressColor(-1);
        final byte b2 = 0;
        this.s.setNoProgress(false);
        this.W.addView(this.s, j0f.d(64, 64.0f, (ag6.a0 ? 5 : 3) | 48, 16.0f, 13.0f, 16.0f, 13.0f));
        i0(false, false);
        TextView textView = new TextView(context);
        this.f = textView;
        jwb.X(textView, lvb.G6, hvbVar);
        this.f.setTextSize(1, 18.0f);
        this.f.setLines(1);
        this.f.setMaxLines(1);
        this.f.setSingleLine(true);
        TextView textView2 = this.f;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        this.f.setGravity(ag6.a0 ? 5 : 3);
        this.f.setTypeface(pl.o());
        FrameLayout frameLayout3 = this.W;
        TextView textView3 = this.f;
        boolean z2 = ag6.a0;
        TextView l = xq8.l(frameLayout3, textView3, j0f.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 94.0f, 25.66f, z2 ? 94.0f : 0.0f, 0.0f), context);
        this.h = l;
        jwb.X(l, lvb.A6, hvbVar);
        this.h.setTextSize(1, 14.0f);
        this.h.setLines(1);
        this.h.setMaxLines(1);
        this.h.setSingleLine(true);
        this.h.setEllipsize(truncateAt);
        this.h.setGravity(ag6.a0 ? 5 : 3);
        FrameLayout frameLayout4 = this.W;
        TextView textView4 = this.h;
        boolean z3 = ag6.a0;
        frameLayout4.addView(textView4, j0f.d(-2, -2.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 94.0f, 49.66f, z3 ? 94.0f : 0.0f, 0.0f));
        dw3 dw3Var = new dw3(context, ag6.M0(2131750646, null), false, false, -1, this.r);
        this.b = dw3Var;
        dw3Var.d.setImeOptions(5);
        jwb.h(i, hvbVar, this.b);
        this.b.setDivider(true);
        this.b.d.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: rv2
            public final /* synthetic */ yv2 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView5, int i2, KeyEvent keyEvent) {
                byte b3 = b2;
                yv2 yv2Var = this.b;
                switch (b3) {
                    case 0:
                        if (i2 == 5) {
                            yv2Var.c.d.requestFocus();
                            cw3 cw3Var = yv2Var.c.d;
                            cw3Var.setSelection(cw3Var.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i2 == 6) {
                            yv2Var.a.performClick();
                        } else if (i2 == 5) {
                            yv2Var.d.d.requestFocus();
                            yv2Var.d.d.setSelection(yv2Var.c.d.length());
                        }
                        break;
                    default:
                        if (i2 == 6) {
                            yv2Var.a.performClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        this.b.d.setOnFocusChangeListener(new vv2());
        this.b.setText(this.N);
        dw3 dw3Var2 = new dw3(context, ag6.M0(2131748775, null), false, false, -1, this.r);
        this.c = dw3Var2;
        dw3Var2.d.setImeOptions(5);
        jwb.h(i, hvbVar, this.c);
        this.c.d.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: rv2
            public final /* synthetic */ yv2 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView5, int i2, KeyEvent keyEvent) {
                byte b3 = b;
                yv2 yv2Var = this.b;
                switch (b3) {
                    case 0:
                        if (i2 == 5) {
                            yv2Var.c.d.requestFocus();
                            cw3 cw3Var = yv2Var.c.d;
                            cw3Var.setSelection(cw3Var.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i2 == 6) {
                            yv2Var.a.performClick();
                        } else if (i2 == 5) {
                            yv2Var.d.d.requestFocus();
                            yv2Var.d.d.setSelection(yv2Var.c.d.length());
                        }
                        break;
                    default:
                        if (i2 == 6) {
                            yv2Var.a.performClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        this.c.setText(this.O);
        dw3 dw3Var3 = new dw3(context, ag6.M0(2131754388, null), true, true, getMessagesController().n4.G.f(), this.r);
        this.d = dw3Var3;
        jwb.G(dw3Var3.d, lvb.Xc, hvbVar);
        this.d.d.setImeOptions(6);
        jwb.h(i, hvbVar, this.d);
        final byte b3 = 2;
        this.d.d.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: rv2
            public final /* synthetic */ yv2 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView5, int i2, KeyEvent keyEvent) {
                byte b32 = b3;
                yv2 yv2Var = this.b;
                switch (b32) {
                    case 0:
                        if (i2 == 5) {
                            yv2Var.c.d.requestFocus();
                            cw3 cw3Var = yv2Var.c.d;
                            cw3Var.setSelection(cw3Var.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i2 == 6) {
                            yv2Var.a.performClick();
                        } else if (i2 == 5) {
                            yv2Var.d.d.requestFocus();
                            yv2Var.d.d.setSelection(yv2Var.c.d.length());
                        }
                        break;
                    default:
                        if (i2 == 6) {
                            yv2Var.a.performClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        if (!this.J) {
            final TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.I));
            dsb dsbVar = new dsb(context, hvbVar);
            this.y = dsbVar;
            dsbVar.o(R.drawable.msg_addphoto, ag6.a0(null, null, 2131743992, X1.first_name), true);
            this.y.setBackground(lvb.K0(hvbVar, true));
            dsb dsbVar2 = this.y;
            int i2 = lvb.v6;
            int i3 = lvb.u6;
            dsbVar2.g(i2, i3);
            final u89 u89Var = new u89(R.raw.photo_suggest_icon, pl.M(50.0f), pl.M(50.0f), false, null);
            this.y.e.setTranslationX(-pl.M(8.0f));
            this.y.e.setAnimation(u89Var);
            this.y.setOnClickListener(new View.OnClickListener(this) { // from class: tv2
                public final /* synthetic */ yv2 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b4 = b2;
                    final u89 u89Var2 = u89Var;
                    TLRPC.User user = X1;
                    final yv2 yv2Var = this.b;
                    final byte b5 = 1;
                    final byte b6 = 0;
                    switch (b4) {
                        case 0:
                            yv2Var.S = (byte) 1;
                            bs5 bs5Var = yv2Var.Q;
                            bs5Var.M = user;
                            TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
                            bs5Var.n((userProfilePhoto != null ? userProfilePhoto.photo_small : null) != null, new sc((byte) 10), new DialogInterface.OnDismissListener() { // from class: pv2
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b7 = b5;
                                    u89 u89Var3 = u89Var2;
                                    yv2 yv2Var2 = yv2Var;
                                    switch (b7) {
                                        case 0:
                                            if (!yv2Var2.Q.g()) {
                                                u89Var3.L(86);
                                                yv2Var2.E.e.d();
                                                break;
                                            } else {
                                                u89Var3.J(0, false, false);
                                                break;
                                            }
                                        default:
                                            if (!yv2Var2.Q.g()) {
                                                u89Var3.L(85);
                                                yv2Var2.y.e.d();
                                                break;
                                            } else {
                                                u89Var3.J(0, false, false);
                                                break;
                                            }
                                    }
                                }
                            }, 2);
                            u89Var2.I(0);
                            u89Var2.L(43);
                            yv2Var.y.e.d();
                            break;
                        default:
                            yv2Var.S = (byte) 2;
                            bs5 bs5Var2 = yv2Var.Q;
                            bs5Var2.M = user;
                            TLRPC.UserProfilePhoto userProfilePhoto2 = user.photo;
                            bs5Var2.n((userProfilePhoto2 != null ? userProfilePhoto2.photo_small : null) != null, new sc((byte) 10), new DialogInterface.OnDismissListener() { // from class: pv2
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b7 = b6;
                                    u89 u89Var3 = u89Var2;
                                    yv2 yv2Var2 = yv2Var;
                                    switch (b7) {
                                        case 0:
                                            if (!yv2Var2.Q.g()) {
                                                u89Var3.L(86);
                                                yv2Var2.E.e.d();
                                                break;
                                            } else {
                                                u89Var3.J(0, false, false);
                                                break;
                                            }
                                        default:
                                            if (!yv2Var2.Q.g()) {
                                                u89Var3.L(85);
                                                yv2Var2.y.e.d();
                                                break;
                                            } else {
                                                u89Var3.J(0, false, false);
                                                break;
                                            }
                                    }
                                }
                            }, 1);
                            u89Var2.I(0);
                            u89Var2.L(43);
                            yv2Var.E.e.d();
                            break;
                    }
                }
            });
            dsb dsbVar3 = new dsb(context, hvbVar);
            this.E = dsbVar3;
            dsbVar3.o(R.drawable.msg_addphoto, ag6.a0(null, null, 2131743275, X1.first_name), false);
            this.E.setBackground(lvb.K0(hvbVar, true));
            this.E.g(i2, i3);
            final u89 u89Var2 = new u89(R.raw.camera_outline, pl.M(50.0f), pl.M(50.0f), false, null);
            this.E.e.setTranslationX(-pl.M(8.0f));
            this.E.e.setAnimation(u89Var2);
            this.E.setOnClickListener(new View.OnClickListener(this) { // from class: tv2
                public final /* synthetic */ yv2 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b4 = b;
                    final u89 u89Var22 = u89Var2;
                    TLRPC.User user = X1;
                    final yv2 yv2Var = this.b;
                    final byte b5 = 1;
                    final byte b6 = 0;
                    switch (b4) {
                        case 0:
                            yv2Var.S = (byte) 1;
                            bs5 bs5Var = yv2Var.Q;
                            bs5Var.M = user;
                            TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
                            bs5Var.n((userProfilePhoto != null ? userProfilePhoto.photo_small : null) != null, new sc((byte) 10), new DialogInterface.OnDismissListener() { // from class: pv2
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b7 = b5;
                                    u89 u89Var3 = u89Var22;
                                    yv2 yv2Var2 = yv2Var;
                                    switch (b7) {
                                        case 0:
                                            if (!yv2Var2.Q.g()) {
                                                u89Var3.L(86);
                                                yv2Var2.E.e.d();
                                                break;
                                            } else {
                                                u89Var3.J(0, false, false);
                                                break;
                                            }
                                        default:
                                            if (!yv2Var2.Q.g()) {
                                                u89Var3.L(85);
                                                yv2Var2.y.e.d();
                                                break;
                                            } else {
                                                u89Var3.J(0, false, false);
                                                break;
                                            }
                                    }
                                }
                            }, 2);
                            u89Var22.I(0);
                            u89Var22.L(43);
                            yv2Var.y.e.d();
                            break;
                        default:
                            yv2Var.S = (byte) 2;
                            bs5 bs5Var2 = yv2Var.Q;
                            bs5Var2.M = user;
                            TLRPC.UserProfilePhoto userProfilePhoto2 = user.photo;
                            bs5Var2.n((userProfilePhoto2 != null ? userProfilePhoto2.photo_small : null) != null, new sc((byte) 10), new DialogInterface.OnDismissListener() { // from class: pv2
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b7 = b6;
                                    u89 u89Var3 = u89Var22;
                                    yv2 yv2Var2 = yv2Var;
                                    switch (b7) {
                                        case 0:
                                            if (!yv2Var2.Q.g()) {
                                                u89Var3.L(86);
                                                yv2Var2.E.e.d();
                                                break;
                                            } else {
                                                u89Var3.J(0, false, false);
                                                break;
                                            }
                                        default:
                                            if (!yv2Var2.Q.g()) {
                                                u89Var3.L(85);
                                                yv2Var2.y.e.d();
                                                break;
                                            } else {
                                                u89Var3.J(0, false, false);
                                                break;
                                            }
                                    }
                                }
                            }, 1);
                            u89Var22.I(0);
                            u89Var22.L(43);
                            yv2Var.E.e.d();
                            break;
                    }
                }
            });
            this.V = new bf0(context);
            this.F = new wv2(this, context, hvbVar);
            pc0 pc0Var = this.n;
            if (pc0Var == null) {
                pc0Var = new pc0(0, X1);
                this.n = pc0Var;
            }
            this.V.g(X1.photo, pc0Var);
            this.F.addView(this.V, j0f.d(30, 30.0f, 16, 21.0f, 0.0f, 21.0f, 0.0f));
            this.F.k(ag6.M0(2131745759, null), false);
            this.F.getImageView().setVisibility(0);
            this.F.setBackground(lvb.K0(hvbVar, true));
            this.F.g(i2, i3);
            this.F.setOnClickListener(new c0(this, context, X1, (byte) 26));
            dsb dsbVar4 = new dsb(context, hvbVar);
            this.G = dsbVar4;
            dsbVar4.o(R.drawable.menu_birthday, ag6.a0(null, null, 2131743274, new Object[0]), false);
            this.G.setBackground(lvb.K0(hvbVar, true));
            this.G.g(i2, i3);
            this.G.setNeedDivider(true);
            this.G.e.setTranslationX(pl.M(4.0f));
            this.G.setOnClickListener(new sc1((Object) this, (Object) X1, (byte) 24));
            TLRPC.UserFull Y1 = getMessagesController().Y1(this.I);
            if (Y1 != null) {
                TLRPC.Photo photo = Y1.profile_photo;
                this.U = photo;
                if (photo == null) {
                    this.U = Y1.fallback_photo;
                }
            }
            k0();
        }
        fhc fhcVar = new fhc(this, new ba2(this, (byte) 10), new dv2(this, b), null);
        this.X = fhcVar;
        fhcVar.x1();
        this.X.setSectionsDrawBackground(true);
        this.X.setOnScrollListener(new ck1(this, frameLayout, b3));
        frameLayout.addView(this.X, j0f.e(-1, -1, rt7.D1));
        if (this.J && this.L) {
            this.Y = true;
        }
        this.X.g3.O(false);
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override // as5
    public final boolean d() {
        return this.T != 1;
    }

    public final void d0(TLRPC.User user) {
        this.R = null;
        h0(null, null, null, null, null, 0.0d, 2);
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.I));
        X1.photo.personal = false;
        TLRPC.UserFull Y1 = kh7.s1(this.currentAccount).Y1(this.I);
        if (Y1 != null) {
            Y1.personal_photo = null;
            Y1.flags &= -2097153;
            getMessagesStorage().m2(Y1, true);
        }
        TLRPC.Photo photo = this.U;
        if (photo != null) {
            X1.photo.photo_id = photo.id;
            ArrayList<TLRPC.PhotoSize> arrayList = photo.sizes;
            TLRPC.PhotoSize x = ze4.x(arrayList, 100, false, null, false);
            TLRPC.PhotoSize x2 = ze4.x(arrayList, 1000, false, null, false);
            if (x != null) {
                X1.photo.photo_small = x.location;
            }
            if (x2 != null) {
                X1.photo.photo_big = x2.location;
            }
        } else {
            X1.photo = null;
            X1.flags &= -33;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(user);
        getMessagesStorage().o1(arrayList2, null, false, true);
        k0();
        getNotificationCenter().k(rt7.e0, new Object[0]);
        getNotificationCenter().k(2, 2);
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        tg7 tg7Var;
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = kh7.u5;
            if ((intValue & 2) == 0 && (intValue & 4) == 0) {
                return;
            }
            j0();
            return;
        }
        if (i == rt7.h3 && (tg7Var = (tg7) objArr[0]) == this.H) {
            ArrayList arrayList = new ArrayList(tg7Var.b);
            int i4 = 0;
            while (i4 < arrayList.size()) {
                if (arrayList.get(i4) == null) {
                    arrayList.remove(i4);
                    i4--;
                }
                i4++;
            }
            if (arrayList.size() > 0) {
                this.U = (TLRPC.Photo) arrayList.get(0);
                k0();
            }
        }
    }

    public final void e0() {
        if (this.a0 != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(Integer.valueOf(this.a0.f1()));
            rt7.f(this.currentAccount).k(rt7.v, arrayList, 0L, Boolean.FALSE);
        }
    }

    public final void f0(TLRPC.PhotoSize photoSize, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.PhotoSize photoSize2, TLRPC.VideoSize videoSize, double d, boolean z) {
        bs5 bs5Var = this.Q;
        if (bs5Var.U) {
            return;
        }
        byte b = this.T;
        if (b == 2) {
            this.R = photoSize.location;
        } else if (b == 1 && getParentLayout() != null) {
            zo5 parentLayout = getParentLayout();
            e lastFragment = getParentLayout().getLastFragment();
            List fragmentStack = lastFragment.getParentLayout().getFragmentStack();
            ArrayList arrayList = new ArrayList();
            int size = parentLayout.getFragmentStack().size() - 1;
            while (true) {
                if (size < 0) {
                    break;
                }
                e eVar = (e) fragmentStack.get(size);
                if (eVar instanceof bw1) {
                    bw1 bw1Var = (bw1) eVar;
                    e eVar2 = lastFragment;
                    if (bw1Var.a() == this.I && bw1Var.g4 == 0) {
                        bw1Var.sb(false, null);
                        int size2 = arrayList.size() - 1;
                        while (size2 >= 0) {
                            e eVar3 = eVar2;
                            if (arrayList.get(size2) != eVar3) {
                                ((e) arrayList.get(size2)).removeSelfFromStack();
                            }
                            size2--;
                            eVar2 = eVar3;
                        }
                        eVar2.finishFragment();
                    } else {
                        lastFragment = eVar2;
                    }
                }
                arrayList.add((e) fragmentStack.get(size));
                size--;
            }
        }
        if (inputFile == null && inputFile2 == null) {
            this.e.n(lr5.e(this.R), "50_50", this.n, getMessagesController().X1(Long.valueOf(this.I)));
            if (this.T == 2) {
                i0(true, false);
            } else {
                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                kea.B(this.currentAccount);
                tL_messageService.random_id = kea.D();
                tL_messageService.dialog_id = this.I;
                tL_messageService.unread = true;
                tL_messageService.out = true;
                int i = getUserConfig().i();
                tL_messageService.id = i;
                tL_messageService.local_id = i;
                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                tL_messageService.from_id = tL_peerUser;
                tL_peerUser.user_id = getUserConfig().e();
                tL_messageService.flags |= 256;
                TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
                tL_messageService.peer_id = tL_peerUser2;
                tL_peerUser2.user_id = this.I;
                tL_messageService.date = getConnectionsManager().getCurrentTime();
                TLRPC.TL_messageActionSuggestProfilePhoto tL_messageActionSuggestProfilePhoto = new TLRPC.TL_messageActionSuggestProfilePhoto();
                tL_messageService.action = tL_messageActionSuggestProfilePhoto;
                TLRPC.TL_photo tL_photo = new TLRPC.TL_photo();
                tL_messageActionSuggestProfilePhoto.photo = tL_photo;
                tL_photo.sizes.add(photoSize);
                tL_messageActionSuggestProfilePhoto.photo.sizes.add(photoSize2);
                tL_messageActionSuggestProfilePhoto.video = z;
                tL_messageActionSuggestProfilePhoto.photo.file_reference = new byte[0];
                ArrayList arrayList2 = new ArrayList();
                e97 e97Var = new e97(this.currentAccount, tL_messageService, false, false);
                this.a0 = e97Var;
                arrayList2.add(e97Var);
                new ArrayList().add(tL_messageService);
                kh7.s1(this.currentAccount).A5(0, this.I, arrayList2);
                getMessagesController().p4.put(tL_messageService.local_id, bs5Var);
            }
        } else {
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.I));
            if (this.a0 == null && X1 != null) {
                boolean z2 = inputFile2 != null;
                X1.flags |= 32;
                TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
                X1.photo = tL_userProfilePhoto;
                tL_userProfilePhoto.personal = true;
                tL_userProfilePhoto.photo_id = 0L;
                tL_userProfilePhoto.has_video = z2;
                if (photoSize != null) {
                    tL_userProfilePhoto.photo_small = photoSize.location;
                }
                if (photoSize2 != null) {
                    tL_userProfilePhoto.photo_big = photoSize2.location;
                }
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(X1);
                getMessagesStorage().o1(arrayList3, null, false, true);
                getNotificationCenter().k(rt7.e0, new Object[0]);
                rt7 notificationCenter = getNotificationCenter();
                int i2 = kh7.u5;
                notificationCenter.k(2, 2);
            }
            h0(this.R, photoSize2.location, inputFile, inputFile2, videoSize, d, this.T);
            i0(false, true);
        }
        k0();
    }

    public final void g0(TLRPC.FileLocation fileLocation, TLRPC.InputFile inputFile, TLObject tLObject, TLRPC.FileLocation fileLocation2, int i) {
        if (this.a0 == null) {
            if ((fileLocation == null && inputFile == null) || tLObject == null) {
                return;
            }
            TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
            ArrayList<TLRPC.PhotoSize> arrayList = tL_photos_photo.photo.sizes;
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.I));
            TLRPC.UserFull Y1 = kh7.s1(this.currentAccount).Y1(this.I);
            if (Y1 != null) {
                Y1.personal_photo = tL_photos_photo.photo;
                Y1.flags |= TLObject.FLAG_21;
                getMessagesStorage().m2(Y1, true);
            }
            if (X1 != null) {
                TLRPC.PhotoSize x = ze4.x(arrayList, 100, false, null, false);
                TLRPC.PhotoSize x2 = ze4.x(arrayList, 1000, false, null, false);
                if (x != null && fileLocation != null) {
                    ze4.H(this.currentAccount);
                    File L = ze4.L(x, null, true, true);
                    ze4.H(this.currentAccount);
                    ze4.L(fileLocation, null, true, true).renameTo(L);
                    StringBuilder sb = new StringBuilder();
                    sb.append(fileLocation.volume_id);
                    sb.append("_");
                    String k = io9.k(sb, fileLocation.local_id, "@50_50");
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(x.location.volume_id);
                    sb2.append("_");
                    kr5.z().P(k, io9.k(sb2, x.location.local_id, "@50_50"), lr5.l(this.currentAccount, 1, X1));
                }
                if (x2 != null && fileLocation2 != null) {
                    ze4.H(this.currentAccount);
                    File L2 = ze4.L(x2, null, true, true);
                    ze4.H(this.currentAccount);
                    ze4.L(fileLocation2, null, true, true).renameTo(L2);
                }
                cg8.a(tL_photos_photo.photo, X1, true);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(X1);
                getMessagesStorage().o1(arrayList2, null, false, true);
                getMessagesController().U0(this.I);
                getNotificationCenter().k(rt7.e0, new Object[0]);
                getNotificationCenter().k(2, 2);
                if (getParentActivity() != null) {
                    if (i == 2) {
                        c41.b0(this).V(arrayList2, pl.U2(ag6.a0("UserCustomPhotoSeted", null, 2131743339, X1.first_name)), null, null).j();
                    } else {
                        c41.b0(this).V(arrayList2, pl.U2(ag6.a0("UserCustomPhotoSeted", null, 2131743339, X1.first_name)), null, null).j();
                    }
                }
            }
            this.R = null;
            k0();
        }
    }

    @Override // as5
    public final pj8 getCloseIntoObject() {
        return null;
    }

    @Override // as5
    public final String getInitialSearchString() {
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final td9 getListViewForSimpleGlass() {
        return this.X;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final hvb getResourceProvider() {
        return this.r;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return new ArrayList();
    }

    public final void h0(final TLRPC.FileLocation fileLocation, final TLRPC.FileLocation fileLocation2, TLRPC.InputFile inputFile, final TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, double d, final int i) {
        TLRPC.TL_photos_uploadContactProfilePhoto tL_photos_uploadContactProfilePhoto = new TLRPC.TL_photos_uploadContactProfilePhoto();
        tL_photos_uploadContactProfilePhoto.user_id = getMessagesController().o1(this.I);
        if (inputFile != null) {
            tL_photos_uploadContactProfilePhoto.file = inputFile;
            tL_photos_uploadContactProfilePhoto.flags |= 1;
        }
        if (inputFile2 != null) {
            tL_photos_uploadContactProfilePhoto.video = inputFile2;
            int i2 = tL_photos_uploadContactProfilePhoto.flags;
            tL_photos_uploadContactProfilePhoto.video_start_ts = d;
            tL_photos_uploadContactProfilePhoto.flags = i2 | 6;
        }
        if (videoSize != null) {
            tL_photos_uploadContactProfilePhoto.flags |= 32;
            tL_photos_uploadContactProfilePhoto.video_emoji_markup = videoSize;
        }
        if (i == 1) {
            tL_photos_uploadContactProfilePhoto.suggest = true;
            tL_photos_uploadContactProfilePhoto.flags |= 8;
        } else {
            tL_photos_uploadContactProfilePhoto.save = true;
            tL_photos_uploadContactProfilePhoto.flags |= 16;
        }
        getConnectionsManager().sendRequest(tL_photos_uploadContactProfilePhoto, new RequestDelegate() { // from class: qv2
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                pl.e3(new sv2(yv2.this, fileLocation, inputFile2, tLObject, fileLocation2, i));
            }
        });
    }

    public final void i0(boolean z, boolean z2) {
        if (this.s == null) {
            return;
        }
        AnimatorSet animatorSet = this.x;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.x = null;
        }
        if (!z2) {
            RadialProgressView radialProgressView = this.s;
            if (z) {
                radialProgressView.setAlpha(1.0f);
                this.s.setVisibility(0);
                this.w.setAlpha(1.0f);
                this.w.setVisibility(0);
                return;
            }
            radialProgressView.setAlpha(0.0f);
            this.s.setVisibility(4);
            this.w.setAlpha(0.0f);
            this.w.setVisibility(4);
            return;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.x = animatorSet2;
        RadialProgressView radialProgressView2 = this.s;
        if (z) {
            radialProgressView2.setVisibility(0);
            this.w.setVisibility(0);
            AnimatorSet animatorSet3 = this.x;
            RadialProgressView radialProgressView3 = this.s;
            Property property = View.ALPHA;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(radialProgressView3, (Property<RadialProgressView, Float>) property, 1.0f), ObjectAnimator.ofFloat(this.w, (Property<z81, Float>) property, 1.0f));
        } else {
            Property property2 = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(radialProgressView2, (Property<RadialProgressView, Float>) property2, 0.0f), ObjectAnimator.ofFloat(this.w, (Property<z81, Float>) property2, 0.0f));
        }
        this.x.setDuration(180L);
        this.x.addListener(new z7((byte) 24, (Object) this, z));
        this.x.start();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        TLRPC.User X1;
        if (this.f == null || (X1 = getMessagesController().X1(Long.valueOf(this.I))) == null) {
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(b0());
        TextView textView = this.f;
        if (isEmpty) {
            textView.setText(ag6.M0(2131748153, null));
        } else {
            textView.setText(nd8.g().f("+" + b0()));
        }
        this.h.setText(ag6.d0(this.currentAccount, X1, null, null));
        if (this.R == null) {
            bf0 bf0Var = this.e;
            pc0 pc0Var = new pc0(0, X1);
            this.n = pc0Var;
            bf0Var.g(X1, pc0Var);
        }
    }

    public final void k0() {
        TLRPC.Photo photo;
        if (this.J) {
            return;
        }
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.I));
        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
        if (userProfilePhoto != null && userProfilePhoto.personal && (photo = this.U) != null) {
            this.V.n(lr5.i(ze4.x(photo.sizes, 1000, false, null, false), this.U), "50_50", this.n, null);
        }
        pc0 pc0Var = this.n;
        if (pc0Var == null) {
            pc0Var = new pc0(0, X1);
            this.n = pc0Var;
        }
        TLRPC.FileLocation fileLocation = this.R;
        bf0 bf0Var = this.e;
        if (fileLocation == null) {
            bf0Var.g(X1, pc0Var);
        } else {
            bf0Var.n(lr5.e(fileLocation), "50_50", this.n, getMessagesController().X1(Long.valueOf(this.I)));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, rt7.h3);
        this.I = getArguments().getLong("user_id", 0L);
        this.M = getArguments().getString("phone");
        this.N = getArguments().getString("first_name_card");
        this.O = getArguments().getString("last_name_card");
        this.J = getArguments().getBoolean("addContact", false);
        this.K = getArguments().getBoolean("focus_notes", false);
        this.L = kh7.s1(this.currentAccount).Z3.getBoolean("dialog_bar_exception" + this.I, false);
        TLRPC.User X1 = this.I != 0 ? getMessagesController().X1(Long.valueOf(this.I)) : null;
        bs5 bs5Var = this.Q;
        if (bs5Var != null) {
            bs5Var.a = this;
            bs5Var.b = this;
        }
        this.H = kh7.s1(this.currentAccount).U0(this.I);
        return X1 != null && super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, rt7.h3);
        bs5 bs5Var = this.Q;
        if (bs5Var != null) {
            bs5Var.c();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        this.Q.i();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        j0();
        this.Q.k();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        TLRPC.User X1;
        try {
            super.onThemeColorsChanged();
            if (this.e == null || (X1 = getMessagesController().X1(Long.valueOf(this.I))) == null) {
                return;
            }
            this.n.q(X1);
            this.e.invalidate();
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // as5
    public final boolean x() {
        return false;
    }

    public yv2(Bundle bundle) {
        super(bundle);
        this.Y = false;
        this.Z = true;
        this.Q = new bs5(0, true, true);
    }
}
