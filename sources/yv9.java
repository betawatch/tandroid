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
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class yv9 extends Dialog implements kr7, VoIPService.StateListener {
    public static yv9 Q0;
    public int A0;
    public int B0;
    public int C0;
    public int D0;
    public final View E;
    public int E0;
    public final lqa F;
    public long F0;
    public final LinearLayout G;
    public boolean G0;
    public final uh2 H;
    public boolean H0;
    public final uh2 I;
    public boolean I0;
    public final UndoView J;
    public boolean J0;
    public final uqa K;
    public tv9 K0;
    public final gz2 L;
    public final fv9 L0;
    public final sqa M;
    public final fv9 M0;
    public final a8 N;
    public final fv9 N0;
    public final a8 O;
    public final fv9 O0;
    public final a8 P;
    public final nv9 P0;
    public final a8 Q;
    public kt5 R;
    public boolean S;
    public boolean T;
    public float U;
    public ValueAnimator V;
    public boolean W;
    public float X;
    public ValueAnimator Y;
    public final fv9 Z;
    public final LaunchActivity a;
    public boolean a0;
    public final k5 b;
    public float b0;
    public final yd2 c;
    public float c0;
    public TLRPC.Chat d;
    public int d0;
    public final d73 e;
    public int e0;
    public final xv9 f;
    public int f0;
    public int g0;
    public final FrameLayout h;
    public int h0;
    public float i0;
    public float j0;
    public ValueAnimator k0;
    public uua l0;
    public boolean m0;
    public final TextureView n;
    public boolean n0;
    public float o0;
    public ValueAnimator p0;
    public final fv9 q0;
    public final j15 r;
    public Surface r0;
    public final vv9 s;
    public boolean s0;
    public float t0;
    public boolean u0;
    public boolean v0;
    public final RadialProgressView w;
    public boolean w0;
    public final TextView x;
    public float x0;
    public final View y;
    public ValueAnimator y0;
    public int z0;

    /* JADX WARN: Multi-variable type inference failed */
    public yv9(LaunchActivity launchActivity, k5 k5Var, yd2 yd2Var, TLRPC.Chat chat) {
        super(launchActivity, R.style.TransparentDialog);
        d73 d73Var = new d73();
        this.e = d73Var;
        j15 j15Var = new j15();
        this.r = j15Var;
        this.L = new gz2(this);
        this.R = kt5.e;
        this.Z = new fv9(this, (byte) 6);
        this.h0 = gl.M(5.0f);
        this.n0 = true;
        this.o0 = 1.0f;
        this.q0 = new fv9(this, (byte) 7);
        this.F0 = -1L;
        this.L0 = new fv9(this, (byte) 1);
        this.M0 = new fv9(this, (byte) 2);
        this.N0 = new fv9(this, (byte) 3);
        this.O0 = new fv9(this, (byte) 4);
        this.P0 = new nv9(this);
        this.a = launchActivity;
        this.b = k5Var;
        this.c = yd2Var;
        this.d = chat;
        ArrayList arrayList = yd2Var.f;
        final byte b = 0;
        if (!arrayList.isEmpty() && ((zd2) arrayList.get(0)).c > 0.0f) {
            this.t0 = ((zd2) arrayList.get(0)).c;
        }
        xv9 xv9Var = new xv9(this, launchActivity);
        this.f = xv9Var;
        FrameLayout frameLayout = new FrameLayout(launchActivity);
        this.h = frameLayout;
        frameLayout.setBackgroundColor(-16777216);
        frameLayout.setOutlineProvider(new ov9(this));
        frameLayout.setClipToOutline(true);
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: gv9
            public final /* synthetic */ yv9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                yv9 yv9Var = this.b;
                switch (b2) {
                    case 0:
                        fv9 fv9Var = yv9Var.Z;
                        if (!yv9Var.g()) {
                            if (!yv9Var.T) {
                                yv9Var.m(true, true);
                                break;
                            } else {
                                yv9Var.k(!yv9Var.n0, true);
                                break;
                            }
                        } else if (!yv9Var.a0) {
                            yv9Var.a0 = true;
                            gl.e3(fv9Var, ViewConfiguration.getDoubleTapTimeout());
                            break;
                        } else {
                            yv9Var.a0 = false;
                            gl.r(fv9Var);
                            yv9Var.l(!yv9Var.W, true);
                            break;
                        }
                    case 1:
                        yv9Var.j();
                        yv9Var.f();
                        break;
                    case 2:
                        LaunchActivity launchActivity2 = yv9Var.a;
                        yv9Var.j();
                        if (yv9Var.v0) {
                            if (!yv9Var.g()) {
                                if (!gl.P1()) {
                                    if (yv9Var.S == yv9Var.h()) {
                                        yv9Var.m(true, true);
                                    }
                                    launchActivity2.setRequestedOrientation(yv9Var.h() ? 6 : 1);
                                    break;
                                } else {
                                    yv9Var.m(true, true);
                                    break;
                                }
                            } else {
                                yv9Var.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                break;
                            }
                        }
                        break;
                    default:
                        yv9Var.j();
                        jc5.g1(yv9Var.getContext(), new fv9(yv9Var, (byte) 5), false, false);
                        break;
                }
            }
        });
        TextureView textureView = new TextureView(launchActivity);
        this.n = textureView;
        textureView.setSurfaceTextureListener(new pv9(this));
        frameLayout.addView(textureView, vxe.e(-1, -1, 17));
        RadialProgressView radialProgressView = new RadialProgressView(launchActivity, null);
        this.w = radialProgressView;
        radialProgressView.setSize(gl.M(36.0f));
        radialProgressView.setProgressColor(-1);
        frameLayout.addView(radialProgressView, vxe.e(48, 48, 17));
        TextView textView = new TextView(launchActivity);
        this.x = textView;
        textView.setTextColor(yn2.o(-1, or7.h3));
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setVisibility(8);
        frameLayout.addView(textView, vxe.d(-1, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        xv9Var.addView(frameLayout);
        View view = new View(launchActivity);
        this.y = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{yn2.o(-16777216, or7.h3), yn2.o(-16777216, or7.m1), 0}));
        xv9Var.addView(view);
        View view2 = new View(launchActivity);
        this.E = view2;
        view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{yn2.o(-16777216, or7.h3), yn2.o(-16777216, or7.m1), 0}));
        xv9Var.addView(view2);
        lqa lqaVar = new lqa(launchActivity, d73Var);
        this.F = lqaVar;
        lqaVar.setOccupyStatusBar(false);
        lqaVar.setForceSkipTouches(true);
        lqaVar.setTitleColor(-1);
        lqaVar.setSubtitleColor(yn2.o(-1, or7.I2));
        lqaVar.d0(-1, false);
        lqaVar.c0(yn2.o(-1, 42), false);
        lqaVar.setBackButtonImage(R.drawable.ic_ab_back);
        d25 d25Var = new d25();
        d25Var.a(-14933463);
        byte b2 = 11;
        d25 d25Var2 = d25Var;
        if (Build.VERSION.SDK_INT >= 31) {
            vv9 vv9Var = new vv9(new tj9(xv9Var, b2));
            this.s = vv9Var;
            d25Var2 = vv9Var;
        }
        qv9 qv9Var = new qv9(d25Var2, d25Var2, d25Var2);
        j15Var.i(xv9Var);
        qv9Var.j = j15Var;
        qv9Var.k = true;
        dr drVar = new dr(this, (byte) 6);
        zl0 zl0Var = new zl0(d73Var);
        byte b3 = 12;
        zl0Var.e = new tj9(drVar, b3);
        zl0Var.f(0, 0);
        zl0Var.e(0, 0);
        zl0Var.d(0, 0);
        lqaVar.a0 = qv9Var;
        lqaVar.b0 = zl0Var;
        lqaVar.B();
        uqa uqaVar = new uqa(launchActivity);
        this.K = uqaVar;
        uqaVar.setOnShownChanged(new mm0((byte) 25));
        lqaVar.setMenuOverlayProvider(new ig0(this, (byte) 6));
        rqa F = lqaVar.F();
        F.a(1, R.drawable.msg_voice_pip).setContentDescription(ue6.M0(2131754803, null));
        boolean W = ae2.W(chat);
        sqa a = F.a(2, R.drawable.ic_ab_other);
        this.M = a;
        a.setContentDescription(ue6.M0(2131754834, null));
        this.N = a.e(9, R.drawable.msg_link, ue6.M0(2131742976, null));
        this.O = a.e(10, R.drawable.msg_edit, ue6.M0(W ? 2131743124 : 2131743023, null));
        this.P = a.e(11, R.drawable.msg_voice_unmuted, ue6.M0(2131742987, null));
        a8 e = a.e(12, R.drawable.msg_cancel, ue6.M0(W ? 2131743120 : 2131743019, null));
        this.Q = e;
        int v0 = etb.v0(etb.q7, d73Var);
        e.d(v0, v0);
        lqaVar.setActionBarMenuOnItemClick(new rv9(this));
        xv9Var.addView(lqaVar);
        LinearLayout linearLayout = new LinearLayout(launchActivity);
        this.G = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        dr drVar2 = new dr(this, (byte) 6);
        zl0 zl0Var2 = new zl0(d73Var);
        zl0Var2.e = new tj9(drVar2, b3);
        zl0Var2.f(0, 0);
        zl0Var2.e(0, 0);
        zl0Var2.d(0, 0);
        uh2 uh2Var = new uh2(launchActivity, R.drawable.msg_voiceshare, qv9Var, zl0Var2, ue6.M0(2131743076, null));
        this.H = uh2Var;
        final byte b4 = 1;
        uh2Var.setOnClickListener(new View.OnClickListener(this) { // from class: gv9
            public final /* synthetic */ yv9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b4;
                yv9 yv9Var = this.b;
                switch (b22) {
                    case 0:
                        fv9 fv9Var = yv9Var.Z;
                        if (!yv9Var.g()) {
                            if (!yv9Var.T) {
                                yv9Var.m(true, true);
                                break;
                            } else {
                                yv9Var.k(!yv9Var.n0, true);
                                break;
                            }
                        } else if (!yv9Var.a0) {
                            yv9Var.a0 = true;
                            gl.e3(fv9Var, ViewConfiguration.getDoubleTapTimeout());
                            break;
                        } else {
                            yv9Var.a0 = false;
                            gl.r(fv9Var);
                            yv9Var.l(!yv9Var.W, true);
                            break;
                        }
                    case 1:
                        yv9Var.j();
                        yv9Var.f();
                        break;
                    case 2:
                        LaunchActivity launchActivity2 = yv9Var.a;
                        yv9Var.j();
                        if (yv9Var.v0) {
                            if (!yv9Var.g()) {
                                if (!gl.P1()) {
                                    if (yv9Var.S == yv9Var.h()) {
                                        yv9Var.m(true, true);
                                    }
                                    launchActivity2.setRequestedOrientation(yv9Var.h() ? 6 : 1);
                                    break;
                                } else {
                                    yv9Var.m(true, true);
                                    break;
                                }
                            } else {
                                yv9Var.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                break;
                            }
                        }
                        break;
                    default:
                        yv9Var.j();
                        jc5.g1(yv9Var.getContext(), new fv9(yv9Var, (byte) 5), false, false);
                        break;
                }
            }
        });
        dr drVar3 = new dr(this, (byte) 6);
        zl0 zl0Var3 = new zl0(d73Var);
        zl0Var3.e = new tj9(drVar3, b3);
        zl0Var3.f(0, 0);
        zl0Var3.e(0, 0);
        zl0Var3.d(0, 0);
        uh2 uh2Var2 = new uh2(launchActivity, R.drawable.voice_expand, qv9Var, zl0Var3, ue6.M0(2131743017, null));
        this.I = uh2Var2;
        final byte b5 = 2;
        uh2Var2.setOnClickListener(new View.OnClickListener(this) { // from class: gv9
            public final /* synthetic */ yv9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b5;
                yv9 yv9Var = this.b;
                switch (b22) {
                    case 0:
                        fv9 fv9Var = yv9Var.Z;
                        if (!yv9Var.g()) {
                            if (!yv9Var.T) {
                                yv9Var.m(true, true);
                                break;
                            } else {
                                yv9Var.k(!yv9Var.n0, true);
                                break;
                            }
                        } else if (!yv9Var.a0) {
                            yv9Var.a0 = true;
                            gl.e3(fv9Var, ViewConfiguration.getDoubleTapTimeout());
                            break;
                        } else {
                            yv9Var.a0 = false;
                            gl.r(fv9Var);
                            yv9Var.l(!yv9Var.W, true);
                            break;
                        }
                    case 1:
                        yv9Var.j();
                        yv9Var.f();
                        break;
                    case 2:
                        LaunchActivity launchActivity2 = yv9Var.a;
                        yv9Var.j();
                        if (yv9Var.v0) {
                            if (!yv9Var.g()) {
                                if (!gl.P1()) {
                                    if (yv9Var.S == yv9Var.h()) {
                                        yv9Var.m(true, true);
                                    }
                                    launchActivity2.setRequestedOrientation(yv9Var.h() ? 6 : 1);
                                    break;
                                } else {
                                    yv9Var.m(true, true);
                                    break;
                                }
                            } else {
                                yv9Var.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                break;
                            }
                        }
                        break;
                    default:
                        yv9Var.j();
                        jc5.g1(yv9Var.getContext(), new fv9(yv9Var, (byte) 5), false, false);
                        break;
                }
            }
        });
        iv9 iv9Var = new iv9(yn2.o(yn2.k(etb.w0(null, etb.uh, false), -14933463), or7.U2));
        zl0 zl0Var4 = new zl0(d73Var);
        zl0Var4.e = new tj9(iv9Var, b3);
        zl0Var4.f(0, 0);
        zl0Var4.e(0, 0);
        zl0Var4.d(0, 0);
        uh2 uh2Var3 = new uh2(launchActivity, R.drawable.msg_voiceclose, qv9Var, zl0Var4, ue6.M0(2131743003, null));
        final byte b6 = 3;
        uh2Var3.setOnClickListener(new View.OnClickListener(this) { // from class: gv9
            public final /* synthetic */ yv9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b6;
                yv9 yv9Var = this.b;
                switch (b22) {
                    case 0:
                        fv9 fv9Var = yv9Var.Z;
                        if (!yv9Var.g()) {
                            if (!yv9Var.T) {
                                yv9Var.m(true, true);
                                break;
                            } else {
                                yv9Var.k(!yv9Var.n0, true);
                                break;
                            }
                        } else if (!yv9Var.a0) {
                            yv9Var.a0 = true;
                            gl.e3(fv9Var, ViewConfiguration.getDoubleTapTimeout());
                            break;
                        } else {
                            yv9Var.a0 = false;
                            gl.r(fv9Var);
                            yv9Var.l(!yv9Var.W, true);
                            break;
                        }
                    case 1:
                        yv9Var.j();
                        yv9Var.f();
                        break;
                    case 2:
                        LaunchActivity launchActivity2 = yv9Var.a;
                        yv9Var.j();
                        if (yv9Var.v0) {
                            if (!yv9Var.g()) {
                                if (!gl.P1()) {
                                    if (yv9Var.S == yv9Var.h()) {
                                        yv9Var.m(true, true);
                                    }
                                    launchActivity2.setRequestedOrientation(yv9Var.h() ? 6 : 1);
                                    break;
                                } else {
                                    yv9Var.m(true, true);
                                    break;
                                }
                            } else {
                                yv9Var.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                break;
                            }
                        }
                        break;
                    default:
                        yv9Var.j();
                        jc5.g1(yv9Var.getContext(), new fv9(yv9Var, (byte) 5), false, false);
                        break;
                }
            }
        });
        linearLayout.addView(uh2Var, vxe.o(or7.o1, 92));
        linearLayout.addView(uh2Var2, vxe.o(or7.o1, 92));
        linearLayout.addView(uh2Var3, vxe.o(or7.o1, 92));
        xv9Var.addView(linearLayout);
        UndoView undoView = new UndoView(launchActivity);
        this.J = undoView;
        xv9Var.addView(undoView, new FrameLayout.LayoutParams(-1, -2));
        xv9Var.addView(uqaVar, new FrameLayout.LayoutParams(-1, -1));
        lv9 lv9Var = new lv9(this);
        WeakHashMap weakHashMap = pmc.a;
        hmc.i(xv9Var, lv9Var);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z = sharedInstance != null && sharedInstance.getCallState() == 3;
        this.v0 = z;
        this.x0 = z ? 1.0f : 0.0f;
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

    public static void o(hd hdVar) {
        hdVar.j(etb.w0(null, etb.lh, false));
        hdVar.show();
        hdVar.o(etb.w0(null, etb.eh, false));
    }

    public final void a(float f) {
        this.o0 = f;
        int i = f <= 0.0f ? 4 : 0;
        lqa lqaVar = this.F;
        lqaVar.setAlpha(f);
        lqaVar.setVisibility(i);
        LinearLayout linearLayout = this.G;
        linearLayout.setAlpha(f);
        linearLayout.setVisibility(i);
        float f2 = f * this.U;
        View view = this.y;
        view.setAlpha(f2);
        View view2 = this.E;
        view2.setAlpha(f2);
        view.setVisibility(f2 <= 0.0f ? 4 : 0);
        view2.setVisibility(f2 <= 0.0f ? 4 : 0);
    }

    public final AlertDialog$Builder c() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.e, getContext());
        alertDialog$Builder.a.J = etb.gh;
        return alertDialog$Builder;
    }

    public final EditTextBoldCursor d(AlertDialog$Builder alertDialog$Builder, CharSequence charSequence) {
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(getContext());
        editTextBoldCursor.setBackgroundDrawable(etb.T(getContext()));
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i = etb.eh;
        editTextBoldCursor.setTextColor(etb.w0(null, i, false));
        editTextBoldCursor.setHintTextColor(etb.w0(null, etb.fh, false));
        editTextBoldCursor.setCursorColor(etb.w0(null, i, false));
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setGravity(51);
        editTextBoldCursor.setHint(charSequence);
        editTextBoldCursor.setCursorSize(gl.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setPadding(0, gl.M(4.0f), 0, 0);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.addView(editTextBoldCursor, vxe.t(-1, 36, 51, 24, 6, 24, 12));
        alertDialog$Builder.n(linearLayout);
        return editTextBoldCursor;
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String M0;
        int i3 = or7.v2;
        byte b = 1;
        yd2 yd2Var = this.c;
        if (i == i3) {
            if (yd2Var.b.id == ((Long) objArr[1]).longValue()) {
                if (yd2Var.b instanceof TLRPC.TL_groupCallDiscarded) {
                    dismiss();
                    return;
                } else {
                    s();
                    return;
                }
            }
            return;
        }
        if (i == or7.T) {
            if (((TLRPC.ChatFull) objArr[0]).id == yd2Var.c) {
                s();
                return;
            }
            return;
        }
        if (i != or7.M0) {
            if (i == or7.C2 && VoIPService.getSharedInstance() == null) {
                dismiss();
                return;
            }
            return;
        }
        if (((Integer) objArr[0]).intValue() == 6) {
            String str = (String) objArr[1];
            boolean W = ae2.W(this.d);
            if ("GROUPCALL_PARTICIPANTS_TOO_MUCH".equals(str)) {
                M0 = ue6.M0(W ? 2131743091 : 2131742958, null);
            } else if ("ANONYMOUS_CALLS_DISABLED".equals(str) || "GROUPCALL_ANONYMOUS_FORBIDDEN".equals(str)) {
                M0 = ue6.M0(W ? 2131743117 : 2131743009, null);
            } else {
                M0 = m00.k(new StringBuilder(ue6.M0(2131751062, null)), "\n", str);
            }
            AlertDialog$Builder c = c();
            hd hdVar = c.a;
            hdVar.S = ue6.M0(2131742945, null);
            hdVar.U = M0;
            c.j(ue6.M0(2131747545, null), null);
            c.i(new jv9(this, b));
            try {
                o(hdVar);
            } catch (Exception unused) {
            }
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        if (this.J0) {
            return;
        }
        this.J0 = true;
        gl.r(this.q0);
        byte b = 0;
        this.a0 = false;
        gl.r(this.Z);
        gl.r(this.M0);
        gl.r(this.N0);
        gl.r(this.O0);
        tv9 tv9Var = this.K0;
        if (tv9Var != null) {
            tv9Var.dismiss();
        }
        fv9 fv9Var = new fv9(this, b);
        xv9 xv9Var = this.f;
        yv9 yv9Var = xv9Var.P;
        yv9Var.H0 = true;
        yv9Var.u();
        if (yv9Var.T || xv9Var.getHeight() == 0) {
            xv9Var.animate().alpha(0.0f).setDuration(150L).withEndAction(fv9Var).start();
        } else {
            xv9Var.a(xv9Var.getHeight() - yv9Var.e0, 250L, fv9Var);
        }
    }

    public final void e() {
        this.K.a(false);
        this.r.i(null);
        this.J0 = true;
        gl.r(this.q0);
        this.a0 = false;
        gl.r(this.Z);
        gl.r(this.M0);
        gl.r(this.N0);
        gl.r(this.O0);
        if (Q0 == this) {
            Q0 = null;
        }
        v();
        k5 k5Var = this.b;
        int i = k5Var.a;
        int i2 = k5Var.a;
        or7.f(i).n(this, or7.v2);
        or7.f(i2).n(this, or7.M0);
        or7.f(i2).n(this, or7.T);
        or7.e().n(this, or7.C2);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.unregisterStateListener(this);
        }
        fv9 fv9Var = this.L0;
        LaunchActivity launchActivity = this.a;
        launchActivity.a1.remove(fv9Var);
        launchActivity.setRequestedOrientation(-1);
        try {
            super.dismiss();
        } catch (Exception unused) {
        }
        jc5.p5 = false;
        or7.e().k(or7.E2, new Object[0]);
        rd5.k(launchActivity);
    }

    public final void f() {
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        if (this.d == null) {
            return;
        }
        k5 k5Var = this.b;
        int i = k5Var.a;
        int i2 = k5Var.a;
        fg7 s1 = fg7.s1(i);
        String K = ae2.K(this.d, false);
        if (ae2.t0(this.d)) {
            String p = TextUtils.isEmpty(K) ? null : rw6.p(s1.N2, "/", K, new StringBuilder());
            TL_phone.exportGroupCallInvite exportgroupcallinvite = new TL_phone.exportGroupCallInvite();
            yd2 yd2Var = this.c;
            exportgroupcallinvite.call = yd2Var.h(yd2Var.a);
            ConnectionsManager.getInstance(i2).sendRequest(exportgroupcallinvite, new bp7(this, p, (byte) 18));
            return;
        }
        if (!TextUtils.isEmpty(K)) {
            i(rw6.p(s1.N2, "/", K, new StringBuilder()), true);
            return;
        }
        TLRPC.ChatFull N0 = s1.N0(this.d.id);
        if (N0 != null && (tL_chatInviteExported = N0.exported_invite) != null && !TextUtils.isEmpty(tL_chatInviteExported.link)) {
            i(N0.exported_invite.link, true);
            return;
        }
        TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
        tL_messages_exportChatInvite.peer = fg7.l1(this.d);
        ConnectionsManager.getInstance(i2).sendRequest(tL_messages_exportChatInvite, new bp7(this, N0, (byte) 19));
    }

    public final boolean g() {
        if (this.T) {
            return gl.P1() || this.S == h();
        }
        return false;
    }

    public final boolean h() {
        float f = this.t0;
        if (f <= 0.0f) {
            f = 1.7777778f;
        }
        return f >= 1.0f;
    }

    public final void i(String str, boolean z) {
        String str2;
        if (this.J0 || TextUtils.isEmpty(str) || this.K0 != null) {
            return;
        }
        byte b = 0;
        if (z) {
            str2 = ue6.a0(null, null, ae2.W(this.d) ? 2131743119 : 2131743011, str);
        } else {
            str2 = str;
        }
        tv9 tv9Var = new tv9(this, getContext(), str2, str);
        this.K0 = tv9Var;
        tv9Var.j2 = new jc9(this, (byte) 6);
        tv9Var.setOnDismissListener(new jv9(this, b));
        this.K0.show();
    }

    public final void j() {
        fv9 fv9Var = this.q0;
        gl.r(fv9Var);
        if (this.T && this.n0 && !this.J0) {
            gl.e3(fv9Var, 3000L);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(boolean z, boolean z2) {
        gl.r(this.q0);
        byte b = 1;
        if (!this.T) {
            z = true;
        }
        if (this.n0 != z) {
            this.n0 = z;
            if (!z) {
                this.K.a(false);
            }
            t();
        }
        ValueAnimator valueAnimator = this.p0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.p0 = null;
        }
        float f = z ? 1.0f : 0.0f;
        if (z2) {
            float f2 = this.o0;
            if (f2 != f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                this.p0 = ofFloat;
                ofFloat.setDuration(200L);
                this.p0.setInterpolator(q53.f);
                this.p0.addUpdateListener(new hv9(this, b));
                this.p0.addListener(new sv9(this, (byte) 2));
                this.p0.start();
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
        this.W = z;
        ValueAnimator valueAnimator = this.Y;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.Y = null;
        }
        float f = z ? 1.0f : 0.0f;
        if (z2) {
            float f2 = this.X;
            if (f2 != f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                this.Y = ofFloat;
                ofFloat.setDuration(250L);
                this.Y.setInterpolator(q53.f);
                this.Y.addUpdateListener(new hv9(this, (byte) 2));
                this.Y.addListener(new sv9(this, (byte) 0));
                this.Y.start();
                return;
            }
        }
        if (this.X != f) {
            this.X = f;
            this.f.requestLayout();
        }
    }

    public final void m(boolean z, boolean z2) {
        if (this.T == z) {
            return;
        }
        this.T = z;
        byte b = 0;
        this.a0 = false;
        gl.r(this.Z);
        if (!z) {
            l(false, z2);
        }
        xv9 xv9Var = this.f;
        xv9Var.i();
        this.K.a(false);
        ValueAnimator valueAnimator = this.V;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.V = null;
        }
        float f = z ? 1.0f : 0.0f;
        if (!z2 || xv9Var.getWidth() <= 0) {
            n(f);
        } else {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.U, f);
            this.V = ofFloat;
            ofFloat.setDuration(250L);
            this.V.setInterpolator(q53.f);
            this.V.addUpdateListener(new hv9(this, b));
            this.V.addListener(new sv9(this, (byte) 1));
            this.V.start();
        }
        k(true, false);
        r();
        t();
    }

    public final void n(float f) {
        this.U = f;
        this.F.h0();
        ul0 ul0Var = (ul0) this.H.c;
        ul0Var.updateColors();
        ul0Var.invalidateSelf();
        ul0 ul0Var2 = (ul0) this.I.c;
        ul0Var2.updateColors();
        ul0Var2.invalidateSelf();
        u();
        a(this.o0);
        xv9 xv9Var = this.f;
        xv9Var.requestLayout();
        xv9Var.invalidate();
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        uqa uqaVar = this.K;
        if (uqaVar.I) {
            uqaVar.a(true);
        } else if (!this.T) {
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
        xv9 xv9Var = this.f;
        setContentView(xv9Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 51;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.flags = (-2147286656) | i;
        attributes.softInputMode = 48;
        boolean z = r11.a;
        attributes.flags = i | (-2147278464);
        gl.g2();
        gl.m(attributes);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30) {
            attributes.setFitInsetsTypes(0);
        }
        window.setAttributes(attributes);
        xv9Var.setSystemUiVisibility(1792);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        if (i2 >= 29) {
            window.setNavigationBarContrastEnforced(false);
            window.setStatusBarContrastEnforced(false);
        }
        w8f.a(window);
        this.m0 = (this.a.getWindow().getDecorView().getSystemUiVisibility() & TLObject.FLAG_13) != 0;
        jc9 jc9Var = new jc9(window.getDecorView());
        int i3 = Build.VERSION.SDK_INT;
        z8f k8dVar = i3 >= 35 ? new k8d(window, jc9Var) : i3 >= 30 ? new i8d(window, jc9Var) : i3 >= 26 ? new h8d(window, jc9Var) : new g8d(window, jc9Var);
        k8dVar.b();
        k8dVar.d();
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
        boolean z = this.u0 || (sharedInstance != null && sharedInstance.getCallState() == 3);
        if (this.v0 != z) {
            this.v0 = z;
            ValueAnimator valueAnimator = this.y0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.x0, z ? 1.0f : 0.0f);
            this.y0 = ofFloat;
            ofFloat.setDuration(300L);
            this.y0.addUpdateListener(new hv9(this, b));
            this.y0.start();
        }
        r();
    }

    public final void q() {
        if (this.J0) {
            return;
        }
        yd2 yd2Var = this.c;
        boolean z = yd2Var.w;
        a8 a8Var = this.P;
        if (!z) {
            a8Var.setSubtext(null);
        } else {
            a8Var.setSubtext(gl.h0(ConnectionsManager.getInstance(this.b.a).getCurrentTime() - yd2Var.b.record_start_date, false, false));
            gl.e3(this.O0, 1000L);
        }
    }

    public final void r() {
        boolean g = g();
        int i = g ? R.drawable.voice_minimize : R.drawable.voice_expand;
        String M0 = ue6.M0(!this.v0 ? 2131743031 : g ? 2131742999 : 2131743017, null);
        uh2 uh2Var = this.I;
        ((ImageView) uh2Var.b).setImageResource(i);
        ((TextView) uh2Var.d).setText(M0);
        uh2Var.setContentDescription(M0);
        boolean z = this.v0;
        ((ImageView) uh2Var.b).setEnabled(z);
        uh2Var.setAlpha(z ? 1.0f : 0.5f);
    }

    public final void s() {
        String str;
        fg7 s1 = fg7.s1(this.b.a);
        yd2 yd2Var = this.c;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(yd2Var.c));
        if (M0 != null) {
            this.d = M0;
        }
        if (TextUtils.isEmpty(yd2Var.b.title)) {
            TLRPC.Chat chat = this.d;
            str = chat != null ? chat.title : "";
        } else {
            str = yd2Var.b.title;
        }
        lqa lqaVar = this.F;
        if (!TextUtils.equals(lqaVar.getTitle(), str)) {
            lqaVar.setTitle(str);
        }
        if (lqaVar.getTitleTextView() != null && (lqaVar.getTitleTextView().getRightDrawable() == null || this.w0 != yd2Var.w)) {
            this.w0 = yd2Var.w;
            lqaVar.getTitleTextView().i(null);
            lqaVar.getTitleTextView().i(this.L);
        }
        boolean z = false;
        lqaVar.setSubtitle(ue6.G(yd2Var.b.participants_count, "ViewersWatching", new Object[0]));
        boolean w = ae2.w(14, this.d);
        boolean z2 = ae2.t0(this.d) || ae2.y(3, this.d);
        this.N.setVisibility(z2 ? 0 : 8);
        this.O.setVisibility(w ? 0 : 8);
        int i = w ? 0 : 8;
        a8 a8Var = this.P;
        a8Var.setVisibility(i);
        this.Q.setVisibility(w ? 0 : 8);
        this.M.setVisibility((w || z2) ? 0 : 8);
        a8Var.setText(ue6.M0(yd2Var.w ? 2131742962 : 2131742987, null));
        if (ae2.t0(this.d) || (ae2.N(this.d) && ae2.w(3, this.d))) {
            z = true;
        }
        uh2 uh2Var = this.H;
        ((ImageView) uh2Var.b).setEnabled(z);
        uh2Var.setAlpha(z ? 1.0f : 0.5f);
        gl.r(this.O0);
        q();
        p();
    }

    @Override // android.app.Dialog
    public final void show() {
        cj8 cj8Var;
        super.show();
        k5 k5Var = this.b;
        or7.f(k5Var.a).a(this, or7.v2);
        or7.f(k5Var.a).a(this, or7.M0);
        or7.f(k5Var.a).a(this, or7.T);
        or7.e().a(this, or7.C2);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.registerStateListener(this);
        }
        this.a.a1.add(this.L0);
        dw9 dw9Var = dw9.w;
        byte b = 0;
        if (dw9Var != null && (cj8Var = dw9Var.a) != null && cj8Var.g()) {
            dw9 dw9Var2 = dw9.w;
            if (dw9Var2.a != null) {
                zi8 zi8Var = dw9Var2.e;
                dw9Var2.e = null;
                dw9Var2.b.a = null;
                dw9Var2.a.a(new zv9(dw9Var2, zi8Var, b));
                gl.d3(new wj6((byte) 22));
            }
        }
        jc5.p5 = true;
        or7.e().k(or7.E2, new Object[0]);
        rd5.k(this.a);
        this.f.O = true;
        v();
        s();
        gl.e3(this.M0, 15000L);
        gl.e3(this.N0, 2000L);
    }

    public final void t() {
        Window window = getWindow();
        if (window == null) {
            return;
        }
        jc9 jc9Var = new jc9(window.getDecorView());
        int i = Build.VERSION.SDK_INT;
        z8f k8dVar = i >= 35 ? new k8d(window, jc9Var) : i >= 30 ? new i8d(window, jc9Var) : i >= 26 ? new h8d(window, jc9Var) : new g8d(window, jc9Var);
        k8dVar.c(!this.T && this.m0 && this.f.g() > this.R.b / 2);
        if (!g() || this.n0) {
            k8dVar.e();
        } else {
            k8dVar.a();
        }
    }

    public final void u() {
        boolean z;
        View findViewById;
        if (!this.J0 && !this.H0) {
            xv9 xv9Var = this.f;
            if (xv9Var.isShown() && xv9Var.getAlpha() >= 1.0f && xv9Var.getTranslationY() == 0.0f && (this.U >= 1.0f || xv9Var.g() <= 0)) {
                z = true;
                if (z != this.G0 || (findViewById = this.a.findViewById(android.R.id.content)) == null) {
                }
                this.G0 = z;
                findViewById.setVisibility(z ? 4 : 0);
                return;
            }
        }
        z = false;
        if (z != this.G0) {
        }
    }

    public final void v() {
        u();
        boolean z = (this.r0 == null || this.I0 || this.J0 || !this.f.isShown()) ? false : true;
        if (z != this.s0) {
            if (z) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    this.s0 = true;
                    sharedInstance.setRtmpStreamVideoOutput(this.P0, null);
                    return;
                }
                return;
            }
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (!this.s0 || sharedInstance2 == null) {
                this.s0 = false;
            } else {
                this.s0 = false;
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
