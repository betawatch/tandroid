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
import org.telegram.tlgen.TLMethod_messages_exportChatInvite;
import org.telegram.tlgen.TLMethod_phone_exportGroupCallInvite;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class y1a extends Dialog implements tw7, VoIPService.StateListener {
    public static y1a Q0;
    public int A0;
    public int B0;
    public int C0;
    public int D0;
    public final View E;
    public int E0;
    public final dxa F;
    public long F0;
    public final LinearLayout G;
    public boolean G0;
    public final cj2 H;
    public boolean H0;
    public final cj2 I;
    public boolean I0;
    public final UndoView J;
    public boolean J0;
    public final mxa K;
    public t1a K0;
    public final q03 L;
    public final f1a L0;
    public final kxa M;
    public final f1a M0;
    public final c8 N;
    public final f1a N0;
    public final c8 O;
    public final f1a O0;
    public final c8 P;
    public final n1a P0;
    public final c8 Q;
    public hx5 R;
    public boolean S;
    public boolean T;
    public float U;
    public ValueAnimator V;
    public boolean W;
    public float X;
    public ValueAnimator Y;
    public final f1a Z;
    public final LaunchActivity a;
    public boolean a0;
    public final k5 b;
    public float b0;
    public final ze2 c;
    public float c0;
    public TLRPC.Chat d;
    public int d0;
    public final n83 e;
    public int e0;
    public final x1a f;
    public int f0;
    public int g0;
    public final FrameLayout h;
    public int h0;
    public float i0;
    public float j0;
    public ValueAnimator k0;
    public l1b l0;
    public boolean m0;
    public final TextureView n;
    public boolean n0;
    public float o0;
    public ValueAnimator p0;
    public final f1a q0;
    public final x45 r;
    public Surface r0;
    public final v1a s;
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
    public y1a(LaunchActivity launchActivity, k5 k5Var, ze2 ze2Var, TLRPC.Chat chat) {
        super(launchActivity, R.style.TransparentDialog);
        n83 n83Var = new n83();
        this.e = n83Var;
        x45 x45Var = new x45();
        this.r = x45Var;
        this.L = new q03(this);
        this.R = hx5.e;
        this.Z = new f1a(this, (byte) 6);
        this.h0 = bm.M(5.0f);
        boolean z = true;
        boolean z2 = true;
        boolean z3 = true;
        boolean z4 = true;
        this.n0 = true;
        this.o0 = 1.0f;
        this.q0 = new f1a(this, (byte) 7);
        this.F0 = -1L;
        this.L0 = new f1a(this, true ? 1 : 0);
        this.M0 = new f1a(this, (byte) 2);
        this.N0 = new f1a(this, (byte) 3);
        this.O0 = new f1a(this, (byte) 4);
        this.P0 = new n1a(this);
        this.a = launchActivity;
        this.b = k5Var;
        this.c = ze2Var;
        this.d = chat;
        ArrayList arrayList = ze2Var.f;
        final byte b = 0;
        if (!arrayList.isEmpty() && ((af2) arrayList.get(0)).c > 0.0f) {
            this.t0 = ((af2) arrayList.get(0)).c;
        }
        x1a x1aVar = new x1a(this, launchActivity);
        this.f = x1aVar;
        FrameLayout frameLayout = new FrameLayout(launchActivity);
        this.h = frameLayout;
        frameLayout.setBackgroundColor(-16777216);
        frameLayout.setOutlineProvider(new o1a(this));
        frameLayout.setClipToOutline(true);
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: g1a
            public final /* synthetic */ y1a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                y1a y1aVar = this.b;
                switch (b2) {
                    case 0:
                        f1a f1aVar = y1aVar.Z;
                        if (!y1aVar.g()) {
                            if (!y1aVar.T) {
                                y1aVar.m(true, true);
                                break;
                            } else {
                                y1aVar.k(!y1aVar.n0, true);
                                break;
                            }
                        } else if (!y1aVar.a0) {
                            y1aVar.a0 = true;
                            bm.h3(f1aVar, ViewConfiguration.getDoubleTapTimeout());
                            break;
                        } else {
                            y1aVar.a0 = false;
                            bm.r(f1aVar);
                            y1aVar.l(!y1aVar.W, true);
                            break;
                        }
                    case 1:
                        y1aVar.j();
                        y1aVar.f();
                        break;
                    case 2:
                        LaunchActivity launchActivity2 = y1aVar.a;
                        y1aVar.j();
                        if (y1aVar.v0) {
                            if (!y1aVar.g()) {
                                if (!bm.S1()) {
                                    if (y1aVar.S == y1aVar.h()) {
                                        y1aVar.m(true, true);
                                    }
                                    launchActivity2.setRequestedOrientation(y1aVar.h() ? 6 : 1);
                                    break;
                                } else {
                                    y1aVar.m(true, true);
                                    break;
                                }
                            } else {
                                y1aVar.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                break;
                            }
                        }
                        break;
                    default:
                        y1aVar.j();
                        jg5.h1(y1aVar.getContext(), new f1a(y1aVar, (byte) 5), false, false);
                        break;
                }
            }
        });
        TextureView textureView = new TextureView(launchActivity);
        this.n = textureView;
        textureView.setSurfaceTextureListener(new p1a(this));
        frameLayout.addView(textureView, o6f.e(-1, -1, 17));
        RadialProgressView radialProgressView = new RadialProgressView(launchActivity, null);
        this.w = radialProgressView;
        radialProgressView.setSize(bm.M(36.0f));
        radialProgressView.setProgressColor(-1);
        frameLayout.addView(radialProgressView, o6f.e(48, 48, 17));
        TextView textView = new TextView(launchActivity);
        this.x = textView;
        textView.setTextColor(fp2.p(-1, xw7.h3));
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setVisibility(8);
        frameLayout.addView(textView, o6f.d(-1, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        x1aVar.addView(frameLayout);
        View view = new View(launchActivity);
        this.y = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{fp2.p(-16777216, xw7.h3), fp2.p(-16777216, xw7.m1), 0}));
        x1aVar.addView(view);
        View view2 = new View(launchActivity);
        this.E = view2;
        view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{fp2.p(-16777216, xw7.h3), fp2.p(-16777216, xw7.m1), 0}));
        x1aVar.addView(view2);
        dxa dxaVar = new dxa(launchActivity, n83Var);
        this.F = dxaVar;
        dxaVar.setOccupyStatusBar(false);
        dxaVar.setForceSkipTouches(true);
        dxaVar.setTitleColor(-1);
        dxaVar.setSubtitleColor(fp2.p(-1, xw7.I2));
        dxaVar.b0(-1, false);
        dxaVar.a0(fp2.p(-1, 42), false);
        dxaVar.setBackButtonImage(R.drawable.ic_ab_back);
        u55 u55Var = new u55();
        u55Var.a(-14933463);
        u55 u55Var2 = u55Var;
        if (Build.VERSION.SDK_INT >= 31) {
            v1a v1aVar = new v1a(new gh9((Object) x1aVar, (byte) 14));
            this.s = v1aVar;
            u55Var2 = v1aVar;
        }
        q1a q1aVar = new q1a(u55Var2, u55Var2, u55Var2);
        x45Var.i(x1aVar);
        q1aVar.j = x45Var;
        q1aVar.k = true;
        l09 l09Var = new l09(this, z4 ? 1 : 0);
        vm0 vm0Var = new vm0(n83Var);
        byte b2 = 15;
        vm0Var.e = new gh9(l09Var, b2);
        vm0Var.f(0, 0);
        vm0Var.e(0, 0);
        vm0Var.d(0, 0);
        dxaVar.a0 = q1aVar;
        dxaVar.b0 = vm0Var;
        dxaVar.B();
        mxa mxaVar = new mxa(launchActivity);
        this.K = mxaVar;
        mxaVar.setOnShownChanged(new hn0((byte) 24));
        dxaVar.setMenuOverlayProvider(new gh0(this, (byte) 6));
        jxa D = dxaVar.D();
        D.a(1, R.drawable.msg_voice_pip).setContentDescription(wi6.M0(2131754803, null));
        boolean W = bf2.W(chat);
        kxa a = D.a(2, R.drawable.ic_ab_other);
        this.M = a;
        a.setContentDescription(wi6.M0(2131754834, null));
        this.N = a.e(9, R.drawable.msg_link, wi6.M0(2131742810, null));
        this.O = a.e(10, R.drawable.msg_edit, wi6.M0(W ? 2131742958 : 2131742857, null));
        this.P = a.e(11, R.drawable.msg_voice_unmuted, wi6.M0(2131742821, null));
        c8 e = a.e(12, R.drawable.msg_cancel, wi6.M0(W ? 2131742954 : 2131742853, null));
        this.Q = e;
        int u0 = p0c.u0(p0c.k7, n83Var);
        e.d(u0, u0);
        dxaVar.setActionBarMenuOnItemClick(new r1a(this));
        x1aVar.addView(dxaVar);
        LinearLayout linearLayout = new LinearLayout(launchActivity);
        this.G = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        l09 l09Var2 = new l09(this, z3 ? 1 : 0);
        vm0 vm0Var2 = new vm0(n83Var);
        vm0Var2.e = new gh9(l09Var2, b2);
        vm0Var2.f(0, 0);
        vm0Var2.e(0, 0);
        vm0Var2.d(0, 0);
        cj2 cj2Var = new cj2(launchActivity, R.drawable.msg_voiceshare, q1aVar, vm0Var2, wi6.M0(2131742910, null));
        this.H = cj2Var;
        final boolean z5 = z2 ? 1 : 0;
        cj2Var.setOnClickListener(new View.OnClickListener(this) { // from class: g1a
            public final /* synthetic */ y1a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = z5;
                y1a y1aVar = this.b;
                switch (b22) {
                    case 0:
                        f1a f1aVar = y1aVar.Z;
                        if (!y1aVar.g()) {
                            if (!y1aVar.T) {
                                y1aVar.m(true, true);
                                break;
                            } else {
                                y1aVar.k(!y1aVar.n0, true);
                                break;
                            }
                        } else if (!y1aVar.a0) {
                            y1aVar.a0 = true;
                            bm.h3(f1aVar, ViewConfiguration.getDoubleTapTimeout());
                            break;
                        } else {
                            y1aVar.a0 = false;
                            bm.r(f1aVar);
                            y1aVar.l(!y1aVar.W, true);
                            break;
                        }
                    case 1:
                        y1aVar.j();
                        y1aVar.f();
                        break;
                    case 2:
                        LaunchActivity launchActivity2 = y1aVar.a;
                        y1aVar.j();
                        if (y1aVar.v0) {
                            if (!y1aVar.g()) {
                                if (!bm.S1()) {
                                    if (y1aVar.S == y1aVar.h()) {
                                        y1aVar.m(true, true);
                                    }
                                    launchActivity2.setRequestedOrientation(y1aVar.h() ? 6 : 1);
                                    break;
                                } else {
                                    y1aVar.m(true, true);
                                    break;
                                }
                            } else {
                                y1aVar.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                break;
                            }
                        }
                        break;
                    default:
                        y1aVar.j();
                        jg5.h1(y1aVar.getContext(), new f1a(y1aVar, (byte) 5), false, false);
                        break;
                }
            }
        });
        l09 l09Var3 = new l09(this, z ? 1 : 0);
        vm0 vm0Var3 = new vm0(n83Var);
        vm0Var3.e = new gh9(l09Var3, b2);
        vm0Var3.f(0, 0);
        vm0Var3.e(0, 0);
        vm0Var3.d(0, 0);
        cj2 cj2Var2 = new cj2(launchActivity, R.drawable.voice_expand, q1aVar, vm0Var3, wi6.M0(2131742851, null));
        this.I = cj2Var2;
        final byte b3 = 2;
        cj2Var2.setOnClickListener(new View.OnClickListener(this) { // from class: g1a
            public final /* synthetic */ y1a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b3;
                y1a y1aVar = this.b;
                switch (b22) {
                    case 0:
                        f1a f1aVar = y1aVar.Z;
                        if (!y1aVar.g()) {
                            if (!y1aVar.T) {
                                y1aVar.m(true, true);
                                break;
                            } else {
                                y1aVar.k(!y1aVar.n0, true);
                                break;
                            }
                        } else if (!y1aVar.a0) {
                            y1aVar.a0 = true;
                            bm.h3(f1aVar, ViewConfiguration.getDoubleTapTimeout());
                            break;
                        } else {
                            y1aVar.a0 = false;
                            bm.r(f1aVar);
                            y1aVar.l(!y1aVar.W, true);
                            break;
                        }
                    case 1:
                        y1aVar.j();
                        y1aVar.f();
                        break;
                    case 2:
                        LaunchActivity launchActivity2 = y1aVar.a;
                        y1aVar.j();
                        if (y1aVar.v0) {
                            if (!y1aVar.g()) {
                                if (!bm.S1()) {
                                    if (y1aVar.S == y1aVar.h()) {
                                        y1aVar.m(true, true);
                                    }
                                    launchActivity2.setRequestedOrientation(y1aVar.h() ? 6 : 1);
                                    break;
                                } else {
                                    y1aVar.m(true, true);
                                    break;
                                }
                            } else {
                                y1aVar.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                break;
                            }
                        }
                        break;
                    default:
                        y1aVar.j();
                        jg5.h1(y1aVar.getContext(), new f1a(y1aVar, (byte) 5), false, false);
                        break;
                }
            }
        });
        i1a i1aVar = new i1a(fp2.p(fp2.l(p0c.v0(null, p0c.mh, false), -14933463), xw7.U2));
        vm0 vm0Var4 = new vm0(n83Var);
        vm0Var4.e = new gh9(i1aVar, b2);
        vm0Var4.f(0, 0);
        vm0Var4.e(0, 0);
        vm0Var4.d(0, 0);
        cj2 cj2Var3 = new cj2(launchActivity, R.drawable.msg_voiceclose, q1aVar, vm0Var4, wi6.M0(2131742837, null));
        final byte b4 = 3;
        cj2Var3.setOnClickListener(new View.OnClickListener(this) { // from class: g1a
            public final /* synthetic */ y1a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b4;
                y1a y1aVar = this.b;
                switch (b22) {
                    case 0:
                        f1a f1aVar = y1aVar.Z;
                        if (!y1aVar.g()) {
                            if (!y1aVar.T) {
                                y1aVar.m(true, true);
                                break;
                            } else {
                                y1aVar.k(!y1aVar.n0, true);
                                break;
                            }
                        } else if (!y1aVar.a0) {
                            y1aVar.a0 = true;
                            bm.h3(f1aVar, ViewConfiguration.getDoubleTapTimeout());
                            break;
                        } else {
                            y1aVar.a0 = false;
                            bm.r(f1aVar);
                            y1aVar.l(!y1aVar.W, true);
                            break;
                        }
                    case 1:
                        y1aVar.j();
                        y1aVar.f();
                        break;
                    case 2:
                        LaunchActivity launchActivity2 = y1aVar.a;
                        y1aVar.j();
                        if (y1aVar.v0) {
                            if (!y1aVar.g()) {
                                if (!bm.S1()) {
                                    if (y1aVar.S == y1aVar.h()) {
                                        y1aVar.m(true, true);
                                    }
                                    launchActivity2.setRequestedOrientation(y1aVar.h() ? 6 : 1);
                                    break;
                                } else {
                                    y1aVar.m(true, true);
                                    break;
                                }
                            } else {
                                y1aVar.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                break;
                            }
                        }
                        break;
                    default:
                        y1aVar.j();
                        jg5.h1(y1aVar.getContext(), new f1a(y1aVar, (byte) 5), false, false);
                        break;
                }
            }
        });
        linearLayout.addView(cj2Var, o6f.o(xw7.o1, 92));
        linearLayout.addView(cj2Var2, o6f.o(xw7.o1, 92));
        linearLayout.addView(cj2Var3, o6f.o(xw7.o1, 92));
        x1aVar.addView(linearLayout);
        UndoView undoView = new UndoView(launchActivity);
        this.J = undoView;
        x1aVar.addView(undoView, new FrameLayout.LayoutParams(-1, -2));
        x1aVar.addView(mxaVar, new FrameLayout.LayoutParams(-1, -1));
        l1a l1aVar = new l1a(this);
        WeakHashMap weakHashMap = cvc.a;
        uuc.i(x1aVar, l1aVar);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z6 = sharedInstance != null && sharedInstance.getCallState() == 3;
        this.v0 = z6;
        this.x0 = z6 ? 1.0f : 0.0f;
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

    public static void o(de deVar) {
        deVar.k(p0c.v0(null, p0c.dh, false));
        deVar.show();
        deVar.p(p0c.v0(null, p0c.Wg, false));
    }

    public final void a(float f) {
        this.o0 = f;
        int i = f <= 0.0f ? 4 : 0;
        dxa dxaVar = this.F;
        dxaVar.setAlpha(f);
        dxaVar.setVisibility(i);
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
        alertDialog$Builder.a.J = p0c.Yg;
        return alertDialog$Builder;
    }

    public final EditTextBoldCursor d(AlertDialog$Builder alertDialog$Builder, CharSequence charSequence) {
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(getContext());
        editTextBoldCursor.setBackgroundDrawable(p0c.R(getContext()));
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i = p0c.Wg;
        editTextBoldCursor.setTextColor(p0c.v0(null, i, false));
        editTextBoldCursor.setHintTextColor(p0c.v0(null, p0c.Xg, false));
        editTextBoldCursor.setCursorColor(p0c.v0(null, i, false));
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setGravity(51);
        editTextBoldCursor.setHint(charSequence);
        editTextBoldCursor.setCursorSize(bm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setPadding(0, bm.M(4.0f), 0, 0);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.addView(editTextBoldCursor, o6f.t(-1, 36, 51, 24, 6, 24, 12));
        alertDialog$Builder.n(linearLayout);
        return editTextBoldCursor;
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String M0;
        int i3 = xw7.x2;
        byte b = 1;
        ze2 ze2Var = this.c;
        if (i == i3) {
            if (ze2Var.b.id == ((Long) objArr[1]).longValue()) {
                if (ze2Var.b instanceof TLRPC.TL_groupCallDiscarded) {
                    dismiss();
                    return;
                } else {
                    s();
                    return;
                }
            }
            return;
        }
        if (i == xw7.V) {
            if (((TLRPC.ChatFull) objArr[0]).id == ze2Var.c) {
                s();
                return;
            }
            return;
        }
        if (i != xw7.O0) {
            if (i == xw7.E2 && VoIPService.getSharedInstance() == null) {
                dismiss();
                return;
            }
            return;
        }
        if (((Integer) objArr[0]).intValue() == 6) {
            String str = (String) objArr[1];
            boolean W = bf2.W(this.d);
            if ("GROUPCALL_PARTICIPANTS_TOO_MUCH".equals(str)) {
                M0 = wi6.M0(W ? 2131742925 : 2131742792, null);
            } else if ("ANONYMOUS_CALLS_DISABLED".equals(str) || "GROUPCALL_ANONYMOUS_FORBIDDEN".equals(str)) {
                M0 = wi6.M0(W ? 2131742951 : 2131742843, null);
            } else {
                M0 = o40.l(new StringBuilder(wi6.M0(2131751061, null)), "\n", str);
            }
            AlertDialog$Builder c = c();
            de deVar = c.a;
            deVar.S = wi6.M0(2131742779, null);
            deVar.U = M0;
            c.j(wi6.M0(2131747424, null), null);
            c.i(new j1a(this, b));
            try {
                o(deVar);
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
        bm.r(this.q0);
        byte b = 0;
        this.a0 = false;
        bm.r(this.Z);
        bm.r(this.M0);
        bm.r(this.N0);
        bm.r(this.O0);
        t1a t1aVar = this.K0;
        if (t1aVar != null) {
            t1aVar.dismiss();
        }
        f1a f1aVar = new f1a(this, b);
        x1a x1aVar = this.f;
        y1a y1aVar = x1aVar.P;
        y1aVar.H0 = true;
        y1aVar.u();
        if (y1aVar.T || x1aVar.getHeight() == 0) {
            x1aVar.animate().alpha(0.0f).setDuration(150L).withEndAction(f1aVar).start();
        } else {
            x1aVar.a(x1aVar.getHeight() - y1aVar.e0, 250L, f1aVar);
        }
    }

    public final void e() {
        this.K.a(false);
        this.r.i(null);
        this.J0 = true;
        bm.r(this.q0);
        this.a0 = false;
        bm.r(this.Z);
        bm.r(this.M0);
        bm.r(this.N0);
        bm.r(this.O0);
        if (Q0 == this) {
            Q0 = null;
        }
        v();
        k5 k5Var = this.b;
        int i = k5Var.a;
        int i2 = k5Var.a;
        xw7.f(i).n(this, xw7.x2);
        xw7.f(i2).n(this, xw7.O0);
        xw7.f(i2).n(this, xw7.V);
        xw7.e().n(this, xw7.E2);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.unregisterStateListener(this);
        }
        f1a f1aVar = this.L0;
        LaunchActivity launchActivity = this.a;
        launchActivity.a1.remove(f1aVar);
        launchActivity.setRequestedOrientation(-1);
        try {
            super.dismiss();
        } catch (Exception unused) {
        }
        jg5.p5 = false;
        xw7.e().k(xw7.G2, new Object[0]);
        qh5.k(launchActivity);
    }

    public final void f() {
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        if (this.d == null) {
            return;
        }
        k5 k5Var = this.b;
        int i = k5Var.a;
        int i2 = k5Var.a;
        pk7 u1 = pk7.u1(i);
        String K = bf2.K(this.d, false);
        if (bf2.t0(this.d)) {
            String o = TextUtils.isEmpty(K) ? null : j47.o(u1.P2, "/", K, new StringBuilder());
            TLMethod_phone_exportGroupCallInvite tLMethod_phone_exportGroupCallInvite = new TLMethod_phone_exportGroupCallInvite();
            ze2 ze2Var = this.c;
            tLMethod_phone_exportGroupCallInvite.call = ze2Var.h(ze2Var.a);
            ConnectionsManager.getInstance(i2).sendRequest(tLMethod_phone_exportGroupCallInvite, new ze7(this, o, (byte) 20));
            return;
        }
        if (!TextUtils.isEmpty(K)) {
            i(j47.o(u1.P2, "/", K, new StringBuilder()), true);
            return;
        }
        TLRPC.ChatFull N0 = u1.N0(this.d.id);
        if (N0 != null && (tL_chatInviteExported = N0.exported_invite) != null && !TextUtils.isEmpty(tL_chatInviteExported.link)) {
            i(N0.exported_invite.link, true);
            return;
        }
        TLMethod_messages_exportChatInvite tLMethod_messages_exportChatInvite = new TLMethod_messages_exportChatInvite();
        tLMethod_messages_exportChatInvite.peer = pk7.n1(this.d);
        ConnectionsManager.getInstance(i2).sendRequest(tLMethod_messages_exportChatInvite, new ze7(this, N0, (byte) 21));
    }

    public final boolean g() {
        if (this.T) {
            return bm.S1() || this.S == h();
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
            str2 = wi6.a0(null, null, bf2.W(this.d) ? 2131742953 : 2131742845, str);
        } else {
            str2 = str;
        }
        t1a t1aVar = new t1a(this, getContext(), str2, str);
        this.K0 = t1aVar;
        t1aVar.j2 = new hm8(this, (byte) 13);
        t1aVar.setOnDismissListener(new j1a(this, b));
        this.K0.show();
    }

    public final void j() {
        f1a f1aVar = this.q0;
        bm.r(f1aVar);
        if (this.T && this.n0 && !this.J0) {
            bm.h3(f1aVar, 3000L);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(boolean z, boolean z2) {
        bm.r(this.q0);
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
                this.p0.setInterpolator(a73.f);
                this.p0.addUpdateListener(new h1a(this, b));
                this.p0.addListener(new s1a(this, (byte) 2));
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
                this.Y.setInterpolator(a73.f);
                this.Y.addUpdateListener(new h1a(this, (byte) 2));
                this.Y.addListener(new s1a(this, (byte) 0));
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
        bm.r(this.Z);
        if (!z) {
            l(false, z2);
        }
        x1a x1aVar = this.f;
        x1aVar.i();
        this.K.a(false);
        ValueAnimator valueAnimator = this.V;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.V = null;
        }
        float f = z ? 1.0f : 0.0f;
        if (!z2 || x1aVar.getWidth() <= 0) {
            n(f);
        } else {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.U, f);
            this.V = ofFloat;
            ofFloat.setDuration(250L);
            this.V.setInterpolator(a73.f);
            this.V.addUpdateListener(new h1a(this, b));
            this.V.addListener(new s1a(this, (byte) 1));
            this.V.start();
        }
        k(true, false);
        r();
        t();
    }

    public final void n(float f) {
        this.U = f;
        this.F.f0();
        qm0 qm0Var = (qm0) this.H.c;
        qm0Var.updateColors();
        qm0Var.invalidateSelf();
        qm0 qm0Var2 = (qm0) this.I.c;
        qm0Var2.updateColors();
        qm0Var2.invalidateSelf();
        u();
        a(this.o0);
        x1a x1aVar = this.f;
        x1aVar.requestLayout();
        x1aVar.invalidate();
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        mxa mxaVar = this.K;
        if (mxaVar.I) {
            mxaVar.a(true);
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
        x1a x1aVar = this.f;
        setContentView(x1aVar, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 51;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.flags = (-2147286656) | i;
        attributes.softInputMode = 48;
        boolean z = l21.a;
        attributes.flags = i | (-2147278464);
        bm.j2();
        bm.m(attributes);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30) {
            attributes.setFitInsetsTypes(0);
        }
        window.setAttributes(attributes);
        x1aVar.setSystemUiVisibility(1792);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        if (i2 >= 29) {
            window.setNavigationBarContrastEnforced(false);
            window.setStatusBarContrastEnforced(false);
        }
        thf.a(window);
        this.m0 = (this.a.getWindow().getDecorView().getSystemUiVisibility() & TLObject.FLAG_13) != 0;
        wh8 wh8Var = new wh8(window.getDecorView());
        int i3 = Build.VERSION.SDK_INT;
        xhf fhdVar = i3 >= 35 ? new fhd(window, wh8Var) : i3 >= 30 ? new ehd(window, wh8Var) : i3 >= 26 ? new dhd(window, wh8Var) : new chd(window, wh8Var);
        fhdVar.d();
        fhdVar.f();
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
            this.y0.addUpdateListener(new h1a(this, b));
            this.y0.start();
        }
        r();
    }

    public final void q() {
        if (this.J0) {
            return;
        }
        ze2 ze2Var = this.c;
        boolean z = ze2Var.w;
        c8 c8Var = this.P;
        if (!z) {
            c8Var.setSubtext(null);
        } else {
            c8Var.setSubtext(bm.h0(ConnectionsManager.getInstance(this.b.a).getCurrentTime() - ze2Var.b.record_start_date, false, false));
            bm.h3(this.O0, 1000L);
        }
    }

    public final void r() {
        boolean g = g();
        int i = g ? R.drawable.voice_minimize : R.drawable.voice_expand;
        String M0 = wi6.M0(!this.v0 ? 2131742865 : g ? 2131742833 : 2131742851, null);
        cj2 cj2Var = this.I;
        ((ImageView) cj2Var.b).setImageResource(i);
        ((TextView) cj2Var.d).setText(M0);
        cj2Var.setContentDescription(M0);
        boolean z = this.v0;
        ((ImageView) cj2Var.b).setEnabled(z);
        cj2Var.setAlpha(z ? 1.0f : 0.5f);
    }

    public final void s() {
        String str;
        pk7 u1 = pk7.u1(this.b.a);
        ze2 ze2Var = this.c;
        TLRPC.Chat M0 = u1.M0(Long.valueOf(ze2Var.c));
        if (M0 != null) {
            this.d = M0;
        }
        if (TextUtils.isEmpty(ze2Var.b.title)) {
            TLRPC.Chat chat = this.d;
            str = chat != null ? chat.title : "";
        } else {
            str = ze2Var.b.title;
        }
        dxa dxaVar = this.F;
        if (!TextUtils.equals(dxaVar.getTitle(), str)) {
            dxaVar.setTitle(str);
        }
        if (dxaVar.getTitleTextView() != null && (dxaVar.getTitleTextView().getRightDrawable() == null || this.w0 != ze2Var.w)) {
            this.w0 = ze2Var.w;
            dxaVar.getTitleTextView().i(null);
            dxaVar.getTitleTextView().i(this.L);
        }
        boolean z = false;
        dxaVar.setSubtitle(wi6.G(ze2Var.b.participants_count, "ViewersWatching", new Object[0]));
        boolean w = bf2.w(14, this.d);
        boolean z2 = bf2.t0(this.d) || bf2.y(3, this.d);
        this.N.setVisibility(z2 ? 0 : 8);
        this.O.setVisibility(w ? 0 : 8);
        int i = w ? 0 : 8;
        c8 c8Var = this.P;
        c8Var.setVisibility(i);
        this.Q.setVisibility(w ? 0 : 8);
        this.M.setVisibility((w || z2) ? 0 : 8);
        c8Var.setText(wi6.M0(ze2Var.w ? 2131742796 : 2131742821, null));
        if (bf2.t0(this.d) || (bf2.N(this.d) && bf2.w(3, this.d))) {
            z = true;
        }
        cj2 cj2Var = this.H;
        ((ImageView) cj2Var.b).setEnabled(z);
        cj2Var.setAlpha(z ? 1.0f : 0.5f);
        bm.r(this.O0);
        q();
        p();
    }

    @Override // android.app.Dialog
    public final void show() {
        zo8 zo8Var;
        super.show();
        k5 k5Var = this.b;
        xw7.f(k5Var.a).a(this, xw7.x2);
        xw7.f(k5Var.a).a(this, xw7.O0);
        xw7.f(k5Var.a).a(this, xw7.V);
        xw7.e().a(this, xw7.E2);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.registerStateListener(this);
        }
        this.a.a1.add(this.L0);
        c2a c2aVar = c2a.w;
        if (c2aVar != null && (zo8Var = c2aVar.a) != null && zo8Var.g()) {
            c2a c2aVar2 = c2a.w;
            if (c2aVar2.a != null) {
                xo8 xo8Var = c2aVar2.e;
                c2aVar2.e = null;
                c2aVar2.b.a = null;
                c2aVar2.a.a(new co9(c2aVar2, xo8Var, (byte) 5));
                bm.g3(new ft6((byte) 21));
            }
        }
        jg5.p5 = true;
        xw7.e().k(xw7.G2, new Object[0]);
        qh5.k(this.a);
        this.f.O = true;
        v();
        s();
        bm.h3(this.M0, 15000L);
        bm.h3(this.N0, 2000L);
    }

    public final void t() {
        Window window = getWindow();
        if (window == null) {
            return;
        }
        wh8 wh8Var = new wh8(window.getDecorView());
        int i = Build.VERSION.SDK_INT;
        xhf fhdVar = i >= 35 ? new fhd(window, wh8Var) : i >= 30 ? new ehd(window, wh8Var) : i >= 26 ? new dhd(window, wh8Var) : new chd(window, wh8Var);
        fhdVar.e(!this.T && this.m0 && this.f.g() > this.R.b / 2);
        if (!g() || this.n0) {
            fhdVar.g();
        } else {
            fhdVar.a();
        }
    }

    public final void u() {
        boolean z;
        View findViewById;
        if (!this.J0 && !this.H0) {
            x1a x1aVar = this.f;
            if (x1aVar.isShown() && x1aVar.getAlpha() >= 1.0f && x1aVar.getTranslationY() == 0.0f && (this.U >= 1.0f || x1aVar.g() <= 0)) {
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
