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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class y8a extends Dialog implements a38, VoIPService.StateListener {
    public static y8a T0;
    public float A0;
    public ValueAnimator B0;
    public int C0;
    public int D0;
    public int E0;
    public int F0;
    public int G0;
    public final View H;
    public int H0;
    public final n4b I;
    public long I0;
    public final LinearLayout J;
    public boolean J0;
    public final zk2 K;
    public boolean K0;
    public final zk2 L;
    public boolean L0;
    public final UndoView M;
    public boolean M0;
    public final w4b N;
    public t8a N0;
    public final s23 O;
    public final f8a O0;
    public final u4b P;
    public final f8a P0;
    public final c8 Q;
    public final f8a Q0;
    public final c8 R;
    public final f8a R0;
    public final c8 S;
    public final n8a S0;
    public final c8 T;
    public t26 U;
    public boolean V;
    public boolean W;
    public float X;
    public ValueAnimator Y;
    public boolean Z;
    public final LaunchActivity a;
    public float a0;
    public final k5 b;
    public ValueAnimator b0;
    public final wg2 c;
    public final f8a c0;
    public TLRPC.Chat d;
    public boolean d0;
    public final ua3 e;
    public float e0;
    public final x8a f;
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
    public z8b o0;
    public boolean p0;
    public boolean q0;
    public final ea5 r;
    public float r0;
    public final v8a s;
    public ValueAnimator s0;
    public final f8a t0;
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
    public y8a(LaunchActivity launchActivity, k5 k5Var, wg2 wg2Var, TLRPC.Chat chat) {
        super(launchActivity, R.style.TransparentDialog);
        ua3 ua3Var = new ua3();
        this.e = ua3Var;
        ea5 ea5Var = new ea5();
        this.r = ea5Var;
        this.O = new s23(this);
        this.U = t26.e;
        this.c0 = new f8a(this, (byte) 6);
        this.k0 = an.M(5.0f);
        boolean z = true;
        boolean z2 = true;
        boolean z3 = true;
        boolean z4 = true;
        this.q0 = true;
        this.r0 = 1.0f;
        this.t0 = new f8a(this, (byte) 7);
        this.I0 = -1L;
        this.O0 = new f8a(this, true ? 1 : 0);
        this.P0 = new f8a(this, (byte) 2);
        this.Q0 = new f8a(this, (byte) 3);
        this.R0 = new f8a(this, (byte) 4);
        this.S0 = new n8a(this);
        this.a = launchActivity;
        this.b = k5Var;
        this.c = wg2Var;
        this.d = chat;
        ArrayList arrayList = wg2Var.f;
        final byte b = 0;
        if (!arrayList.isEmpty() && ((xg2) arrayList.get(0)).c > 0.0f) {
            this.w0 = ((xg2) arrayList.get(0)).c;
        }
        x8a x8aVar = new x8a(this, launchActivity);
        this.f = x8aVar;
        FrameLayout frameLayout = new FrameLayout(launchActivity);
        this.h = frameLayout;
        frameLayout.setBackgroundColor(-16777216);
        frameLayout.setOutlineProvider(new o8a(this));
        frameLayout.setClipToOutline(true);
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: g8a
            public final /* synthetic */ y8a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                y8a y8aVar = this.b;
                switch (b2) {
                    case 0:
                        f8a f8aVar = y8aVar.c0;
                        if (!y8aVar.g()) {
                            if (!y8aVar.W) {
                                y8aVar.m(true, true);
                                break;
                            } else {
                                y8aVar.k(!y8aVar.q0, true);
                                break;
                            }
                        } else if (!y8aVar.d0) {
                            y8aVar.d0 = true;
                            an.i3(f8aVar, ViewConfiguration.getDoubleTapTimeout());
                            break;
                        } else {
                            y8aVar.d0 = false;
                            an.r(f8aVar);
                            y8aVar.l(!y8aVar.Z, true);
                            break;
                        }
                    case 1:
                        y8aVar.j();
                        y8aVar.f();
                        break;
                    case 2:
                        LaunchActivity launchActivity2 = y8aVar.a;
                        y8aVar.j();
                        if (y8aVar.y0) {
                            if (!y8aVar.g()) {
                                if (!an.S1()) {
                                    if (y8aVar.V == y8aVar.h()) {
                                        y8aVar.m(true, true);
                                    }
                                    launchActivity2.setRequestedOrientation(y8aVar.h() ? 6 : 1);
                                    break;
                                } else {
                                    y8aVar.m(true, true);
                                    break;
                                }
                            } else {
                                y8aVar.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                break;
                            }
                        }
                        break;
                    default:
                        y8aVar.j();
                        pl5.h1(y8aVar.getContext(), new f8a(y8aVar, (byte) 5), false, false);
                        break;
                }
            }
        });
        TextureView textureView = new TextureView(launchActivity);
        this.n = textureView;
        textureView.setSurfaceTextureListener(new p8a(this));
        frameLayout.addView(textureView, tzg.e(-1, -1, 17));
        RadialProgressView radialProgressView = new RadialProgressView(launchActivity, null);
        this.w = radialProgressView;
        radialProgressView.setSize(an.M(36.0f));
        radialProgressView.setProgressColor(-1);
        frameLayout.addView(radialProgressView, tzg.e(48, 48, 17));
        TextView textView = new TextView(launchActivity);
        this.x = textView;
        textView.setTextColor(gr2.p(-1, e38.h3));
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setVisibility(8);
        frameLayout.addView(textView, tzg.d(-1, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        x8aVar.addView(frameLayout);
        View view = new View(launchActivity);
        this.y = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{gr2.p(-16777216, e38.h3), gr2.p(-16777216, e38.m1), 0}));
        x8aVar.addView(view);
        View view2 = new View(launchActivity);
        this.H = view2;
        view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{gr2.p(-16777216, e38.h3), gr2.p(-16777216, e38.m1), 0}));
        x8aVar.addView(view2);
        n4b n4bVar = new n4b(launchActivity, ua3Var);
        this.I = n4bVar;
        n4bVar.setOccupyStatusBar(false);
        n4bVar.setForceSkipTouches(true);
        n4bVar.setTitleColor(-1);
        n4bVar.setSubtitleColor(gr2.p(-1, e38.I2));
        n4bVar.d0(-1, false);
        n4bVar.c0(gr2.p(-1, 42), false);
        n4bVar.setBackButtonImage(R.drawable.ic_ab_back);
        bb5 bb5Var = new bb5();
        bb5Var.a(-14933463);
        bb5 bb5Var2 = bb5Var;
        if (Build.VERSION.SDK_INT >= 31) {
            v8a v8aVar = new v8a(new ui9((Object) x8aVar, (byte) 17));
            this.s = v8aVar;
            bb5Var2 = v8aVar;
        }
        q8a q8aVar = new q8a(bb5Var2, bb5Var2, bb5Var2);
        ea5Var.i(x8aVar);
        q8aVar.j = ea5Var;
        q8aVar.k = true;
        w69 w69Var = new w69(this, z4 ? 1 : 0);
        jo0 jo0Var = new jo0(ua3Var);
        byte b2 = 18;
        jo0Var.e = new ui9(w69Var, b2);
        jo0Var.f(0, 0);
        jo0Var.e(0, 0);
        jo0Var.d(0, 0);
        n4bVar.d0 = q8aVar;
        n4bVar.e0 = jo0Var;
        n4bVar.C();
        w4b w4bVar = new w4b(launchActivity);
        this.N = w4bVar;
        w4bVar.setOnShownChanged(new wo0((byte) 24));
        n4bVar.setMenuOverlayProvider(new pi0(this, (byte) 6));
        t4b E = n4bVar.E();
        E.a(1, R.drawable.msg_voice_pip).setContentDescription(qo6.M0(2131754803, null));
        boolean W = yg2.W(chat);
        u4b a = E.a(2, R.drawable.ic_ab_other);
        this.P = a;
        a.setContentDescription(qo6.M0(2131754834, null));
        this.Q = a.e(9, R.drawable.msg_link, qo6.M0(2131742782, null));
        this.R = a.e(10, R.drawable.msg_edit, qo6.M0(W ? 2131742930 : 2131742829, null));
        this.S = a.e(11, R.drawable.msg_voice_unmuted, qo6.M0(2131742793, null));
        c8 e = a.e(12, R.drawable.msg_cancel, qo6.M0(W ? 2131742926 : 2131742825, null));
        this.T = e;
        int u0 = ord.u0(ord.k7, ua3Var);
        e.d(u0, u0);
        n4bVar.setActionBarMenuOnItemClick(new r8a(this));
        x8aVar.addView(n4bVar);
        LinearLayout linearLayout = new LinearLayout(launchActivity);
        this.J = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        w69 w69Var2 = new w69(this, z3 ? 1 : 0);
        jo0 jo0Var2 = new jo0(ua3Var);
        jo0Var2.e = new ui9(w69Var2, b2);
        jo0Var2.f(0, 0);
        jo0Var2.e(0, 0);
        jo0Var2.d(0, 0);
        zk2 zk2Var = new zk2(launchActivity, R.drawable.msg_voiceshare, q8aVar, jo0Var2, qo6.M0(2131742882, null));
        this.K = zk2Var;
        final boolean z5 = z2 ? 1 : 0;
        zk2Var.setOnClickListener(new View.OnClickListener(this) { // from class: g8a
            public final /* synthetic */ y8a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = z5;
                y8a y8aVar = this.b;
                switch (b22) {
                    case 0:
                        f8a f8aVar = y8aVar.c0;
                        if (!y8aVar.g()) {
                            if (!y8aVar.W) {
                                y8aVar.m(true, true);
                                break;
                            } else {
                                y8aVar.k(!y8aVar.q0, true);
                                break;
                            }
                        } else if (!y8aVar.d0) {
                            y8aVar.d0 = true;
                            an.i3(f8aVar, ViewConfiguration.getDoubleTapTimeout());
                            break;
                        } else {
                            y8aVar.d0 = false;
                            an.r(f8aVar);
                            y8aVar.l(!y8aVar.Z, true);
                            break;
                        }
                    case 1:
                        y8aVar.j();
                        y8aVar.f();
                        break;
                    case 2:
                        LaunchActivity launchActivity2 = y8aVar.a;
                        y8aVar.j();
                        if (y8aVar.y0) {
                            if (!y8aVar.g()) {
                                if (!an.S1()) {
                                    if (y8aVar.V == y8aVar.h()) {
                                        y8aVar.m(true, true);
                                    }
                                    launchActivity2.setRequestedOrientation(y8aVar.h() ? 6 : 1);
                                    break;
                                } else {
                                    y8aVar.m(true, true);
                                    break;
                                }
                            } else {
                                y8aVar.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                break;
                            }
                        }
                        break;
                    default:
                        y8aVar.j();
                        pl5.h1(y8aVar.getContext(), new f8a(y8aVar, (byte) 5), false, false);
                        break;
                }
            }
        });
        w69 w69Var3 = new w69(this, z ? 1 : 0);
        jo0 jo0Var3 = new jo0(ua3Var);
        jo0Var3.e = new ui9(w69Var3, b2);
        jo0Var3.f(0, 0);
        jo0Var3.e(0, 0);
        jo0Var3.d(0, 0);
        zk2 zk2Var2 = new zk2(launchActivity, R.drawable.voice_expand, q8aVar, jo0Var3, qo6.M0(2131742823, null));
        this.L = zk2Var2;
        final byte b3 = 2;
        zk2Var2.setOnClickListener(new View.OnClickListener(this) { // from class: g8a
            public final /* synthetic */ y8a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b3;
                y8a y8aVar = this.b;
                switch (b22) {
                    case 0:
                        f8a f8aVar = y8aVar.c0;
                        if (!y8aVar.g()) {
                            if (!y8aVar.W) {
                                y8aVar.m(true, true);
                                break;
                            } else {
                                y8aVar.k(!y8aVar.q0, true);
                                break;
                            }
                        } else if (!y8aVar.d0) {
                            y8aVar.d0 = true;
                            an.i3(f8aVar, ViewConfiguration.getDoubleTapTimeout());
                            break;
                        } else {
                            y8aVar.d0 = false;
                            an.r(f8aVar);
                            y8aVar.l(!y8aVar.Z, true);
                            break;
                        }
                    case 1:
                        y8aVar.j();
                        y8aVar.f();
                        break;
                    case 2:
                        LaunchActivity launchActivity2 = y8aVar.a;
                        y8aVar.j();
                        if (y8aVar.y0) {
                            if (!y8aVar.g()) {
                                if (!an.S1()) {
                                    if (y8aVar.V == y8aVar.h()) {
                                        y8aVar.m(true, true);
                                    }
                                    launchActivity2.setRequestedOrientation(y8aVar.h() ? 6 : 1);
                                    break;
                                } else {
                                    y8aVar.m(true, true);
                                    break;
                                }
                            } else {
                                y8aVar.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                break;
                            }
                        }
                        break;
                    default:
                        y8aVar.j();
                        pl5.h1(y8aVar.getContext(), new f8a(y8aVar, (byte) 5), false, false);
                        break;
                }
            }
        });
        i8a i8aVar = new i8a(gr2.p(gr2.l(ord.v0(null, ord.mh, false), -14933463), e38.U2));
        jo0 jo0Var4 = new jo0(ua3Var);
        jo0Var4.e = new ui9(i8aVar, b2);
        jo0Var4.f(0, 0);
        jo0Var4.e(0, 0);
        jo0Var4.d(0, 0);
        zk2 zk2Var3 = new zk2(launchActivity, R.drawable.msg_voiceclose, q8aVar, jo0Var4, qo6.M0(2131742809, null));
        final byte b4 = 3;
        zk2Var3.setOnClickListener(new View.OnClickListener(this) { // from class: g8a
            public final /* synthetic */ y8a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b4;
                y8a y8aVar = this.b;
                switch (b22) {
                    case 0:
                        f8a f8aVar = y8aVar.c0;
                        if (!y8aVar.g()) {
                            if (!y8aVar.W) {
                                y8aVar.m(true, true);
                                break;
                            } else {
                                y8aVar.k(!y8aVar.q0, true);
                                break;
                            }
                        } else if (!y8aVar.d0) {
                            y8aVar.d0 = true;
                            an.i3(f8aVar, ViewConfiguration.getDoubleTapTimeout());
                            break;
                        } else {
                            y8aVar.d0 = false;
                            an.r(f8aVar);
                            y8aVar.l(!y8aVar.Z, true);
                            break;
                        }
                    case 1:
                        y8aVar.j();
                        y8aVar.f();
                        break;
                    case 2:
                        LaunchActivity launchActivity2 = y8aVar.a;
                        y8aVar.j();
                        if (y8aVar.y0) {
                            if (!y8aVar.g()) {
                                if (!an.S1()) {
                                    if (y8aVar.V == y8aVar.h()) {
                                        y8aVar.m(true, true);
                                    }
                                    launchActivity2.setRequestedOrientation(y8aVar.h() ? 6 : 1);
                                    break;
                                } else {
                                    y8aVar.m(true, true);
                                    break;
                                }
                            } else {
                                y8aVar.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                break;
                            }
                        }
                        break;
                    default:
                        y8aVar.j();
                        pl5.h1(y8aVar.getContext(), new f8a(y8aVar, (byte) 5), false, false);
                        break;
                }
            }
        });
        linearLayout.addView(zk2Var, tzg.o(e38.o1, 92));
        linearLayout.addView(zk2Var2, tzg.o(e38.o1, 92));
        linearLayout.addView(zk2Var3, tzg.o(e38.o1, 92));
        x8aVar.addView(linearLayout);
        UndoView undoView = new UndoView(launchActivity);
        this.M = undoView;
        x8aVar.addView(undoView, new FrameLayout.LayoutParams(-1, -2));
        x8aVar.addView(w4bVar, new FrameLayout.LayoutParams(-1, -1));
        l8a l8aVar = new l8a(this);
        WeakHashMap weakHashMap = sne.a;
        kne.i(x8aVar, l8aVar);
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
        dfVar.k(ord.v0(null, ord.dh, false));
        dfVar.show();
        dfVar.p(ord.v0(null, ord.Wg, false));
    }

    public final void a(float f) {
        this.r0 = f;
        int i = f <= 0.0f ? 4 : 0;
        n4b n4bVar = this.I;
        n4bVar.setAlpha(f);
        n4bVar.setVisibility(i);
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
        alertDialog$Builder.a.M = ord.Yg;
        return alertDialog$Builder;
    }

    public final EditTextBoldCursor d(AlertDialog$Builder alertDialog$Builder, CharSequence charSequence) {
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(getContext());
        editTextBoldCursor.setBackgroundDrawable(ord.R(getContext()));
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i = ord.Wg;
        editTextBoldCursor.setTextColor(ord.v0(null, i, false));
        editTextBoldCursor.setHintTextColor(ord.v0(null, ord.Xg, false));
        editTextBoldCursor.setCursorColor(ord.v0(null, i, false));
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
        linearLayout.addView(editTextBoldCursor, tzg.t(-1, 36, 51, 24, 6, 24, 12));
        alertDialog$Builder.n(linearLayout);
        return editTextBoldCursor;
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String M0;
        int i3 = e38.x2;
        byte b = 1;
        wg2 wg2Var = this.c;
        if (i == i3) {
            if (wg2Var.b.id == ((Long) objArr[1]).longValue()) {
                if (wg2Var.b instanceof TLRPC.TL_groupCallDiscarded) {
                    dismiss();
                    return;
                } else {
                    s();
                    return;
                }
            }
            return;
        }
        if (i == e38.V) {
            if (((TLRPC.ChatFull) objArr[0]).id == wg2Var.c) {
                s();
                return;
            }
            return;
        }
        if (i != e38.O0) {
            if (i == e38.E2 && VoIPService.getSharedInstance() == null) {
                dismiss();
                return;
            }
            return;
        }
        if (((Integer) objArr[0]).intValue() == 6) {
            String str = (String) objArr[1];
            boolean W = yg2.W(this.d);
            if ("GROUPCALL_PARTICIPANTS_TOO_MUCH".equals(str)) {
                M0 = qo6.M0(W ? 2131742897 : 2131742764, null);
            } else if ("ANONYMOUS_CALLS_DISABLED".equals(str) || "GROUPCALL_ANONYMOUS_FORBIDDEN".equals(str)) {
                M0 = qo6.M0(W ? 2131742923 : 2131742815, null);
            } else {
                M0 = w50.k(new StringBuilder(qo6.M0(2131751028, null)), "\n", str);
            }
            AlertDialog$Builder c = c();
            df dfVar = c.a;
            dfVar.V = qo6.M0(2131742751, null);
            dfVar.X = M0;
            c.j(qo6.M0(2131747396, null), null);
            c.i(new j8a(this, b));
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
        t8a t8aVar = this.N0;
        if (t8aVar != null) {
            t8aVar.dismiss();
        }
        f8a f8aVar = new f8a(this, b);
        x8a x8aVar = this.f;
        y8a y8aVar = x8aVar.S;
        y8aVar.K0 = true;
        y8aVar.u();
        if (y8aVar.W || x8aVar.getHeight() == 0) {
            x8aVar.animate().alpha(0.0f).setDuration(150L).withEndAction(f8aVar).start();
        } else {
            x8aVar.a(x8aVar.getHeight() - y8aVar.h0, 250L, f8aVar);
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
        e38.f(i).n(this, e38.x2);
        e38.f(i2).n(this, e38.O0);
        e38.f(i2).n(this, e38.V);
        e38.e().n(this, e38.E2);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.unregisterStateListener(this);
        }
        f8a f8aVar = this.O0;
        LaunchActivity launchActivity = this.a;
        launchActivity.d1.remove(f8aVar);
        launchActivity.setRequestedOrientation(-1);
        try {
            super.dismiss();
        } catch (Exception unused) {
        }
        pl5.s5 = false;
        e38.e().k(e38.G2, new Object[0]);
        wm5.k(launchActivity);
    }

    public final void f() {
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        if (this.d == null) {
            return;
        }
        k5 k5Var = this.b;
        int i = k5Var.a;
        int i2 = k5Var.a;
        kq7 w1 = kq7.w1(i);
        String K = yg2.K(this.d, false);
        if (yg2.t0(this.d)) {
            String p = TextUtils.isEmpty(K) ? null : qz6.p(w1.S2, "/", K, new StringBuilder());
            zfd zfdVar = new zfd();
            wg2 wg2Var = this.c;
            zfdVar.call = wg2Var.h(wg2Var.a);
            ConnectionsManager.getInstance(i2).sendRequest(zfdVar, new pk7(this, p, (byte) 20));
            return;
        }
        if (!TextUtils.isEmpty(K)) {
            i(qz6.p(w1.S2, "/", K, new StringBuilder()), true);
            return;
        }
        TLRPC.ChatFull P0 = w1.P0(this.d.id);
        if (P0 != null && (tL_chatInviteExported = P0.exported_invite) != null && !TextUtils.isEmpty(tL_chatInviteExported.link)) {
            i(P0.exported_invite.link, true);
            return;
        }
        c5d c5dVar = new c5d();
        c5dVar.peer = kq7.p1(this.d);
        ConnectionsManager.getInstance(i2).sendRequest(c5dVar, new pk7(this, P0, (byte) 21));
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
            str2 = qo6.a0(null, null, yg2.W(this.d) ? 2131742925 : 2131742817, str);
        } else {
            str2 = str;
        }
        t8a t8aVar = new t8a(this, getContext(), str2, str);
        this.N0 = t8aVar;
        t8aVar.m2 = new c89(this, (byte) 10);
        t8aVar.setOnDismissListener(new j8a(this, b));
        this.N0.show();
    }

    public final void j() {
        f8a f8aVar = this.t0;
        an.r(f8aVar);
        if (this.W && this.q0 && !this.M0) {
            an.i3(f8aVar, 3000L);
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
                this.s0.setInterpolator(d93.f);
                this.s0.addUpdateListener(new h8a(this, b));
                this.s0.addListener(new s8a(this, (byte) 2));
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
                this.b0.setInterpolator(d93.f);
                this.b0.addUpdateListener(new h8a(this, (byte) 2));
                this.b0.addListener(new s8a(this, (byte) 0));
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
        x8a x8aVar = this.f;
        x8aVar.i();
        this.N.a(false);
        ValueAnimator valueAnimator = this.Y;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.Y = null;
        }
        float f = z ? 1.0f : 0.0f;
        if (!z2 || x8aVar.getWidth() <= 0) {
            n(f);
        } else {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.X, f);
            this.Y = ofFloat;
            ofFloat.setDuration(250L);
            this.Y.setInterpolator(d93.f);
            this.Y.addUpdateListener(new h8a(this, b));
            this.Y.addListener(new s8a(this, (byte) 1));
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
        x8a x8aVar = this.f;
        x8aVar.requestLayout();
        x8aVar.invalidate();
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        w4b w4bVar = this.N;
        if (w4bVar.L) {
            w4bVar.a(true);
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
        x8a x8aVar = this.f;
        setContentView(x8aVar, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 51;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.flags = (-2147286656) | i;
        attributes.softInputMode = 48;
        boolean z = a41.a;
        attributes.flags = i | (-2147278464);
        an.j2();
        an.m(attributes);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30) {
            attributes.setFitInsetsTypes(0);
        }
        window.setAttributes(attributes);
        x8aVar.setSystemUiVisibility(1792);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        if (i2 >= 29) {
            window.setNavigationBarContrastEnforced(false);
            window.setStatusBarContrastEnforced(false);
        }
        kbh.a(window);
        this.p0 = (this.a.getWindow().getDecorView().getSystemUiVisibility() & TLObject.FLAG_13) != 0;
        g9a g9aVar = new g9a(window.getDecorView());
        int i3 = Build.VERSION.SDK_INT;
        mbh aafVar = i3 >= 35 ? new aaf(window, g9aVar) : i3 >= 30 ? new z9f(window, g9aVar) : i3 >= 26 ? new y9f(window, g9aVar) : new x9f(window, g9aVar);
        aafVar.d();
        aafVar.f();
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
            this.B0.addUpdateListener(new h8a(this, b));
            this.B0.start();
        }
        r();
    }

    public final void q() {
        if (this.M0) {
            return;
        }
        wg2 wg2Var = this.c;
        boolean z = wg2Var.w;
        c8 c8Var = this.S;
        if (!z) {
            c8Var.setSubtext(null);
        } else {
            c8Var.setSubtext(an.h0(ConnectionsManager.getInstance(this.b.a).getCurrentTime() - wg2Var.b.record_start_date, false, false));
            an.i3(this.R0, 1000L);
        }
    }

    public final void r() {
        boolean g = g();
        int i = g ? R.drawable.voice_minimize : R.drawable.voice_expand;
        String M0 = qo6.M0(!this.y0 ? 2131742837 : g ? 2131742805 : 2131742823, null);
        zk2 zk2Var = this.L;
        ((ImageView) zk2Var.b).setImageResource(i);
        ((TextView) zk2Var.d).setText(M0);
        zk2Var.setContentDescription(M0);
        boolean z = this.y0;
        ((ImageView) zk2Var.b).setEnabled(z);
        zk2Var.setAlpha(z ? 1.0f : 0.5f);
    }

    public final void s() {
        String str;
        kq7 w1 = kq7.w1(this.b.a);
        wg2 wg2Var = this.c;
        TLRPC.Chat O0 = w1.O0(Long.valueOf(wg2Var.c));
        if (O0 != null) {
            this.d = O0;
        }
        if (TextUtils.isEmpty(wg2Var.b.title)) {
            TLRPC.Chat chat = this.d;
            str = chat != null ? chat.title : "";
        } else {
            str = wg2Var.b.title;
        }
        n4b n4bVar = this.I;
        if (!TextUtils.equals(n4bVar.getTitle(), str)) {
            n4bVar.setTitle(str);
        }
        if (n4bVar.getTitleTextView() != null && (n4bVar.getTitleTextView().getRightDrawable() == null || this.z0 != wg2Var.w)) {
            this.z0 = wg2Var.w;
            n4bVar.getTitleTextView().i(null);
            n4bVar.getTitleTextView().i(this.O);
        }
        boolean z = false;
        n4bVar.setSubtitle(qo6.G(wg2Var.b.participants_count, "ViewersWatching", new Object[0]));
        boolean w = yg2.w(14, this.d);
        boolean z2 = yg2.t0(this.d) || yg2.y(3, this.d);
        this.Q.setVisibility(z2 ? 0 : 8);
        this.R.setVisibility(w ? 0 : 8);
        int i = w ? 0 : 8;
        c8 c8Var = this.S;
        c8Var.setVisibility(i);
        this.T.setVisibility(w ? 0 : 8);
        this.P.setVisibility((w || z2) ? 0 : 8);
        c8Var.setText(qo6.M0(wg2Var.w ? 2131742768 : 2131742793, null));
        if (yg2.t0(this.d) || (yg2.N(this.d) && yg2.w(3, this.d))) {
            z = true;
        }
        zk2 zk2Var = this.K;
        ((ImageView) zk2Var.b).setEnabled(z);
        zk2Var.setAlpha(z ? 1.0f : 0.5f);
        an.r(this.R0);
        q();
        p();
    }

    @Override // android.app.Dialog
    public final void show() {
        hv8 hv8Var;
        super.show();
        k5 k5Var = this.b;
        e38.f(k5Var.a).a(this, e38.x2);
        e38.f(k5Var.a).a(this, e38.O0);
        e38.f(k5Var.a).a(this, e38.V);
        e38.e().a(this, e38.E2);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.registerStateListener(this);
        }
        this.a.d1.add(this.O0);
        c9a c9aVar = c9a.w;
        if (c9aVar != null && (hv8Var = c9aVar.a) != null && hv8Var.g()) {
            c9a c9aVar2 = c9a.w;
            if (c9aVar2.a != null) {
                fv8 fv8Var = c9aVar2.e;
                c9aVar2.e = null;
                c9aVar2.b.a = null;
                c9aVar2.a.a(new pu9(c9aVar2, fv8Var, (byte) 5));
                an.h3(new w07((byte) 20));
            }
        }
        pl5.s5 = true;
        e38.e().k(e38.G2, new Object[0]);
        wm5.k(this.a);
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
        g9a g9aVar = new g9a(window.getDecorView());
        int i = Build.VERSION.SDK_INT;
        mbh aafVar = i >= 35 ? new aaf(window, g9aVar) : i >= 30 ? new z9f(window, g9aVar) : i >= 26 ? new y9f(window, g9aVar) : new x9f(window, g9aVar);
        aafVar.e(!this.W && this.p0 && this.f.g() > this.U.b / 2);
        if (!g() || this.q0) {
            aafVar.g();
        } else {
            aafVar.a();
        }
    }

    public final void u() {
        boolean z;
        View findViewById;
        if (!this.M0 && !this.K0) {
            x8a x8aVar = this.f;
            if (x8aVar.isShown() && x8aVar.getAlpha() >= 1.0f && x8aVar.getTranslationY() == 0.0f && (this.X >= 1.0f || x8aVar.g() <= 0)) {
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
