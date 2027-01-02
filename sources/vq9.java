// default package

import android.animation.ValueAnimator;
import android.app.Dialog;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class vq9 extends Dialog implements fq7, VoIPService.StateListener {
    public static vq9 T0;
    public float A0;
    public ValueAnimator B0;
    public int C0;
    public int D0;
    public int E0;
    public int F0;
    public int G0;
    public final View H;
    public int H0;
    public final sja I;
    public long I0;
    public final LinearLayout J;
    public boolean J0;
    public final fg2 K;
    public boolean K0;
    public final fg2 L;
    public boolean L0;
    public final UndoView M;
    public boolean M0;
    public final bka N;
    public v N0;
    public final kx2 O;
    public final gq9 O0;
    public final zja P;
    public final gq9 P0;
    public final c8 Q;
    public final gq9 Q0;
    public final c8 R;
    public final gq9 R0;
    public final c8 S;
    public final oq9 S0;
    public final c8 T;
    public wr5 U;
    public boolean V;
    public boolean W;
    public float X;
    public ValueAnimator Y;
    public boolean Z;
    public final LaunchActivity a;
    public float a0;
    public final l5 b;
    public ValueAnimator b0;
    public final jc2 c;
    public final gq9 c0;
    public jlb d;
    public boolean d0;
    public final e53 e;
    public float e0;
    public final uq9 f;
    public float f0;
    public int g0;
    public final FrameLayout h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public float l0;
    public float m0;
    public final TextureView n;
    public ValueAnimator n0;
    public eoa o0;
    public boolean p0;
    public boolean q0;
    public final n15 r;
    public float r0;
    public final sq9 s;
    public ValueAnimator s0;
    public final gq9 t0;
    public Surface u0;
    public boolean v0;
    public final RadialProgressView w;
    public float w0;
    public final TextView x;
    public boolean x0;
    public final View y;
    public boolean y0;
    public boolean z0;

    /* JADX WARN: Multi-variable type inference failed */
    public vq9(LaunchActivity launchActivity, l5 l5Var, jc2 jc2Var, jlb jlbVar) {
        super(launchActivity, R.style.TransparentDialog);
        e53 e53Var = new e53();
        this.e = e53Var;
        n15 n15Var = new n15();
        this.r = n15Var;
        this.O = new kx2(this);
        this.U = wr5.e;
        this.c0 = new gq9(this, (byte) 2);
        this.k0 = pm.M(5.0f);
        boolean z = true;
        boolean z2 = true;
        boolean z3 = true;
        boolean z4 = true;
        this.q0 = true;
        this.r0 = 1.0f;
        this.t0 = new gq9(this, (byte) 4);
        this.I0 = -1L;
        this.O0 = new gq9(this, (byte) 5);
        this.P0 = new gq9(this, (byte) 6);
        this.Q0 = new gq9(this, (byte) 7);
        this.R0 = new gq9(this, true ? 1 : 0);
        this.S0 = new oq9(this);
        this.a = launchActivity;
        this.b = l5Var;
        this.c = jc2Var;
        this.d = jlbVar;
        ArrayList arrayList = jc2Var.f;
        final byte b = 0;
        if (!arrayList.isEmpty() && ((kc2) arrayList.get(0)).c > 0.0f) {
            this.w0 = ((kc2) arrayList.get(0)).c;
        }
        uq9 uq9Var = new uq9(this, launchActivity);
        this.f = uq9Var;
        FrameLayout frameLayout = new FrameLayout(launchActivity);
        this.h = frameLayout;
        frameLayout.setBackgroundColor(-16777216);
        frameLayout.setOutlineProvider(new tm0(this, (byte) 9));
        frameLayout.setClipToOutline(true);
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: hq9
            public final /* synthetic */ vq9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                vq9 vq9Var = this.b;
                switch (b2) {
                    case 0:
                        gq9 gq9Var = vq9Var.c0;
                        if (!vq9Var.g()) {
                            if (!vq9Var.W) {
                                vq9Var.m(true, true);
                                break;
                            } else {
                                vq9Var.k(!vq9Var.q0, true);
                                break;
                            }
                        } else if (!vq9Var.d0) {
                            vq9Var.d0 = true;
                            pm.i3(gq9Var, ViewConfiguration.getDoubleTapTimeout());
                            break;
                        } else {
                            vq9Var.d0 = false;
                            pm.r(gq9Var);
                            vq9Var.l(!vq9Var.Z, true);
                            break;
                        }
                    case 1:
                        vq9Var.j();
                        vq9Var.f();
                        break;
                    case 2:
                        LaunchActivity launchActivity2 = vq9Var.a;
                        vq9Var.j();
                        if (vq9Var.y0) {
                            if (!vq9Var.g()) {
                                if (!pm.S1()) {
                                    if (vq9Var.V == vq9Var.h()) {
                                        vq9Var.m(true, true);
                                    }
                                    launchActivity2.setRequestedOrientation(vq9Var.h() ? 6 : 1);
                                    break;
                                } else {
                                    vq9Var.m(true, true);
                                    break;
                                }
                            } else {
                                vq9Var.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                break;
                            }
                        }
                        break;
                    default:
                        vq9Var.j();
                        vb5.h1(vq9Var.getContext(), new gq9(vq9Var, (byte) 3), false, false);
                        break;
                }
            }
        });
        TextureView textureView = new TextureView(launchActivity);
        this.n = textureView;
        textureView.setSurfaceTextureListener(new ot5(this, (byte) 3));
        frameLayout.addView(textureView, f2i.e(-1, -1, 17));
        RadialProgressView radialProgressView = new RadialProgressView(launchActivity, null);
        this.w = radialProgressView;
        radialProgressView.setSize(pm.M(36.0f));
        radialProgressView.setProgressColor(-1);
        frameLayout.addView(radialProgressView, f2i.e(48, 48, 17));
        TextView textView = new TextView(launchActivity);
        this.x = textView;
        textView.setTextColor(im2.p(-1, jq7.h3));
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setVisibility(8);
        frameLayout.addView(textView, f2i.d(-1, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        uq9Var.addView(frameLayout);
        View view = new View(launchActivity);
        this.y = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{im2.p(-16777216, jq7.h3), im2.p(-16777216, jq7.m1), 0}));
        uq9Var.addView(view);
        View view2 = new View(launchActivity);
        this.H = view2;
        view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{im2.p(-16777216, jq7.h3), im2.p(-16777216, jq7.m1), 0}));
        uq9Var.addView(view2);
        sja sjaVar = new sja(launchActivity, e53Var);
        this.I = sjaVar;
        sjaVar.setOccupyStatusBar(false);
        sjaVar.setForceSkipTouches(true);
        sjaVar.setTitleColor(-1);
        sjaVar.setSubtitleColor(im2.p(-1, jq7.I2));
        sjaVar.d0(-1, false);
        sjaVar.c0(im2.p(-1, 42), false);
        sjaVar.setBackButtonImage(R.drawable.ic_ab_back);
        k25 k25Var = new k25();
        k25Var.a(-14933463);
        k25 k25Var2 = k25Var;
        if (Build.VERSION.SDK_INT >= 31) {
            sq9 sq9Var = new sq9(new jx8((Object) uq9Var, (byte) 21));
            this.s = sq9Var;
            k25Var2 = sq9Var;
        }
        pq9 pq9Var = new pq9(k25Var2, k25Var2, k25Var2);
        n15Var.i(uq9Var);
        pq9Var.j = n15Var;
        pq9Var.k = true;
        xr8 xr8Var = new xr8(this, z4 ? 1 : 0);
        en0 en0Var = new en0(e53Var);
        byte b2 = 22;
        en0Var.e = new jx8(xr8Var, b2);
        en0Var.f(0, 0);
        en0Var.e(0, 0);
        en0Var.d(0, 0);
        sjaVar.d0 = pq9Var;
        sjaVar.e0 = en0Var;
        sjaVar.C();
        bka bkaVar = new bka(launchActivity);
        this.N = bkaVar;
        bkaVar.setOnShownChanged(new rn0((byte) 25));
        sjaVar.setMenuOverlayProvider(new ph0(this, (byte) 6));
        yja E = sjaVar.E();
        E.a(1, R.drawable.msg_voice_pip).setContentDescription(md6.M0(2131754803, null));
        boolean W = lc2.W(jlbVar);
        zja a = E.a(2, R.drawable.ic_ab_other);
        this.P = a;
        a.setContentDescription(md6.M0(2131754834, null));
        this.Q = a.e(9, R.drawable.msg_link, md6.M0(2131742683, null));
        this.R = a.e(10, R.drawable.msg_edit, md6.M0(W ? 2131742831 : 2131742730, null));
        this.S = a.e(11, R.drawable.msg_voice_unmuted, md6.M0(2131742694, null));
        c8 e = a.e(12, R.drawable.msg_cancel, md6.M0(W ? 2131742827 : 2131742726, null));
        this.T = e;
        int u0 = eve.u0(eve.k7, e53Var);
        e.d(u0, u0);
        sjaVar.setActionBarMenuOnItemClick(new yk8(this, (byte) 18));
        uq9Var.addView(sjaVar);
        LinearLayout linearLayout = new LinearLayout(launchActivity);
        this.J = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        xr8 xr8Var2 = new xr8(this, z3 ? 1 : 0);
        en0 en0Var2 = new en0(e53Var);
        en0Var2.e = new jx8(xr8Var2, b2);
        en0Var2.f(0, 0);
        en0Var2.e(0, 0);
        en0Var2.d(0, 0);
        fg2 fg2Var = new fg2(launchActivity, R.drawable.msg_voiceshare, pq9Var, en0Var2, md6.M0(2131742783, null));
        this.K = fg2Var;
        final boolean z5 = z2 ? 1 : 0;
        fg2Var.setOnClickListener(new View.OnClickListener(this) { // from class: hq9
            public final /* synthetic */ vq9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = z5;
                vq9 vq9Var = this.b;
                switch (b22) {
                    case 0:
                        gq9 gq9Var = vq9Var.c0;
                        if (!vq9Var.g()) {
                            if (!vq9Var.W) {
                                vq9Var.m(true, true);
                                break;
                            } else {
                                vq9Var.k(!vq9Var.q0, true);
                                break;
                            }
                        } else if (!vq9Var.d0) {
                            vq9Var.d0 = true;
                            pm.i3(gq9Var, ViewConfiguration.getDoubleTapTimeout());
                            break;
                        } else {
                            vq9Var.d0 = false;
                            pm.r(gq9Var);
                            vq9Var.l(!vq9Var.Z, true);
                            break;
                        }
                    case 1:
                        vq9Var.j();
                        vq9Var.f();
                        break;
                    case 2:
                        LaunchActivity launchActivity2 = vq9Var.a;
                        vq9Var.j();
                        if (vq9Var.y0) {
                            if (!vq9Var.g()) {
                                if (!pm.S1()) {
                                    if (vq9Var.V == vq9Var.h()) {
                                        vq9Var.m(true, true);
                                    }
                                    launchActivity2.setRequestedOrientation(vq9Var.h() ? 6 : 1);
                                    break;
                                } else {
                                    vq9Var.m(true, true);
                                    break;
                                }
                            } else {
                                vq9Var.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                break;
                            }
                        }
                        break;
                    default:
                        vq9Var.j();
                        vb5.h1(vq9Var.getContext(), new gq9(vq9Var, (byte) 3), false, false);
                        break;
                }
            }
        });
        xr8 xr8Var3 = new xr8(this, z ? 1 : 0);
        en0 en0Var3 = new en0(e53Var);
        en0Var3.e = new jx8(xr8Var3, b2);
        en0Var3.f(0, 0);
        en0Var3.e(0, 0);
        en0Var3.d(0, 0);
        fg2 fg2Var2 = new fg2(launchActivity, R.drawable.voice_expand, pq9Var, en0Var3, md6.M0(2131742724, null));
        this.L = fg2Var2;
        final byte b3 = 2;
        fg2Var2.setOnClickListener(new View.OnClickListener(this) { // from class: hq9
            public final /* synthetic */ vq9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b3;
                vq9 vq9Var = this.b;
                switch (b22) {
                    case 0:
                        gq9 gq9Var = vq9Var.c0;
                        if (!vq9Var.g()) {
                            if (!vq9Var.W) {
                                vq9Var.m(true, true);
                                break;
                            } else {
                                vq9Var.k(!vq9Var.q0, true);
                                break;
                            }
                        } else if (!vq9Var.d0) {
                            vq9Var.d0 = true;
                            pm.i3(gq9Var, ViewConfiguration.getDoubleTapTimeout());
                            break;
                        } else {
                            vq9Var.d0 = false;
                            pm.r(gq9Var);
                            vq9Var.l(!vq9Var.Z, true);
                            break;
                        }
                    case 1:
                        vq9Var.j();
                        vq9Var.f();
                        break;
                    case 2:
                        LaunchActivity launchActivity2 = vq9Var.a;
                        vq9Var.j();
                        if (vq9Var.y0) {
                            if (!vq9Var.g()) {
                                if (!pm.S1()) {
                                    if (vq9Var.V == vq9Var.h()) {
                                        vq9Var.m(true, true);
                                    }
                                    launchActivity2.setRequestedOrientation(vq9Var.h() ? 6 : 1);
                                    break;
                                } else {
                                    vq9Var.m(true, true);
                                    break;
                                }
                            } else {
                                vq9Var.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                break;
                            }
                        }
                        break;
                    default:
                        vq9Var.j();
                        vb5.h1(vq9Var.getContext(), new gq9(vq9Var, (byte) 3), false, false);
                        break;
                }
            }
        });
        kq9 kq9Var = new kq9(im2.p(im2.l(eve.v0(null, eve.mh, false), -14933463), jq7.U2));
        en0 en0Var4 = new en0(e53Var);
        en0Var4.e = new jx8(kq9Var, b2);
        en0Var4.f(0, 0);
        en0Var4.e(0, 0);
        en0Var4.d(0, 0);
        fg2 fg2Var3 = new fg2(launchActivity, R.drawable.msg_voiceclose, pq9Var, en0Var4, md6.M0(2131742710, null));
        final byte b4 = 3;
        fg2Var3.setOnClickListener(new View.OnClickListener(this) { // from class: hq9
            public final /* synthetic */ vq9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b4;
                vq9 vq9Var = this.b;
                switch (b22) {
                    case 0:
                        gq9 gq9Var = vq9Var.c0;
                        if (!vq9Var.g()) {
                            if (!vq9Var.W) {
                                vq9Var.m(true, true);
                                break;
                            } else {
                                vq9Var.k(!vq9Var.q0, true);
                                break;
                            }
                        } else if (!vq9Var.d0) {
                            vq9Var.d0 = true;
                            pm.i3(gq9Var, ViewConfiguration.getDoubleTapTimeout());
                            break;
                        } else {
                            vq9Var.d0 = false;
                            pm.r(gq9Var);
                            vq9Var.l(!vq9Var.Z, true);
                            break;
                        }
                    case 1:
                        vq9Var.j();
                        vq9Var.f();
                        break;
                    case 2:
                        LaunchActivity launchActivity2 = vq9Var.a;
                        vq9Var.j();
                        if (vq9Var.y0) {
                            if (!vq9Var.g()) {
                                if (!pm.S1()) {
                                    if (vq9Var.V == vq9Var.h()) {
                                        vq9Var.m(true, true);
                                    }
                                    launchActivity2.setRequestedOrientation(vq9Var.h() ? 6 : 1);
                                    break;
                                } else {
                                    vq9Var.m(true, true);
                                    break;
                                }
                            } else {
                                vq9Var.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                break;
                            }
                        }
                        break;
                    default:
                        vq9Var.j();
                        vb5.h1(vq9Var.getContext(), new gq9(vq9Var, (byte) 3), false, false);
                        break;
                }
            }
        });
        linearLayout.addView(fg2Var, f2i.o(jq7.o1, 92));
        linearLayout.addView(fg2Var2, f2i.o(jq7.o1, 92));
        linearLayout.addView(fg2Var3, f2i.o(jq7.o1, 92));
        uq9Var.addView(linearLayout);
        UndoView undoView = new UndoView(launchActivity);
        this.M = undoView;
        uq9Var.addView(undoView, new FrameLayout.LayoutParams(-1, -2));
        uq9Var.addView(bkaVar, new FrameLayout.LayoutParams(-1, -1));
        mq9 mq9Var = new mq9(this);
        WeakHashMap weakHashMap = eqf.a;
        wpf.i(uq9Var, mq9Var);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z6 = sharedInstance != null && sharedInstance.getCallState() == 3;
        this.y0 = z6;
        this.A0 = z6 ? 1.0f : 0.0f;
        s();
    }

    public static int b(int i, Bitmap bitmap) {
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = i; i5 < i + 2; i5++) {
            for (int i6 = 0; i6 < 4; i6++) {
                int pixel = bitmap.getPixel(i6, i5);
                i2 += Color.red(pixel);
                i3 += Color.green(pixel);
                i4 += Color.blue(pixel);
            }
        }
        return Color.rgb(i2 / 8, i3 / 8, i4 / 8);
    }

    public static void o(bf bfVar) {
        bfVar.k(eve.v0(null, eve.dh, false));
        bfVar.show();
        bfVar.p(eve.v0(null, eve.Wg, false));
    }

    public final void a(float f) {
        this.r0 = f;
        int i = f <= 0.0f ? 4 : 0;
        sja sjaVar = this.I;
        sjaVar.setAlpha(f);
        sjaVar.setVisibility(i);
        LinearLayout linearLayout = this.J;
        linearLayout.setAlpha(f);
        linearLayout.setVisibility(i);
        float f2 = f * this.X;
        View view = this.y;
        view.setAlpha(f2);
        View view2 = this.H;
        view2.setAlpha(f2);
        view.setVisibility(f2 <= 0.0f ? 4 : 0);
        view2.setVisibility(f2 <= 0.0f ? 4 : 0);
    }

    public final AlertDialog$Builder c() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.e, getContext());
        alertDialog$Builder.a.M = eve.Yg;
        return alertDialog$Builder;
    }

    public final EditTextBoldCursor d(AlertDialog$Builder alertDialog$Builder, CharSequence charSequence) {
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(getContext());
        editTextBoldCursor.setBackgroundDrawable(eve.R(getContext()));
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i = eve.Wg;
        editTextBoldCursor.setTextColor(eve.v0(null, i, false));
        editTextBoldCursor.setHintTextColor(eve.v0(null, eve.Xg, false));
        editTextBoldCursor.setCursorColor(eve.v0(null, i, false));
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setGravity(51);
        editTextBoldCursor.setHint(charSequence);
        editTextBoldCursor.setCursorSize(pm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setPadding(0, pm.M(4.0f), 0, 0);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.addView(editTextBoldCursor, f2i.t(-1, 36, 51, 24, 6, 24, 12));
        alertDialog$Builder.n(linearLayout);
        return editTextBoldCursor;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String M0;
        int i3 = jq7.x2;
        jc2 jc2Var = this.c;
        if (i == i3) {
            if (jc2Var.b.id == ((Long) objArr[1]).longValue()) {
                if (jc2Var.b instanceof wwb) {
                    dismiss();
                    return;
                } else {
                    s();
                    return;
                }
            }
            return;
        }
        byte b = 0;
        if (i == jq7.V) {
            if (((nlb) objArr[0]).id == jc2Var.c) {
                s();
                return;
            }
            return;
        }
        if (i != jq7.O0) {
            if (i == jq7.E2 && VoIPService.getSharedInstance() == null) {
                dismiss();
                return;
            }
            return;
        }
        if (((Integer) objArr[0]).intValue() == 6) {
            String str = (String) objArr[1];
            boolean W = lc2.W(this.d);
            if ("GROUPCALL_PARTICIPANTS_TOO_MUCH".equals(str)) {
                M0 = md6.M0(W ? 2131742798 : 2131742665, null);
            } else if ("ANONYMOUS_CALLS_DISABLED".equals(str) || "GROUPCALL_ANONYMOUS_FORBIDDEN".equals(str)) {
                M0 = md6.M0(W ? 2131742824 : 2131742716, null);
            } else {
                M0 = b50.k(new StringBuilder(md6.M0(2131751028, null)), "\n", str);
            }
            AlertDialog$Builder c = c();
            bf bfVar = c.a;
            bfVar.V = md6.M0(2131742652, null);
            bfVar.X = M0;
            c.j(md6.M0(2131747363, null), null);
            c.i(new jq9(this, b));
            try {
                o(bfVar);
            } catch (Exception unused) {
            }
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        if (this.M0) {
            return;
        }
        this.M0 = true;
        pm.r(this.t0);
        byte b = 0;
        this.d0 = false;
        pm.r(this.c0);
        pm.r(this.P0);
        pm.r(this.Q0);
        pm.r(this.R0);
        v vVar = this.N0;
        if (vVar != null) {
            vVar.dismiss();
        }
        gq9 gq9Var = new gq9(this, b);
        uq9 uq9Var = this.f;
        vq9 vq9Var = uq9Var.S;
        vq9Var.K0 = true;
        vq9Var.u();
        if (vq9Var.W || uq9Var.getHeight() == 0) {
            uq9Var.animate().alpha(0.0f).setDuration(150L).withEndAction(gq9Var).start();
        } else {
            uq9Var.a(uq9Var.getHeight() - vq9Var.h0, 250L, gq9Var);
        }
    }

    public final void e() {
        this.N.a(false);
        this.r.i(null);
        this.M0 = true;
        pm.r(this.t0);
        this.d0 = false;
        pm.r(this.c0);
        pm.r(this.P0);
        pm.r(this.Q0);
        pm.r(this.R0);
        if (T0 == this) {
            T0 = null;
        }
        v();
        l5 l5Var = this.b;
        int i = l5Var.a;
        int i2 = l5Var.a;
        jq7.f(i).n(this, jq7.x2);
        jq7.f(i2).n(this, jq7.O0);
        jq7.f(i2).n(this, jq7.V);
        jq7.e().n(this, jq7.E2);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.unregisterStateListener(this);
        }
        gq9 gq9Var = this.O0;
        LaunchActivity launchActivity = this.a;
        launchActivity.d1.remove(gq9Var);
        launchActivity.setRequestedOrientation(-1);
        try {
            super.dismiss();
        } catch (Exception unused) {
        }
        vb5.s5 = false;
        jq7.e().k(jq7.G2, new Object[0]);
        ad5.k(launchActivity);
    }

    public final void f() {
        cvb cvbVar;
        if (this.d == null) {
            return;
        }
        l5 l5Var = this.b;
        int i = l5Var.a;
        int i2 = l5Var.a;
        rd7 w1 = rd7.w1(i);
        String K = lc2.K(false, this.d);
        if (lc2.t0(this.d)) {
            String r = TextUtils.isEmpty(K) ? null : tm6.r(w1.S2, "/", K, new StringBuilder());
            dke dkeVar = new dke();
            jc2 jc2Var = this.c;
            dkeVar.call = jc2Var.h(jc2Var.a);
            ConnectionsManager.getInstance(i2).sendRequest(dkeVar, new c87(this, r, (byte) 20));
            return;
        }
        if (!TextUtils.isEmpty(K)) {
            i(tm6.r(w1.S2, "/", K, new StringBuilder()), true);
            return;
        }
        nlb P0 = w1.P0(this.d.id);
        if (P0 != null && (cvbVar = P0.exported_invite) != null && !TextUtils.isEmpty(cvbVar.link)) {
            i(P0.exported_invite.link, true);
            return;
        }
        f9e f9eVar = new f9e();
        f9eVar.peer = rd7.o1(this.d);
        ConnectionsManager.getInstance(i2).sendRequest(f9eVar, new c87(this, P0, (byte) 21));
    }

    public final boolean g() {
        if (this.W) {
            return pm.S1() || this.V == h();
        }
        return false;
    }

    public final boolean h() {
        float f = this.w0;
        if (f <= 0.0f) {
            f = 1.7777778f;
        }
        return f >= 1.0f;
    }

    public final void i(String str, boolean z) {
        String str2;
        if (this.M0 || TextUtils.isEmpty(str) || this.N0 != null) {
            return;
        }
        byte b = 1;
        if (z) {
            str2 = md6.a0(null, null, lc2.W(this.d) ? 2131742826 : 2131742718, str);
        } else {
            str2 = str;
        }
        v vVar = new v(this, getContext(), str2, str);
        this.N0 = vVar;
        vVar.m2 = new i88(this, (byte) 19);
        vVar.setOnDismissListener(new jq9(this, b));
        this.N0.show();
    }

    public final void j() {
        gq9 gq9Var = this.t0;
        pm.r(gq9Var);
        if (this.W && this.q0 && !this.M0) {
            pm.i3(gq9Var, 3000L);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(boolean z, boolean z2) {
        pm.r(this.t0);
        if (!this.W) {
            z = true;
        }
        if (this.q0 != z) {
            this.q0 = z;
            if (!z) {
                this.N.a(false);
            }
            t();
        }
        ValueAnimator valueAnimator = this.s0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.s0 = null;
        }
        float f = z ? 1.0f : 0.0f;
        if (z2) {
            float f2 = this.r0;
            if (f2 != f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                this.s0 = ofFloat;
                ofFloat.setDuration(200L);
                this.s0.setInterpolator(q33.f);
                this.s0.addUpdateListener(new iq9(this, (byte) 2));
                this.s0.addListener(new qq9(this, (byte) 2));
                this.s0.start();
                if (z) {
                    return;
                }
                j();
                return;
            }
        }
        a(f);
        if (z) {
        }
    }

    public final void l(boolean z, boolean z2) {
        this.Z = z;
        ValueAnimator valueAnimator = this.b0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.b0 = null;
        }
        float f = z ? 1.0f : 0.0f;
        if (z2) {
            float f2 = this.a0;
            if (f2 != f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                this.b0 = ofFloat;
                ofFloat.setDuration(250L);
                this.b0.setInterpolator(q33.f);
                this.b0.addUpdateListener(new iq9(this, (byte) 3));
                this.b0.addListener(new qq9(this, (byte) 0));
                this.b0.start();
                return;
            }
        }
        if (this.a0 != f) {
            this.a0 = f;
            this.f.requestLayout();
        }
    }

    public final void m(boolean z, boolean z2) {
        if (this.W == z) {
            return;
        }
        this.W = z;
        byte b = 0;
        this.d0 = false;
        pm.r(this.c0);
        if (!z) {
            l(false, z2);
        }
        uq9 uq9Var = this.f;
        uq9Var.i();
        this.N.a(false);
        ValueAnimator valueAnimator = this.Y;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.Y = null;
        }
        float f = z ? 1.0f : 0.0f;
        if (!z2 || uq9Var.getWidth() <= 0) {
            n(f);
        } else {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.X, f);
            this.Y = ofFloat;
            ofFloat.setDuration(250L);
            this.Y.setInterpolator(q33.f);
            this.Y.addUpdateListener(new iq9(this, b));
            this.Y.addListener(new qq9(this, (byte) 1));
            this.Y.start();
        }
        k(true, false);
        r();
        t();
    }

    public final void n(float f) {
        this.X = f;
        this.I.i0();
        zm0 zm0Var = (zm0) this.K.c;
        zm0Var.updateColors();
        zm0Var.invalidateSelf();
        zm0 zm0Var2 = (zm0) this.L.c;
        zm0Var2.updateColors();
        zm0Var2.invalidateSelf();
        u();
        a(this.r0);
        uq9 uq9Var = this.f;
        uq9Var.requestLayout();
        uq9Var.invalidate();
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        bka bkaVar = this.N;
        if (bkaVar.L) {
            bkaVar.a(true);
        } else if (!this.W) {
            dismiss();
        } else {
            m(false, true);
            this.a.setRequestedOrientation(-1);
        }
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(R.style.DialogNoAnimation);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        uq9 uq9Var = this.f;
        setContentView(uq9Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 51;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.flags = (-2147286656) | i;
        attributes.softInputMode = 48;
        boolean z = i21.a;
        attributes.flags = i | (-2147278464);
        pm.j2();
        pm.m(attributes);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30) {
            attributes.setFitInsetsTypes(0);
        }
        window.setAttributes(attributes);
        uq9Var.setSystemUiVisibility(1792);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        if (i2 >= 29) {
            window.setNavigationBarContrastEnforced(false);
            window.setStatusBarContrastEnforced(false);
        }
        rfi.a(window);
        this.p0 = (this.a.getWindow().getDecorView().getSystemUiVisibility() & TLObject.FLAG_13) != 0;
        cla claVar = new cla(window.getDecorView());
        int i3 = Build.VERSION.SDK_INT;
        ufi qbgVar = i3 >= 35 ? new qbg(window, claVar) : i3 >= 30 ? new pbg(window, claVar) : i3 >= 26 ? new obg(window, claVar) : new nbg(window, claVar);
        qbgVar.d();
        qbgVar.f();
        t();
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onStateChanged(int i) {
        if (i == 11) {
            dismiss();
        } else {
            p();
        }
    }

    public final void p() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        byte b = 1;
        boolean z = this.x0 || (sharedInstance != null && sharedInstance.getCallState() == 3);
        if (this.y0 != z) {
            this.y0 = z;
            ValueAnimator valueAnimator = this.B0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.A0, z ? 1.0f : 0.0f);
            this.B0 = ofFloat;
            ofFloat.setDuration(300L);
            this.B0.addUpdateListener(new iq9(this, b));
            this.B0.start();
        }
        r();
    }

    public final void q() {
        if (this.M0) {
            return;
        }
        jc2 jc2Var = this.c;
        boolean z = jc2Var.w;
        c8 c8Var = this.S;
        if (!z) {
            c8Var.setSubtext(null);
        } else {
            c8Var.setSubtext(pm.h0(ConnectionsManager.getInstance(this.b.a).getCurrentTime() - jc2Var.b.record_start_date, false, false));
            pm.i3(this.R0, 1000L);
        }
    }

    public final void r() {
        boolean g = g();
        int i = g ? R.drawable.voice_minimize : R.drawable.voice_expand;
        String M0 = md6.M0(!this.y0 ? 2131742738 : g ? 2131742706 : 2131742724, null);
        fg2 fg2Var = this.L;
        ((ImageView) fg2Var.b).setImageResource(i);
        ((TextView) fg2Var.d).setText(M0);
        fg2Var.setContentDescription(M0);
        boolean z = this.y0;
        ((ImageView) fg2Var.b).setEnabled(z);
        fg2Var.setAlpha(z ? 1.0f : 0.5f);
    }

    public final void s() {
        String str;
        rd7 w1 = rd7.w1(this.b.a);
        jc2 jc2Var = this.c;
        jlb O0 = w1.O0(Long.valueOf(jc2Var.c));
        if (O0 != null) {
            this.d = O0;
        }
        if (TextUtils.isEmpty(jc2Var.b.title)) {
            jlb jlbVar = this.d;
            str = jlbVar != null ? jlbVar.title : "";
        } else {
            str = jc2Var.b.title;
        }
        sja sjaVar = this.I;
        if (!TextUtils.equals(sjaVar.getTitle(), str)) {
            sjaVar.setTitle(str);
        }
        if (sjaVar.getTitleTextView() != null && (sjaVar.getTitleTextView().getRightDrawable() == null || this.z0 != jc2Var.w)) {
            this.z0 = jc2Var.w;
            sjaVar.getTitleTextView().i(null);
            sjaVar.getTitleTextView().i(this.O);
        }
        boolean z = false;
        sjaVar.setSubtitle(md6.G(jc2Var.b.participants_count, "ViewersWatching", new Object[0]));
        boolean w = lc2.w(14, this.d);
        boolean z2 = lc2.t0(this.d) || lc2.y(3, this.d);
        this.Q.setVisibility(z2 ? 0 : 8);
        this.R.setVisibility(w ? 0 : 8);
        int i = w ? 0 : 8;
        c8 c8Var = this.S;
        c8Var.setVisibility(i);
        this.T.setVisibility(w ? 0 : 8);
        this.P.setVisibility((w || z2) ? 0 : 8);
        c8Var.setText(md6.M0(jc2Var.w ? 2131742669 : 2131742694, null));
        if (lc2.t0(this.d) || (lc2.N(this.d) && lc2.w(3, this.d))) {
            z = true;
        }
        fg2 fg2Var = this.K;
        ((ImageView) fg2Var.b).setEnabled(z);
        fg2Var.setAlpha(z ? 1.0f : 0.5f);
        pm.r(this.R0);
        q();
        p();
    }

    @Override // android.app.Dialog
    public final void show() {
        bh8 bh8Var;
        super.show();
        l5 l5Var = this.b;
        jq7.f(l5Var.a).a(this, jq7.x2);
        jq7.f(l5Var.a).a(this, jq7.O0);
        jq7.f(l5Var.a).a(this, jq7.V);
        jq7.e().a(this, jq7.E2);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.registerStateListener(this);
        }
        this.a.d1.add(this.O0);
        ar9 ar9Var = ar9.w;
        if (ar9Var != null && (bh8Var = ar9Var.a) != null && bh8Var.g()) {
            ar9 ar9Var2 = ar9.w;
            if (ar9Var2.a != null) {
                zg8 zg8Var = ar9Var2.e;
                ar9Var2.e = null;
                ar9Var2.b.a = null;
                ar9Var2.a.a(new qe9(ar9Var2, zg8Var, (byte) 4));
                pm.h3(new ph6((byte) 24));
            }
        }
        vb5.s5 = true;
        jq7.e().k(jq7.G2, new Object[0]);
        ad5.k(this.a);
        this.f.R = true;
        v();
        s();
        pm.i3(this.P0, 15000L);
        pm.i3(this.Q0, 2000L);
    }

    public final void t() {
        Window window = getWindow();
        if (window == null) {
            return;
        }
        cla claVar = new cla(window.getDecorView());
        int i = Build.VERSION.SDK_INT;
        ufi qbgVar = i >= 35 ? new qbg(window, claVar) : i >= 30 ? new pbg(window, claVar) : i >= 26 ? new obg(window, claVar) : new nbg(window, claVar);
        qbgVar.e(!this.W && this.p0 && this.f.g() > this.U.b / 2);
        if (!g() || this.q0) {
            qbgVar.g();
        } else {
            qbgVar.a();
        }
    }

    public final void u() {
        boolean z;
        View findViewById;
        if (!this.M0 && !this.K0) {
            uq9 uq9Var = this.f;
            if (uq9Var.isShown() && uq9Var.getAlpha() >= 1.0f && uq9Var.getTranslationY() == 0.0f && (this.X >= 1.0f || uq9Var.g() <= 0)) {
                z = true;
                if (z != this.J0 || (findViewById = this.a.findViewById(android.R.id.content)) == null) {
                }
                this.J0 = z;
                findViewById.setVisibility(z ? 4 : 0);
                return;
            }
        }
        z = false;
        if (z != this.J0) {
        }
    }

    public final void v() {
        u();
        boolean z = (this.u0 == null || this.L0 || this.M0 || !this.f.isShown()) ? false : true;
        if (z != this.v0) {
            if (z) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    this.v0 = true;
                    sharedInstance.setRtmpStreamVideoOutput(this.S0, null);
                    return;
                }
                return;
            }
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (!this.v0 || sharedInstance2 == null) {
                this.v0 = false;
            } else {
                this.v0 = false;
                sharedInstance2.setRtmpStreamVideoOutput(null, null);
            }
        }
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onAudioSettingsChanged() {
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onCameraFirstFrameAvailable() {
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onCameraSwitch(boolean z) {
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onScreenOnChange(boolean z) {
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onSignalBarsCountChanged(int i) {
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onVideoAvailableChange(boolean z) {
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onMediaStateUpdated(int i, int i2) {
    }
}
