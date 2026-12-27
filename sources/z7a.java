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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class z7a extends Dialog implements m28, VoIPService.StateListener {
    public static z7a T0;
    public float A0;
    public ValueAnimator B0;
    public int C0;
    public int D0;
    public int E0;
    public int F0;
    public int G0;
    public final View H;
    public int H0;
    public final o3b I;
    public long I0;
    public final LinearLayout J;
    public boolean J0;
    public final yk2 K;
    public boolean K0;
    public final yk2 L;
    public boolean L0;
    public final UndoView M;
    public boolean M0;
    public final x3b N;
    public u7a N0;
    public final r23 O;
    public final g7a O0;
    public final v3b P;
    public final g7a P0;
    public final c8 Q;
    public final g7a Q0;
    public final c8 R;
    public final g7a R0;
    public final c8 S;
    public final o7a S0;
    public final c8 T;
    public r26 U;
    public boolean V;
    public boolean W;
    public float X;
    public ValueAnimator Y;
    public boolean Z;
    public final LaunchActivity a;
    public float a0;
    public final k5 b;
    public ValueAnimator b0;
    public final vg2 c;
    public final g7a c0;
    public TLRPC.Chat d;
    public boolean d0;
    public final ta3 e;
    public float e0;
    public final y7a f;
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
    public a8b o0;
    public boolean p0;
    public boolean q0;
    public final da5 r;
    public float r0;
    public final w7a s;
    public ValueAnimator s0;
    public final g7a t0;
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
    public z7a(LaunchActivity launchActivity, k5 k5Var, vg2 vg2Var, TLRPC.Chat chat) {
        super(launchActivity, R.style.TransparentDialog);
        ta3 ta3Var = new ta3();
        this.e = ta3Var;
        da5 da5Var = new da5();
        this.r = da5Var;
        this.O = new r23(this);
        this.U = r26.e;
        this.c0 = new g7a(this, (byte) 6);
        this.k0 = an.M(5.0f);
        boolean z = true;
        boolean z2 = true;
        boolean z3 = true;
        boolean z4 = true;
        this.q0 = true;
        this.r0 = 1.0f;
        this.t0 = new g7a(this, (byte) 7);
        this.I0 = -1L;
        this.O0 = new g7a(this, true ? 1 : 0);
        this.P0 = new g7a(this, (byte) 2);
        this.Q0 = new g7a(this, (byte) 3);
        this.R0 = new g7a(this, (byte) 4);
        this.S0 = new o7a(this);
        this.a = launchActivity;
        this.b = k5Var;
        this.c = vg2Var;
        this.d = chat;
        ArrayList arrayList = vg2Var.f;
        final byte b = 0;
        if (!arrayList.isEmpty() && ((wg2) arrayList.get(0)).c > 0.0f) {
            this.w0 = ((wg2) arrayList.get(0)).c;
        }
        y7a y7aVar = new y7a(this, launchActivity);
        this.f = y7aVar;
        FrameLayout frameLayout = new FrameLayout(launchActivity);
        this.h = frameLayout;
        frameLayout.setBackgroundColor(-16777216);
        frameLayout.setOutlineProvider(new p7a(this));
        frameLayout.setClipToOutline(true);
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: h7a
            public final /* synthetic */ z7a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                z7a z7aVar = this.b;
                switch (b2) {
                    case 0:
                        g7a g7aVar = z7aVar.c0;
                        if (!z7aVar.g()) {
                            if (!z7aVar.W) {
                                z7aVar.m(true, true);
                                break;
                            } else {
                                z7aVar.k(!z7aVar.q0, true);
                                break;
                            }
                        } else if (!z7aVar.d0) {
                            z7aVar.d0 = true;
                            an.i3(g7aVar, ViewConfiguration.getDoubleTapTimeout());
                            break;
                        } else {
                            z7aVar.d0 = false;
                            an.r(g7aVar);
                            z7aVar.l(!z7aVar.Z, true);
                            break;
                        }
                    case 1:
                        z7aVar.j();
                        z7aVar.f();
                        break;
                    case 2:
                        LaunchActivity launchActivity2 = z7aVar.a;
                        z7aVar.j();
                        if (z7aVar.y0) {
                            if (!z7aVar.g()) {
                                if (!an.S1()) {
                                    if (z7aVar.V == z7aVar.h()) {
                                        z7aVar.m(true, true);
                                    }
                                    launchActivity2.setRequestedOrientation(z7aVar.h() ? 6 : 1);
                                    break;
                                } else {
                                    z7aVar.m(true, true);
                                    break;
                                }
                            } else {
                                z7aVar.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                break;
                            }
                        }
                        break;
                    default:
                        z7aVar.j();
                        nl5.h1(z7aVar.getContext(), new g7a(z7aVar, (byte) 5), false, false);
                        break;
                }
            }
        });
        TextureView textureView = new TextureView(launchActivity);
        this.n = textureView;
        textureView.setSurfaceTextureListener(new q7a(this));
        frameLayout.addView(textureView, hyg.e(-1, -1, 17));
        RadialProgressView radialProgressView = new RadialProgressView(launchActivity, null);
        this.w = radialProgressView;
        radialProgressView.setSize(an.M(36.0f));
        radialProgressView.setProgressColor(-1);
        frameLayout.addView(radialProgressView, hyg.e(48, 48, 17));
        TextView textView = new TextView(launchActivity);
        this.x = textView;
        textView.setTextColor(fr2.p(-1, q28.h3));
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setVisibility(8);
        frameLayout.addView(textView, hyg.d(-1, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        y7aVar.addView(frameLayout);
        View view = new View(launchActivity);
        this.y = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{fr2.p(-16777216, q28.h3), fr2.p(-16777216, q28.m1), 0}));
        y7aVar.addView(view);
        View view2 = new View(launchActivity);
        this.H = view2;
        view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{fr2.p(-16777216, q28.h3), fr2.p(-16777216, q28.m1), 0}));
        y7aVar.addView(view2);
        o3b o3bVar = new o3b(launchActivity, ta3Var);
        this.I = o3bVar;
        o3bVar.setOccupyStatusBar(false);
        o3bVar.setForceSkipTouches(true);
        o3bVar.setTitleColor(-1);
        o3bVar.setSubtitleColor(fr2.p(-1, q28.I2));
        o3bVar.d0(-1, false);
        o3bVar.c0(fr2.p(-1, 42), false);
        o3bVar.setBackButtonImage(R.drawable.ic_ab_back);
        ab5 ab5Var = new ab5();
        ab5Var.a(-14933463);
        ab5 ab5Var2 = ab5Var;
        if (Build.VERSION.SDK_INT >= 31) {
            w7a w7aVar = new w7a(new uj9((Object) y7aVar, (byte) 15));
            this.s = w7aVar;
            ab5Var2 = w7aVar;
        }
        r7a r7aVar = new r7a(ab5Var2, ab5Var2, ab5Var2);
        da5Var.i(y7aVar);
        r7aVar.j = da5Var;
        r7aVar.k = true;
        x59 x59Var = new x59(this, z4 ? 1 : 0);
        jo0 jo0Var = new jo0(ta3Var);
        byte b2 = 16;
        jo0Var.e = new uj9(x59Var, b2);
        jo0Var.f(0, 0);
        jo0Var.e(0, 0);
        jo0Var.d(0, 0);
        o3bVar.d0 = r7aVar;
        o3bVar.e0 = jo0Var;
        o3bVar.C();
        x3b x3bVar = new x3b(launchActivity);
        this.N = x3bVar;
        x3bVar.setOnShownChanged(new wo0((byte) 24));
        o3bVar.setMenuOverlayProvider(new pi0(this, (byte) 6));
        u3b E = o3bVar.E();
        E.a(1, R.drawable.msg_voice_pip).setContentDescription(oo6.M0(2131754803, null));
        boolean W = xg2.W(chat);
        v3b a = E.a(2, R.drawable.ic_ab_other);
        this.P = a;
        a.setContentDescription(oo6.M0(2131754834, null));
        this.Q = a.e(9, R.drawable.msg_link, oo6.M0(2131742782, null));
        this.R = a.e(10, R.drawable.msg_edit, oo6.M0(W ? 2131742930 : 2131742829, null));
        this.S = a.e(11, R.drawable.msg_voice_unmuted, oo6.M0(2131742793, null));
        c8 e = a.e(12, R.drawable.msg_cancel, oo6.M0(W ? 2131742926 : 2131742825, null));
        this.T = e;
        int u0 = fqd.u0(fqd.k7, ta3Var);
        e.d(u0, u0);
        o3bVar.setActionBarMenuOnItemClick(new s7a(this));
        y7aVar.addView(o3bVar);
        LinearLayout linearLayout = new LinearLayout(launchActivity);
        this.J = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        x59 x59Var2 = new x59(this, z3 ? 1 : 0);
        jo0 jo0Var2 = new jo0(ta3Var);
        jo0Var2.e = new uj9(x59Var2, b2);
        jo0Var2.f(0, 0);
        jo0Var2.e(0, 0);
        jo0Var2.d(0, 0);
        yk2 yk2Var = new yk2(launchActivity, R.drawable.msg_voiceshare, r7aVar, jo0Var2, oo6.M0(2131742882, null));
        this.K = yk2Var;
        final boolean z5 = z2 ? 1 : 0;
        yk2Var.setOnClickListener(new View.OnClickListener(this) { // from class: h7a
            public final /* synthetic */ z7a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = z5;
                z7a z7aVar = this.b;
                switch (b22) {
                    case 0:
                        g7a g7aVar = z7aVar.c0;
                        if (!z7aVar.g()) {
                            if (!z7aVar.W) {
                                z7aVar.m(true, true);
                                break;
                            } else {
                                z7aVar.k(!z7aVar.q0, true);
                                break;
                            }
                        } else if (!z7aVar.d0) {
                            z7aVar.d0 = true;
                            an.i3(g7aVar, ViewConfiguration.getDoubleTapTimeout());
                            break;
                        } else {
                            z7aVar.d0 = false;
                            an.r(g7aVar);
                            z7aVar.l(!z7aVar.Z, true);
                            break;
                        }
                    case 1:
                        z7aVar.j();
                        z7aVar.f();
                        break;
                    case 2:
                        LaunchActivity launchActivity2 = z7aVar.a;
                        z7aVar.j();
                        if (z7aVar.y0) {
                            if (!z7aVar.g()) {
                                if (!an.S1()) {
                                    if (z7aVar.V == z7aVar.h()) {
                                        z7aVar.m(true, true);
                                    }
                                    launchActivity2.setRequestedOrientation(z7aVar.h() ? 6 : 1);
                                    break;
                                } else {
                                    z7aVar.m(true, true);
                                    break;
                                }
                            } else {
                                z7aVar.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                break;
                            }
                        }
                        break;
                    default:
                        z7aVar.j();
                        nl5.h1(z7aVar.getContext(), new g7a(z7aVar, (byte) 5), false, false);
                        break;
                }
            }
        });
        x59 x59Var3 = new x59(this, z ? 1 : 0);
        jo0 jo0Var3 = new jo0(ta3Var);
        jo0Var3.e = new uj9(x59Var3, b2);
        jo0Var3.f(0, 0);
        jo0Var3.e(0, 0);
        jo0Var3.d(0, 0);
        yk2 yk2Var2 = new yk2(launchActivity, R.drawable.voice_expand, r7aVar, jo0Var3, oo6.M0(2131742823, null));
        this.L = yk2Var2;
        final byte b3 = 2;
        yk2Var2.setOnClickListener(new View.OnClickListener(this) { // from class: h7a
            public final /* synthetic */ z7a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b3;
                z7a z7aVar = this.b;
                switch (b22) {
                    case 0:
                        g7a g7aVar = z7aVar.c0;
                        if (!z7aVar.g()) {
                            if (!z7aVar.W) {
                                z7aVar.m(true, true);
                                break;
                            } else {
                                z7aVar.k(!z7aVar.q0, true);
                                break;
                            }
                        } else if (!z7aVar.d0) {
                            z7aVar.d0 = true;
                            an.i3(g7aVar, ViewConfiguration.getDoubleTapTimeout());
                            break;
                        } else {
                            z7aVar.d0 = false;
                            an.r(g7aVar);
                            z7aVar.l(!z7aVar.Z, true);
                            break;
                        }
                    case 1:
                        z7aVar.j();
                        z7aVar.f();
                        break;
                    case 2:
                        LaunchActivity launchActivity2 = z7aVar.a;
                        z7aVar.j();
                        if (z7aVar.y0) {
                            if (!z7aVar.g()) {
                                if (!an.S1()) {
                                    if (z7aVar.V == z7aVar.h()) {
                                        z7aVar.m(true, true);
                                    }
                                    launchActivity2.setRequestedOrientation(z7aVar.h() ? 6 : 1);
                                    break;
                                } else {
                                    z7aVar.m(true, true);
                                    break;
                                }
                            } else {
                                z7aVar.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                break;
                            }
                        }
                        break;
                    default:
                        z7aVar.j();
                        nl5.h1(z7aVar.getContext(), new g7a(z7aVar, (byte) 5), false, false);
                        break;
                }
            }
        });
        j7a j7aVar = new j7a(fr2.p(fr2.l(fqd.v0(null, fqd.mh, false), -14933463), q28.U2));
        jo0 jo0Var4 = new jo0(ta3Var);
        jo0Var4.e = new uj9(j7aVar, b2);
        jo0Var4.f(0, 0);
        jo0Var4.e(0, 0);
        jo0Var4.d(0, 0);
        yk2 yk2Var3 = new yk2(launchActivity, R.drawable.msg_voiceclose, r7aVar, jo0Var4, oo6.M0(2131742809, null));
        final byte b4 = 3;
        yk2Var3.setOnClickListener(new View.OnClickListener(this) { // from class: h7a
            public final /* synthetic */ z7a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b4;
                z7a z7aVar = this.b;
                switch (b22) {
                    case 0:
                        g7a g7aVar = z7aVar.c0;
                        if (!z7aVar.g()) {
                            if (!z7aVar.W) {
                                z7aVar.m(true, true);
                                break;
                            } else {
                                z7aVar.k(!z7aVar.q0, true);
                                break;
                            }
                        } else if (!z7aVar.d0) {
                            z7aVar.d0 = true;
                            an.i3(g7aVar, ViewConfiguration.getDoubleTapTimeout());
                            break;
                        } else {
                            z7aVar.d0 = false;
                            an.r(g7aVar);
                            z7aVar.l(!z7aVar.Z, true);
                            break;
                        }
                    case 1:
                        z7aVar.j();
                        z7aVar.f();
                        break;
                    case 2:
                        LaunchActivity launchActivity2 = z7aVar.a;
                        z7aVar.j();
                        if (z7aVar.y0) {
                            if (!z7aVar.g()) {
                                if (!an.S1()) {
                                    if (z7aVar.V == z7aVar.h()) {
                                        z7aVar.m(true, true);
                                    }
                                    launchActivity2.setRequestedOrientation(z7aVar.h() ? 6 : 1);
                                    break;
                                } else {
                                    z7aVar.m(true, true);
                                    break;
                                }
                            } else {
                                z7aVar.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                break;
                            }
                        }
                        break;
                    default:
                        z7aVar.j();
                        nl5.h1(z7aVar.getContext(), new g7a(z7aVar, (byte) 5), false, false);
                        break;
                }
            }
        });
        linearLayout.addView(yk2Var, hyg.o(q28.o1, 92));
        linearLayout.addView(yk2Var2, hyg.o(q28.o1, 92));
        linearLayout.addView(yk2Var3, hyg.o(q28.o1, 92));
        y7aVar.addView(linearLayout);
        UndoView undoView = new UndoView(launchActivity);
        this.M = undoView;
        y7aVar.addView(undoView, new FrameLayout.LayoutParams(-1, -2));
        y7aVar.addView(x3bVar, new FrameLayout.LayoutParams(-1, -1));
        m7a m7aVar = new m7a(this);
        WeakHashMap weakHashMap = dme.a;
        vle.i(y7aVar, m7aVar);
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

    public static void o(df dfVar) {
        dfVar.k(fqd.v0(null, fqd.dh, false));
        dfVar.show();
        dfVar.p(fqd.v0(null, fqd.Wg, false));
    }

    public final void a(float f) {
        this.r0 = f;
        int i = f <= 0.0f ? 4 : 0;
        o3b o3bVar = this.I;
        o3bVar.setAlpha(f);
        o3bVar.setVisibility(i);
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
        alertDialog$Builder.a.M = fqd.Yg;
        return alertDialog$Builder;
    }

    public final EditTextBoldCursor d(AlertDialog$Builder alertDialog$Builder, CharSequence charSequence) {
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(getContext());
        editTextBoldCursor.setBackgroundDrawable(fqd.R(getContext()));
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i = fqd.Wg;
        editTextBoldCursor.setTextColor(fqd.v0(null, i, false));
        editTextBoldCursor.setHintTextColor(fqd.v0(null, fqd.Xg, false));
        editTextBoldCursor.setCursorColor(fqd.v0(null, i, false));
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setGravity(51);
        editTextBoldCursor.setHint(charSequence);
        editTextBoldCursor.setCursorSize(an.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setPadding(0, an.M(4.0f), 0, 0);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.addView(editTextBoldCursor, hyg.t(-1, 36, 51, 24, 6, 24, 12));
        alertDialog$Builder.n(linearLayout);
        return editTextBoldCursor;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String M0;
        int i3 = q28.x2;
        byte b = 1;
        vg2 vg2Var = this.c;
        if (i == i3) {
            if (vg2Var.b.id == ((Long) objArr[1]).longValue()) {
                if (vg2Var.b instanceof TLRPC.TL_groupCallDiscarded) {
                    dismiss();
                    return;
                } else {
                    s();
                    return;
                }
            }
            return;
        }
        if (i == q28.V) {
            if (((TLRPC.ChatFull) objArr[0]).id == vg2Var.c) {
                s();
                return;
            }
            return;
        }
        if (i != q28.O0) {
            if (i == q28.E2 && VoIPService.getSharedInstance() == null) {
                dismiss();
                return;
            }
            return;
        }
        if (((Integer) objArr[0]).intValue() == 6) {
            String str = (String) objArr[1];
            boolean W = xg2.W(this.d);
            if ("GROUPCALL_PARTICIPANTS_TOO_MUCH".equals(str)) {
                M0 = oo6.M0(W ? 2131742897 : 2131742764, null);
            } else if ("ANONYMOUS_CALLS_DISABLED".equals(str) || "GROUPCALL_ANONYMOUS_FORBIDDEN".equals(str)) {
                M0 = oo6.M0(W ? 2131742923 : 2131742815, null);
            } else {
                M0 = w50.k(new StringBuilder(oo6.M0(2131751028, null)), "\n", str);
            }
            AlertDialog$Builder c = c();
            df dfVar = c.a;
            dfVar.V = oo6.M0(2131742751, null);
            dfVar.X = M0;
            c.j(oo6.M0(2131747396, null), null);
            c.i(new k7a(this, b));
            try {
                o(dfVar);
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
        an.r(this.t0);
        byte b = 0;
        this.d0 = false;
        an.r(this.c0);
        an.r(this.P0);
        an.r(this.Q0);
        an.r(this.R0);
        u7a u7aVar = this.N0;
        if (u7aVar != null) {
            u7aVar.dismiss();
        }
        g7a g7aVar = new g7a(this, b);
        y7a y7aVar = this.f;
        z7a z7aVar = y7aVar.S;
        z7aVar.K0 = true;
        z7aVar.u();
        if (z7aVar.W || y7aVar.getHeight() == 0) {
            y7aVar.animate().alpha(0.0f).setDuration(150L).withEndAction(g7aVar).start();
        } else {
            y7aVar.a(y7aVar.getHeight() - z7aVar.h0, 250L, g7aVar);
        }
    }

    public final void e() {
        this.N.a(false);
        this.r.i(null);
        this.M0 = true;
        an.r(this.t0);
        this.d0 = false;
        an.r(this.c0);
        an.r(this.P0);
        an.r(this.Q0);
        an.r(this.R0);
        if (T0 == this) {
            T0 = null;
        }
        v();
        k5 k5Var = this.b;
        int i = k5Var.a;
        int i2 = k5Var.a;
        q28.f(i).n(this, q28.x2);
        q28.f(i2).n(this, q28.O0);
        q28.f(i2).n(this, q28.V);
        q28.e().n(this, q28.E2);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.unregisterStateListener(this);
        }
        g7a g7aVar = this.O0;
        LaunchActivity launchActivity = this.a;
        launchActivity.d1.remove(g7aVar);
        launchActivity.setRequestedOrientation(-1);
        try {
            super.dismiss();
        } catch (Exception unused) {
        }
        nl5.s5 = false;
        q28.e().k(q28.G2, new Object[0]);
        um5.k(launchActivity);
    }

    public final void f() {
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        if (this.d == null) {
            return;
        }
        k5 k5Var = this.b;
        int i = k5Var.a;
        int i2 = k5Var.a;
        wp7 w1 = wp7.w1(i);
        String K = xg2.K(this.d, false);
        if (xg2.t0(this.d)) {
            String p = TextUtils.isEmpty(K) ? null : cz6.p(w1.S2, "/", K, new StringBuilder());
            ped pedVar = new ped();
            vg2 vg2Var = this.c;
            pedVar.call = vg2Var.h(vg2Var.a);
            ConnectionsManager.getInstance(i2).sendRequest(pedVar, new tn7(this, p, (byte) 19));
            return;
        }
        if (!TextUtils.isEmpty(K)) {
            i(cz6.p(w1.S2, "/", K, new StringBuilder()), true);
            return;
        }
        TLRPC.ChatFull P0 = w1.P0(this.d.id);
        if (P0 != null && (tL_chatInviteExported = P0.exported_invite) != null && !TextUtils.isEmpty(tL_chatInviteExported.link)) {
            i(P0.exported_invite.link, true);
            return;
        }
        u3d u3dVar = new u3d();
        u3dVar.peer = wp7.p1(this.d);
        ConnectionsManager.getInstance(i2).sendRequest(u3dVar, new tn7(this, P0, (byte) 20));
    }

    public final boolean g() {
        if (this.W) {
            return an.S1() || this.V == h();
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
        byte b = 0;
        if (z) {
            str2 = oo6.a0(null, null, xg2.W(this.d) ? 2131742925 : 2131742817, str);
        } else {
            str2 = str;
        }
        u7a u7aVar = new u7a(this, getContext(), str2, str);
        this.N0 = u7aVar;
        u7aVar.m2 = new d79(this, (byte) 10);
        u7aVar.setOnDismissListener(new k7a(this, b));
        this.N0.show();
    }

    public final void j() {
        g7a g7aVar = this.t0;
        an.r(g7aVar);
        if (this.W && this.q0 && !this.M0) {
            an.i3(g7aVar, 3000L);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(boolean z, boolean z2) {
        an.r(this.t0);
        byte b = 1;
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
                this.s0.setInterpolator(c93.f);
                this.s0.addUpdateListener(new i7a(this, b));
                this.s0.addListener(new t7a(this, (byte) 2));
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
                this.b0.setInterpolator(c93.f);
                this.b0.addUpdateListener(new i7a(this, (byte) 2));
                this.b0.addListener(new t7a(this, (byte) 0));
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
        an.r(this.c0);
        if (!z) {
            l(false, z2);
        }
        y7a y7aVar = this.f;
        y7aVar.i();
        this.N.a(false);
        ValueAnimator valueAnimator = this.Y;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.Y = null;
        }
        float f = z ? 1.0f : 0.0f;
        if (!z2 || y7aVar.getWidth() <= 0) {
            n(f);
        } else {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.X, f);
            this.Y = ofFloat;
            ofFloat.setDuration(250L);
            this.Y.setInterpolator(c93.f);
            this.Y.addUpdateListener(new i7a(this, b));
            this.Y.addListener(new t7a(this, (byte) 1));
            this.Y.start();
        }
        k(true, false);
        r();
        t();
    }

    public final void n(float f) {
        this.X = f;
        this.I.i0();
        eo0 eo0Var = (eo0) this.K.c;
        eo0Var.updateColors();
        eo0Var.invalidateSelf();
        eo0 eo0Var2 = (eo0) this.L.c;
        eo0Var2.updateColors();
        eo0Var2.invalidateSelf();
        u();
        a(this.r0);
        y7a y7aVar = this.f;
        y7aVar.requestLayout();
        y7aVar.invalidate();
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        x3b x3bVar = this.N;
        if (x3bVar.L) {
            x3bVar.a(true);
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
        y7a y7aVar = this.f;
        setContentView(y7aVar, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 51;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.flags = (-2147286656) | i;
        attributes.softInputMode = 48;
        boolean z = z31.a;
        attributes.flags = i | (-2147278464);
        an.j2();
        an.m(attributes);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30) {
            attributes.setFitInsetsTypes(0);
        }
        window.setAttributes(attributes);
        y7aVar.setSystemUiVisibility(1792);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        if (i2 >= 29) {
            window.setNavigationBarContrastEnforced(false);
            window.setStatusBarContrastEnforced(false);
        }
        w9h.a(window);
        this.p0 = (this.a.getWindow().getDecorView().getSystemUiVisibility() & TLObject.FLAG_13) != 0;
        h8a h8aVar = new h8a(window.getDecorView());
        int i3 = Build.VERSION.SDK_INT;
        z9h l8fVar = i3 >= 35 ? new l8f(window, h8aVar) : i3 >= 30 ? new k8f(window, h8aVar) : i3 >= 26 ? new j8f(window, h8aVar) : new i8f(window, h8aVar);
        l8fVar.d();
        l8fVar.f();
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
        byte b = 3;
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
            this.B0.addUpdateListener(new i7a(this, b));
            this.B0.start();
        }
        r();
    }

    public final void q() {
        if (this.M0) {
            return;
        }
        vg2 vg2Var = this.c;
        boolean z = vg2Var.w;
        c8 c8Var = this.S;
        if (!z) {
            c8Var.setSubtext(null);
        } else {
            c8Var.setSubtext(an.h0(ConnectionsManager.getInstance(this.b.a).getCurrentTime() - vg2Var.b.record_start_date, false, false));
            an.i3(this.R0, 1000L);
        }
    }

    public final void r() {
        boolean g = g();
        int i = g ? R.drawable.voice_minimize : R.drawable.voice_expand;
        String M0 = oo6.M0(!this.y0 ? 2131742837 : g ? 2131742805 : 2131742823, null);
        yk2 yk2Var = this.L;
        ((ImageView) yk2Var.b).setImageResource(i);
        ((TextView) yk2Var.d).setText(M0);
        yk2Var.setContentDescription(M0);
        boolean z = this.y0;
        ((ImageView) yk2Var.b).setEnabled(z);
        yk2Var.setAlpha(z ? 1.0f : 0.5f);
    }

    public final void s() {
        String str;
        wp7 w1 = wp7.w1(this.b.a);
        vg2 vg2Var = this.c;
        TLRPC.Chat O0 = w1.O0(Long.valueOf(vg2Var.c));
        if (O0 != null) {
            this.d = O0;
        }
        if (TextUtils.isEmpty(vg2Var.b.title)) {
            TLRPC.Chat chat = this.d;
            str = chat != null ? chat.title : "";
        } else {
            str = vg2Var.b.title;
        }
        o3b o3bVar = this.I;
        if (!TextUtils.equals(o3bVar.getTitle(), str)) {
            o3bVar.setTitle(str);
        }
        if (o3bVar.getTitleTextView() != null && (o3bVar.getTitleTextView().getRightDrawable() == null || this.z0 != vg2Var.w)) {
            this.z0 = vg2Var.w;
            o3bVar.getTitleTextView().i(null);
            o3bVar.getTitleTextView().i(this.O);
        }
        boolean z = false;
        o3bVar.setSubtitle(oo6.G(vg2Var.b.participants_count, "ViewersWatching", new Object[0]));
        boolean w = xg2.w(14, this.d);
        boolean z2 = xg2.t0(this.d) || xg2.y(3, this.d);
        this.Q.setVisibility(z2 ? 0 : 8);
        this.R.setVisibility(w ? 0 : 8);
        int i = w ? 0 : 8;
        c8 c8Var = this.S;
        c8Var.setVisibility(i);
        this.T.setVisibility(w ? 0 : 8);
        this.P.setVisibility((w || z2) ? 0 : 8);
        c8Var.setText(oo6.M0(vg2Var.w ? 2131742768 : 2131742793, null));
        if (xg2.t0(this.d) || (xg2.N(this.d) && xg2.w(3, this.d))) {
            z = true;
        }
        yk2 yk2Var = this.K;
        ((ImageView) yk2Var.b).setEnabled(z);
        yk2Var.setAlpha(z ? 1.0f : 0.5f);
        an.r(this.R0);
        q();
        p();
    }

    @Override // android.app.Dialog
    public final void show() {
        hu8 hu8Var;
        super.show();
        k5 k5Var = this.b;
        q28.f(k5Var.a).a(this, q28.x2);
        q28.f(k5Var.a).a(this, q28.O0);
        q28.f(k5Var.a).a(this, q28.V);
        q28.e().a(this, q28.E2);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.registerStateListener(this);
        }
        this.a.d1.add(this.O0);
        d8a d8aVar = d8a.w;
        if (d8aVar != null && (hu8Var = d8aVar.a) != null && hu8Var.g()) {
            d8a d8aVar2 = d8a.w;
            if (d8aVar2.a != null) {
                fu8 fu8Var = d8aVar2.e;
                d8aVar2.e = null;
                d8aVar2.b.a = null;
                d8aVar2.a.a(new qt9(d8aVar2, fu8Var, (byte) 5));
                an.h3(new i07((byte) 20));
            }
        }
        nl5.s5 = true;
        q28.e().k(q28.G2, new Object[0]);
        um5.k(this.a);
        this.f.R = true;
        v();
        s();
        an.i3(this.P0, 15000L);
        an.i3(this.Q0, 2000L);
    }

    public final void t() {
        Window window = getWindow();
        if (window == null) {
            return;
        }
        h8a h8aVar = new h8a(window.getDecorView());
        int i = Build.VERSION.SDK_INT;
        z9h l8fVar = i >= 35 ? new l8f(window, h8aVar) : i >= 30 ? new k8f(window, h8aVar) : i >= 26 ? new j8f(window, h8aVar) : new i8f(window, h8aVar);
        l8fVar.e(!this.W && this.p0 && this.f.g() > this.U.b / 2);
        if (!g() || this.q0) {
            l8fVar.g();
        } else {
            l8fVar.a();
        }
    }

    public final void u() {
        boolean z;
        View findViewById;
        if (!this.M0 && !this.K0) {
            y7a y7aVar = this.f;
            if (y7aVar.isShown() && y7aVar.getAlpha() >= 1.0f && y7aVar.getTranslationY() == 0.0f && (this.X >= 1.0f || y7aVar.g() <= 0)) {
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
