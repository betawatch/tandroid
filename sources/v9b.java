// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.RectF;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.text.Editable;
import android.util.LongSparseArray;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.SurfaceView;
import android.view.View;
import android.view.WindowManager;
import android.window.OnBackInvokedDispatcher;
import java.util.ArrayList;
import java.util.WeakHashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.l;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class v9b implements fq7, sh0 {
    public static boolean A1;
    public static i0d C1;
    public static boolean D1;
    public static boolean G1;
    public boolean A0;
    public final ArrayList B0;
    public my C0;
    public u9b D0;
    public gb6 E0;
    public js5 F0;
    public SurfaceView G0;
    public hb6 H0;
    public boolean I;
    public Uri I0;
    public ValueAnimator J;
    public x40 J0;
    public ValueAnimator K;
    public boolean K0;
    public ValueAnimator L;
    public boolean L0;
    public long M;
    public final ep M0;
    public int N;
    public boolean N0;
    public float O;
    public boolean O0;
    public float P;
    public final ArrayList P0;
    public t3b Q;
    public boolean Q0;
    public float R;
    public g3b R0;
    public float S;
    public int S0;
    public float T;
    public nmc T0;
    public float U;
    public boolean U0;
    public float V;
    public boolean V0;
    public float W;
    public i0d W0;
    public int X0;
    public float Y;
    public boolean Y0;
    public float Z;
    public int[] Z0;
    public float a0;
    public boolean a1;
    public float b0;
    public boolean b1;
    public float c0;
    public boolean c1;
    public float d0;
    public boolean d1;
    public boolean e0;
    public final p88 e1;
    public final e f;
    public float f0;
    public boolean f1;
    public boolean g0;
    public i4b g1;
    public int h;
    public float h0;
    public final LongSparseIntArray h1;
    public float i0;
    public boolean i1;
    public boolean j0;
    public boolean j1;
    public boolean k0;
    public boolean k1;
    public boolean l0;
    public boolean l1;
    public GestureDetector m0;
    public boolean m1;
    public WindowManager n;
    public boolean n0;
    public boolean n1;
    public boolean o0;
    public boolean o1;
    public boolean p0;
    public boolean p1;
    public boolean q0;
    public x7b q1;
    public WindowManager.LayoutParams r;
    public m9b r0;
    public p88 r1;
    public k9b s;
    public boolean s1;
    public int t0;
    public float t1;
    public boolean u0;
    public boolean u1;
    public float v0;
    public boolean v1;
    public l9b w;
    public final s9b w0;
    public long w1;
    public p3a x;
    public r9b x0;
    public ef9 x1;
    public boolean y;
    public Dialog y0;
    public ValueAnimator y1;
    public sh0 z0;
    public boolean z1;
    public static final ArrayList B1 = new ArrayList();
    public static float E1 = 1.0f;
    public static boolean F1 = true;
    public static final LongSparseArray H1 = new LongSparseArray();
    public boolean a = yda.W;
    public boolean b = true;
    public boolean c = false;
    public boolean d = false;
    public boolean e = true;
    public final e53 H = new e53();
    public final RectF X = new RectF();
    public final float[] s0 = new float[2];

    public v9b(e eVar) {
        s9b s9bVar = new s9b();
        s9bVar.k = 1.0f;
        this.w0 = s9bVar;
        this.B0 = new ArrayList();
        this.K0 = true;
        this.M0 = new ep((int[]) null);
        this.P0 = new ArrayList();
        this.c1 = false;
        this.e1 = new p88(this, (byte) 4);
        this.h1 = new LongSparseIntArray();
        new Paint(1);
        this.f = eVar;
    }

    public static boolean B(n57 n57Var) {
        if (C1 != null) {
            return (n57Var.D == 23 || n57Var.n5()) && !D1 && C1.messageId == n57Var.j1() && C1.messageType != 3;
        }
        return false;
    }

    public static void N(long j, i0d i0dVar, Editable editable) {
        if (j == 0 || i0dVar == null) {
            return;
        }
        H1.put(j + (j >> 16) + (i0dVar.id << 16), editable);
    }

    public static CharSequence y(long j, i0d i0dVar) {
        if (j == 0 || i0dVar == null) {
            return "";
        }
        return (CharSequence) H1.get(j + (j >> 16) + (i0dVar.id << 16), "");
    }

    public final boolean A() {
        e eVar;
        if (this.a1 || this.c1 || this.b1 || this.O0 || this.u0 || this.y || this.y0 != null || this.z0 != null || this.K0 || this.L0 || this.Y != 1.0f || this.i0 != 0.0f || this.l1) {
            return true;
        }
        if ((this.o1 && this.a) || this.n1 || this.m1 || this.s1 || this.Z != 0.0f || this.x1 != null) {
            return true;
        }
        return (!this.b || (eVar = this.f) == null || eVar.getLastStoryViewer() == this) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        i0d i0dVar;
        f98 currentPeerView;
        int selectedPosition;
        this.d = true;
        s9b s9bVar = this.w0;
        ImageReceiver imageReceiver = s9bVar.b;
        if (imageReceiver != null) {
            imageReceiver.t0(true, true);
        }
        ImageReceiver imageReceiver2 = s9bVar.c;
        if (imageReceiver2 != null) {
            imageReceiver2.setAlpha(1.0f);
            s9bVar.c.t0(true, true);
        }
        if (this.R0 != null && (currentPeerView = this.r0.getCurrentPeerView()) != null && (selectedPosition = currentPeerView.getSelectedPosition()) >= 0 && selectedPosition < this.R0.i.size()) {
            this.X0 = ((n57) this.R0.i.get(selectedPosition)).j1();
        }
        if (this.x0 != null) {
            long currentDialogId = this.r0.getCurrentDialogId();
            int i = this.X0;
            if (this.R0 instanceof i3b) {
                f98 currentPeerView2 = this.r0.getCurrentPeerView();
                int selectedPosition2 = currentPeerView2 == null ? 0 : currentPeerView2.getSelectedPosition();
                if (currentPeerView2 != null) {
                    ArrayList arrayList = currentPeerView2.Z0;
                    if (selectedPosition2 >= 0 && selectedPosition2 < arrayList.size()) {
                        i0dVar = (i0d) arrayList.get(selectedPosition2);
                        if (i0dVar != null) {
                            currentDialogId = i0dVar.dialogId;
                            i = i0dVar.id;
                        }
                    }
                }
                i0dVar = null;
                if (i0dVar != null) {
                }
            }
            this.x0.F(currentDialogId, i, new p88(this, (byte) 5));
        }
    }

    public final void D(boolean z) {
        Activity X = pm.X(this.f.getContext());
        if (X != null) {
            try {
                X.setRequestedOrientation(z ? 1 : -1);
            } catch (Exception unused) {
            }
            if (z) {
                X.getWindow().addFlags(128);
            } else {
                X.getWindow().clearFlags(128);
            }
        }
    }

    public final void E(int i, Context context, i0d i0dVar, w3b w3bVar) {
        if (i0dVar != null) {
            this.h = i;
            if (i0dVar.dialogId <= 0 || rd7.w1(i).b2(Long.valueOf(i0dVar.dialogId)) != null) {
                if (i0dVar.dialogId >= 0 || rd7.w1(this.h).O0(Long.valueOf(-i0dVar.dialogId)) != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Long.valueOf(i0dVar.dialogId));
                    F(i, context, i0dVar, arrayList, 0, null, null, w3bVar, false);
                }
            }
        }
    }

    public final void F(int i, Context context, i0d i0dVar, ArrayList arrayList, int i2, g3b g3bVar, nmc nmcVar, r9b r9bVar, boolean z) {
        OnBackInvokedDispatcher findOnBackInvokedDispatcher;
        boolean G12 = pm.G1(context);
        ArrayList arrayList2 = this.B0;
        if (!G12) {
            arrayList2.clear();
            return;
        }
        ValueAnimator valueAnimator = this.J;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.J = null;
        }
        if (this.q0) {
            arrayList2.clear();
            return;
        }
        E1 = 1.0f;
        u9b u9bVar = this.D0;
        if (u9bVar != null) {
            u9bVar.setSpeed(1.0f);
        }
        byte b = 1;
        boolean z2 = (pm.S1() || this.u1) ? false : true;
        this.b = z2;
        this.a = yda.W && z2;
        this.X0 = i0dVar == null ? 0 : i0dVar.messageId;
        this.Q0 = i0dVar != null && g3bVar == null && nmcVar == null;
        this.V0 = false;
        if (i0dVar != null) {
            this.W0 = i0dVar;
            C1 = i0dVar;
        }
        this.R0 = g3bVar;
        this.T0 = nmcVar;
        this.x0 = r9bVar;
        this.U0 = z;
        this.h = i;
        this.a0 = 0.0f;
        this.b0 = 0.0f;
        m9b m9bVar = this.r0;
        if (m9bVar != null) {
            m9bVar.setHorizontalProgressToDismiss(0.0f);
            this.r0.J0 = 0;
        }
        this.h0 = 0.0f;
        this.d0 = 0.0f;
        this.p0 = false;
        this.Z = 0.0f;
        this.q0 = true;
        this.d1 = false;
        this.c1 = false;
        this.h1.clear();
        pm.r(this.e1);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.r = layoutParams;
        layoutParams.height = -1;
        layoutParams.format = -3;
        layoutParams.width = -1;
        layoutParams.gravity = 51;
        layoutParams.type = 99;
        layoutParams.softInputMode = 16;
        pm.m(layoutParams);
        this.r.flags = -2147417728;
        this.K0 = false;
        this.f1 = false;
        e R = LaunchActivity.R();
        if (this.s == null) {
            this.m0 = new GestureDetector(new q2a(this, b));
            this.s = new k9b(this, context, R);
        }
        byte b2 = 3;
        if (this.w == null) {
            this.w = new l9b(this, context);
            m9b m9bVar2 = new m9b(this, this.h, context, this, this.H);
            this.r0 = m9bVar2;
            m9bVar2.setDelegate(new n9b(this, g3bVar, arrayList, context));
            this.w.addView(this.r0, f2i.e(-1, -1, 1));
            this.C0 = new my(context);
            if (this.a) {
                SurfaceView surfaceView = new SurfaceView(context);
                this.G0 = surfaceView;
                surfaceView.setZOrderMediaOverlay(false);
                this.G0.setZOrderOnTop(false);
                this.C0.addView(this.G0);
            } else {
                js5 js5Var = new js5(b2, context, this);
                this.F0 = js5Var;
                this.C0.addView(js5Var);
            }
            hb6 hb6Var = new hb6(context, this.h);
            this.H0 = hb6Var;
            hb6Var.setVisibility(8);
            this.C0.addView(this.H0);
            i4b i4bVar = new i4b(context);
            Paint paint = new Paint(1);
            i4bVar.a = paint;
            i4bVar.c = new wq9(i4bVar, (byte) 14);
            i4bVar.d = new un(i4bVar);
            i4bVar.e = new un(i4bVar);
            paint.setColor(-1);
            this.g1 = i4bVar;
            this.w.addView(i4bVar, f2i.d(-1, -1.0f, 0, 4.0f, 0.0f, 4.0f, 0.0f));
        }
        hb6 hb6Var2 = this.H0;
        if (hb6Var2 != null) {
            hb6Var2.setAccount(this.h);
        }
        pm.F2(this.C0);
        this.s.addView(this.C0);
        SurfaceView surfaceView2 = this.G0;
        byte b3 = 4;
        if (surfaceView2 != null) {
            surfaceView2.setVisibility(4);
        }
        pm.F2(this.w);
        this.s.addView(this.w);
        this.s.setClipChildren(false);
        if (this.Q0) {
            W();
        }
        m9b m9bVar3 = this.r0;
        if (g3bVar != null) {
            m9bVar3.D(this.h, g3bVar.d, g3bVar.h());
        } else {
            int i3 = this.h;
            m9bVar3.E0 = arrayList;
            m9bVar3.C0 = i3;
            m9bVar3.setAdapter(null);
            m9bVar3.setAdapter(m9bVar3.D0);
            m9bVar3.setCurrentItem(i2);
            m9bVar3.G0 = true;
        }
        this.n = (WindowManager) context.getSystemService("window");
        if (R == null || R.getLayoutContainer() == null || R.isSupportEdgeToEdge()) {
            this.b = false;
        }
        this.c = this.b && R != null && R.isSupportEdgeToEdge();
        l9b l9bVar = this.w;
        d4b d4bVar = new d4b(this, b2);
        WeakHashMap weakHashMap = eqf.a;
        wpf.i(l9bVar, d4bVar);
        boolean z3 = this.b;
        k9b k9bVar = this.s;
        if (z3) {
            pm.F2(k9bVar);
            this.s.setTag(R.id.sheet_attached_to_fragment_tag, new Object());
            R.getLayoutContainer().addView(this.s);
            if (!this.c) {
                pm.a3(R.getParentActivity(), R.getClassGuid());
            }
        } else {
            k9bVar.setFocusable(false);
            this.w.setFocusable(false);
            this.w.setSystemUiVisibility(1792);
            pm.x3(this.n, this.s, this.r);
            this.n.addView(this.s, this.r);
            if (Build.VERSION.SDK_INT >= 33 && (findOnBackInvokedDispatcher = this.s.findOnBackInvokedDispatcher()) != null) {
                findOnBackInvokedDispatcher.registerOnBackInvokedCallback(0, new iq(this, b3));
            }
        }
        this.s.requestLayout();
        D1 = true;
        W();
        this.Y = 0.0f;
        l();
        A1 = true;
        if (F1) {
            F1 = false;
            G1 = ((AudioManager) this.s.getContext().getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND)).getRingerMode() != 2;
        }
        if (this.b) {
            D(true);
        }
        if (!this.b) {
            B1.add(this);
        }
        if (R != null) {
            pm.x1(R.getFragmentView());
        }
    }

    public final void G(Context context, int i, g3b g3bVar, w3b w3bVar) {
        this.h = yhf.w0;
        ArrayList arrayList = new ArrayList();
        arrayList.add(Long.valueOf(g3bVar.d));
        this.S0 = i;
        K(context, null, arrayList, 0, g3bVar, null, w3bVar, false);
    }

    public final void H(Context context, long j, r9b r9bVar) {
        ArrayList<i0d> arrayList;
        this.h = yhf.w0;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Long.valueOf(j));
        o3b S1 = rd7.w1(this.h).S1();
        int i = S1.a;
        nmc x = S1.x(j);
        if (x != null) {
            int i2 = 0;
            while (true) {
                int size = x.stories.size();
                arrayList = x.stories;
                if (i2 >= size) {
                    break;
                }
                if (c4b.w(i, arrayList.get(i2))) {
                    x.stories.remove(i2);
                    i2--;
                }
                i2++;
            }
            if (arrayList.isEmpty() && !S1.K(j)) {
                S1.g.remove(x);
                S1.h.remove(x);
                jq7.f(i).k(jq7.E5, new Object[0]);
            }
        }
        K(context, null, arrayList2, 0, null, null, r9bVar, false);
    }

    public final void I(Context context, nmc nmcVar, mq6 mq6Var) {
        ArrayList<i0d> arrayList;
        if (nmcVar == null || (arrayList = nmcVar.stories) == null || arrayList.isEmpty()) {
            this.B0.clear();
            return;
        }
        this.h = yhf.w0;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Long.valueOf(pth.n(nmcVar.peer)));
        K(context, nmcVar.stories.get(0), arrayList2, 0, null, nmcVar, mq6Var, false);
    }

    public final void J(Context context, i0d i0dVar, w3b w3bVar) {
        E(yhf.w0, context, i0dVar, w3bVar);
    }

    public final void K(Context context, i0d i0dVar, ArrayList arrayList, int i, g3b g3bVar, nmc nmcVar, r9b r9bVar, boolean z) {
        F(yhf.w0, context, i0dVar, arrayList, i, g3bVar, nmcVar, r9bVar, z);
    }

    public final void L(e eVar) {
        e R = LaunchActivity.R();
        if (R == null) {
            return;
        }
        if (this.b) {
            R.presentFragment(eVar);
        } else {
            R.presentFragment(eVar);
            o(false);
        }
    }

    public final void M() {
        ArrayList arrayList;
        this.I0 = null;
        O(false);
        c(true);
        u9b u9bVar = this.D0;
        if (u9bVar != null) {
            u9bVar.release(null);
            this.D0 = null;
        }
        hb6 hb6Var = this.H0;
        if (hb6Var != null) {
            hb6Var.e(0L, null);
        }
        gb6 gb6Var = this.E0;
        if (gb6Var != null && !kb6.a(gb6Var)) {
            gb6 gb6Var2 = this.E0;
            if (gb6Var2.n) {
                gb6Var2.d();
            } else {
                gb6Var2.h();
            }
        }
        this.E0 = null;
        kb6 kb6Var = kb6.H;
        if (kb6Var != null && kb6Var.c == this) {
            kb6Var.c = null;
            ib6 ib6Var = kb6Var.w;
            LaunchActivity launchActivity = kb6Var.x;
            if (launchActivity != null) {
                if (launchActivity != null) {
                    launchActivity.d1.remove(ib6Var);
                }
                kb6Var.x = null;
            }
            bh8 bh8Var = kb6Var.a;
            if (bh8Var != null && bh8Var.f()) {
                bh8 bh8Var2 = kb6Var.a;
                if (bh8Var2.c == 0) {
                    kb6Var.a = null;
                    kb6Var.c(null);
                    bh8Var2.h();
                }
            }
        }
        int i = 0;
        while (true) {
            arrayList = this.P0;
            if (i >= arrayList.size()) {
                break;
            }
            ((u9b) arrayList.get(i)).release(null);
            i++;
        }
        arrayList.clear();
        xj6 xj6Var = rd7.w1(this.h).S1().m;
        for (int i2 = 0; i2 < xj6Var.m(); i2++) {
            ((esf) xj6Var.n(i2)).b(false);
        }
        if (this.b) {
            D(false);
        }
        e eVar = this.f;
        if (eVar != null) {
            eVar.removeSheet(this);
        }
        B1.remove(this);
        this.B0.clear();
        this.i0 = 0.0f;
        C1 = null;
    }

    public final void O(boolean z) {
        this.u0 = z;
        if (z) {
            wq9 wq9Var = this.g1.c;
            pm.r(wq9Var);
            wq9Var.run();
        }
        U();
    }

    public final void P(boolean z) {
        f98 currentPeerView;
        f98 currentPeerView2;
        e98 e98Var;
        u9b u9bVar;
        x40 x40Var;
        if (this.d1 != z) {
            this.d1 = z;
            if (z && !this.i1 && (currentPeerView2 = this.r0.getCurrentPeerView()) != null && (e98Var = currentPeerView2.s1) != null && !e98Var.f && e98Var.b == null) {
                if (!this.o0 && !this.n0 && (x40Var = this.J0) != null && ((u9b) x40Var.c) != null) {
                    currentPeerView2.G0.invalidate();
                    yx0.e.a();
                }
                x40 x40Var2 = this.J0;
                if (x40Var2 != null && (u9bVar = (u9b) x40Var2.c) != null && !this.o0) {
                    u9bVar.setSeeking(true);
                }
                this.o0 = true;
            }
            U();
            m9b m9bVar = this.r0;
            if (m9bVar == null || (currentPeerView = m9bVar.getCurrentPeerView()) == null) {
                return;
            }
            currentPeerView.setLongpressed(this.d1);
        }
    }

    public final void Q(boolean z) {
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (!this.b || launchActivity == null) {
            return;
        }
        if (z) {
            this.A0 = pm.Q0(launchActivity.getWindow());
        }
        if (this.A0) {
            pm.m3(launchActivity, !z);
        }
    }

    public final void R() {
        k27 k27Var;
        ou3 editField;
        f98 currentPeerView = this.r0.getCurrentPeerView();
        if (currentPeerView == null || currentPeerView.F1 == null || (((k27Var = currentPeerView.F2) != null && k27Var.getVisibility() == 0) || (editField = currentPeerView.F1.getEditField()) == null)) {
            f();
            return;
        }
        editField.requestFocus();
        pm.J3(editField);
        pm.i3(new p88(this, (byte) 6), 200L);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void S() {
        e eVar;
        Activity X;
        x40 x40Var;
        if (this.E0 == null || (eVar = this.f) == null || this.H0 == null || (X = pm.X(eVar.getContext())) == null) {
            return;
        }
        gb6 gb6Var = this.E0;
        Bitmap bitmap = this.H0.getBitmap();
        kb6 kb6Var = kb6.H;
        if (kb6Var == null) {
            kb6Var = new kb6();
            kb6.H = kb6Var;
        }
        bh8 bh8Var = kb6Var.a;
        if (bh8Var != null && bh8Var.f()) {
            bh8 bh8Var2 = kb6Var.a;
            if (bh8Var2.c != 0) {
                if (kb6Var.b != gb6Var) {
                    bh8Var2.b();
                }
                this.E0 = null;
                x40Var = this.J0;
                if (x40Var != null) {
                    x40Var.b = null;
                }
                this.H0.e(0L, null);
                o(true);
            }
        }
        kb6Var.c = this;
        kb6Var.c(gb6Var);
        bh8 bh8Var3 = kb6Var.a;
        if (bh8Var3 == null || !bh8Var3.f()) {
            kb6Var.a = cc3.b().i(kb6Var);
        }
        ch8 i = kb6Var.a.i(X, bitmap, true);
        if (i != null) {
            if (gb6Var instanceof fq9) {
                mb6 mb6Var = new mb6(i);
                kb6Var.f = mb6Var;
                ((fq9) gb6Var).L(mb6Var);
            } else {
                kb6Var.e = new zg8(i);
                kb6Var.e().a = kb6Var.e;
                ((zp9) gb6Var).L(kb6Var.e());
            }
            gb6Var.F(1.0f);
            String str = "floating, call " + gb6Var.j();
            if (i21.a) {
                xc4.b("live story pip: ".concat(str));
            }
            this.E0 = null;
            x40Var = this.J0;
            if (x40Var != null) {
            }
            this.H0.e(0L, null);
            o(true);
        }
    }

    public final void T() {
        boolean z = G1;
        G1 = !z;
        u9b u9bVar = this.D0;
        int i = 0;
        if (u9bVar != null) {
            u9bVar.setAudioEnabled(z, false);
        }
        while (true) {
            ArrayList arrayList = this.P0;
            if (i >= arrayList.size()) {
                break;
            }
            ((u9b) arrayList.get(i)).setAudioEnabled(!G1, true);
            i++;
        }
        f98 currentPeerView = this.r0.getCurrentPeerView();
        if (currentPeerView != null) {
            currentPeerView.b1.a(G1, true);
        }
        if (G1) {
            return;
        }
        this.g1.b();
    }

    public final void U() {
        if (this.r0 == null) {
            return;
        }
        boolean A = A();
        if (this.b) {
            e eVar = this.f;
            if (eVar.isPaused() || !eVar.isLastFragment()) {
                A = true;
            }
        }
        if (l.u().Z) {
            A = true;
        }
        this.r0.setPaused(A);
        u9b u9bVar = this.D0;
        if (u9bVar != null) {
            if (A) {
                u9bVar.pause();
            } else {
                u9bVar.play(E1);
            }
        }
        this.r0.H0 = (this.y || this.K0 || this.L0 || this.d1 || this.i1 || this.i0 != 0.0f || this.m1) ? false : true;
    }

    public final void V() {
        float l = Utilities.l(Math.abs(Math.max(this.b0, this.a0) / pm.M(80.0f)));
        if (this.Z != l) {
            this.Z = l;
            l();
            f98 currentPeerView = this.r0.getCurrentPeerView();
            if (currentPeerView != null && currentPeerView.b2) {
                currentPeerView.invalidate();
            }
            gb6 gb6Var = this.E0;
            if (gb6Var != null) {
                gb6Var.F((1.0f - this.Z) * this.Y);
            }
        }
        k9b k9bVar = this.s;
        if (k9bVar != null) {
            k9bVar.invalidate();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0079 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void W() {
        int i;
        i0d i0dVar;
        g3b g3bVar;
        long j;
        int i2;
        if (this.x0 == null) {
            this.Y0 = false;
            this.S = 0.0f;
            this.R = 0.0f;
            return;
        }
        s9b s9bVar = this.w0;
        ImageReceiver imageReceiver = s9bVar.b;
        if (imageReceiver != null) {
            imageReceiver.t0(true, true);
        }
        ImageReceiver imageReceiver2 = s9bVar.c;
        if (imageReceiver2 != null) {
            imageReceiver2.setAlpha(1.0f);
            s9bVar.c.t0(true, true);
        }
        f98 currentPeerView = this.r0.getCurrentPeerView();
        int selectedPosition = currentPeerView == null ? 0 : currentPeerView.getSelectedPosition();
        if (currentPeerView != null) {
            ArrayList arrayList = currentPeerView.Z0;
            if (selectedPosition >= 0 && selectedPosition < arrayList.size()) {
                i = ((i0d) arrayList.get(selectedPosition)).id;
                if (currentPeerView != null) {
                    ArrayList arrayList2 = currentPeerView.Z0;
                    if (selectedPosition >= 0 && selectedPosition < arrayList2.size()) {
                        i0dVar = (i0d) arrayList2.get(selectedPosition);
                        if (i0dVar == null && this.Q0) {
                            i0dVar = this.W0;
                        }
                        long currentDialogId = this.r0.getCurrentDialogId();
                        g3bVar = this.R0;
                        if (!(g3bVar instanceof b3b) && i0dVar != null) {
                            currentDialogId = i0dVar.dialogId;
                            i = i0dVar.messageId;
                        } else if (!(g3bVar instanceof i3b) && i0dVar != null) {
                            currentDialogId = i0dVar.dialogId;
                            i = i0dVar.id;
                        } else if (g3bVar != null) {
                            i = this.S0;
                        }
                        j = currentDialogId;
                        i2 = i;
                        s9bVar.a = null;
                        s9bVar.m = null;
                        s9bVar.b = null;
                        s9bVar.c = null;
                        s9bVar.e = null;
                        s9bVar.f = null;
                        s9bVar.g = null;
                        s9bVar.d = null;
                        s9bVar.l = null;
                        s9bVar.h = 0.0f;
                        s9bVar.i = 0.0f;
                        s9bVar.o = 0;
                        s9bVar.j = null;
                        s9bVar.k = 1.0f;
                        if (!this.x0.q(j, this.X0, i2, i0dVar == null ? -1 : i0dVar.messageType, s9bVar)) {
                            this.Y0 = false;
                            this.S = 0.0f;
                            this.R = 0.0f;
                            return;
                        }
                        s9bVar.o = i2;
                        View view = s9bVar.a;
                        if (view == null) {
                            this.Y0 = false;
                            this.S = 0.0f;
                            this.R = 0.0f;
                            return;
                        }
                        int[] iArr = new int[2];
                        view.getLocationOnScreen(iArr);
                        View view2 = s9bVar.a;
                        if (view2 instanceof nb2) {
                            iArr[1] = view2.getPaddingTop() + iArr[1];
                        }
                        float f = iArr[0];
                        this.O = f;
                        this.P = iArr[1];
                        KeyEvent.Callback callback = s9bVar.a;
                        if (callback instanceof t3b) {
                            this.Q = (t3b) callback;
                        } else {
                            this.Q = null;
                        }
                        this.Y0 = false;
                        ImageReceiver imageReceiver3 = s9bVar.b;
                        if (imageReceiver3 != null) {
                            this.R = imageReceiver3.q() + f;
                            this.S = s9bVar.b.r() + iArr[1];
                            ImageReceiver imageReceiver4 = s9bVar.b;
                            float f2 = imageReceiver4.Q0;
                            this.V = f2;
                            this.W = imageReceiver4.R0;
                            a4b a4bVar = s9bVar.m;
                            if (a4bVar != null) {
                                this.V = a4bVar.b() * f2;
                                this.W = s9bVar.m.b() * this.W;
                            }
                            if (s9bVar.a.getParent() instanceof View) {
                                View view3 = (View) s9bVar.a.getParent();
                                this.R = (view3.getScaleX() * s9bVar.b.q()) + iArr[0];
                                this.S = (view3.getScaleY() * s9bVar.b.r()) + iArr[1];
                                this.V = view3.getScaleX() * this.V;
                                this.W = view3.getScaleY() * this.W;
                            }
                            this.Y0 = true;
                        } else {
                            ImageReceiver imageReceiver5 = s9bVar.c;
                            if (imageReceiver5 != null) {
                                this.R = imageReceiver5.q() + f;
                                this.S = s9bVar.c.r() + iArr[1];
                                ImageReceiver imageReceiver6 = s9bVar.c;
                                this.V = imageReceiver6.Q0;
                                this.W = imageReceiver6.R0;
                                this.Z0 = imageReceiver6.a1;
                            }
                        }
                        s9bVar.g.getLocationOnScreen(iArr);
                        float f3 = s9bVar.h;
                        if (f3 == 0.0f && s9bVar.i == 0.0f) {
                            this.T = 0.0f;
                            this.U = 0.0f;
                            return;
                        } else {
                            float f4 = iArr[1];
                            this.T = f3 + f4;
                            this.U = f4 + s9bVar.i;
                            return;
                        }
                    }
                }
                i0dVar = null;
                if (i0dVar == null) {
                    i0dVar = this.W0;
                }
                long currentDialogId2 = this.r0.getCurrentDialogId();
                g3bVar = this.R0;
                if (!(g3bVar instanceof b3b)) {
                }
                if (!(g3bVar instanceof i3b)) {
                }
                if (g3bVar != null) {
                }
                j = currentDialogId2;
                i2 = i;
                s9bVar.a = null;
                s9bVar.m = null;
                s9bVar.b = null;
                s9bVar.c = null;
                s9bVar.e = null;
                s9bVar.f = null;
                s9bVar.g = null;
                s9bVar.d = null;
                s9bVar.l = null;
                s9bVar.h = 0.0f;
                s9bVar.i = 0.0f;
                s9bVar.o = 0;
                s9bVar.j = null;
                s9bVar.k = 1.0f;
                if (!this.x0.q(j, this.X0, i2, i0dVar == null ? -1 : i0dVar.messageType, s9bVar)) {
                }
            }
        }
        i = 0;
        if (currentPeerView != null) {
        }
        i0dVar = null;
        if (i0dVar == null) {
        }
        long currentDialogId22 = this.r0.getCurrentDialogId();
        g3bVar = this.R0;
        if (!(g3bVar instanceof b3b)) {
        }
        if (!(g3bVar instanceof i3b)) {
        }
        if (g3bVar != null) {
        }
        j = currentDialogId22;
        i2 = i;
        s9bVar.a = null;
        s9bVar.m = null;
        s9bVar.b = null;
        s9bVar.c = null;
        s9bVar.e = null;
        s9bVar.f = null;
        s9bVar.g = null;
        s9bVar.d = null;
        s9bVar.l = null;
        s9bVar.h = 0.0f;
        s9bVar.i = 0.0f;
        s9bVar.o = 0;
        s9bVar.j = null;
        s9bVar.k = 1.0f;
        if (!this.x0.q(j, this.X0, i2, i0dVar == null ? -1 : i0dVar.messageType, s9bVar)) {
        }
    }

    @Override // sh0
    public final void a(boolean z) {
        o(true);
    }

    public final void c(boolean z) {
        boolean z2 = i21.a;
        boolean z3 = !this.q0 || z;
        if (this.e != z3) {
            this.e = z3;
            SurfaceView surfaceView = this.G0;
            if (surfaceView != null) {
                surfaceView.setSecure(!z3);
            }
            hb6 hb6Var = this.H0;
            if (hb6Var != null) {
                hb6Var.setSecure(!z3);
            }
            if (this.b) {
                e eVar = this.f;
                if (eVar.getParentActivity() != null) {
                    if (z3) {
                        eVar.getParentActivity().getWindow().clearFlags(TLObject.FLAG_13);
                        pm.j2();
                        return;
                    } else {
                        eVar.getParentActivity().getWindow().addFlags(TLObject.FLAG_13);
                        pm.j2();
                        return;
                    }
                }
                return;
            }
            WindowManager.LayoutParams layoutParams = this.r;
            if (z3) {
                layoutParams.flags &= -8193;
                pm.j2();
            } else {
                layoutParams.flags |= TLObject.FLAG_13;
                pm.j2();
            }
            try {
                this.n.updateViewLayout(this.s, this.r);
            } catch (Exception e) {
                xc4.g(e, true);
            }
        }
    }

    @Override // sh0
    public final View d() {
        return this.s;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = 0;
        if (i == jq7.G5) {
            if (this.R0 == ((g3b) objArr[0])) {
                x();
                m9b m9bVar = this.r0;
                g3b g3bVar = this.R0;
                m9bVar.D(this.h, g3bVar.d, g3bVar.h());
                p3a p3aVar = this.x;
                if (p3aVar != null) {
                    i0d selectedStory = p3aVar.getSelectedStory();
                    ArrayList arrayList = new ArrayList();
                    int i4 = 0;
                    while (i3 < this.R0.i.size()) {
                        if (selectedStory != null && selectedStory.id == ((n57) this.R0.i.get(i3)).l.id) {
                            i4 = i3;
                        }
                        arrayList.add(((n57) this.R0.i.get(i3)).l);
                        i3++;
                    }
                    this.x.b(i4, this.R0.d, arrayList);
                    return;
                }
                return;
            }
            return;
        }
        if (i == jq7.E5) {
            r9b r9bVar = this.x0;
            if (r9bVar instanceof w3b) {
                w3b w3bVar = (w3b) r9bVar;
                if (!w3bVar.r || w3bVar.n) {
                    return;
                }
                o3b S1 = rd7.w1(this.h).S1();
                ArrayList arrayList2 = w3bVar.f ? S1.h : S1.g;
                ArrayList<Long> dialogIds = this.r0.getDialogIds();
                boolean z = false;
                for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                    long n = pth.n(((nmc) arrayList2.get(i5)).peer);
                    if ((!w3bVar.h || S1.K(n)) && !dialogIds.contains(Long.valueOf(n))) {
                        dialogIds.add(Long.valueOf(n));
                        z = true;
                    }
                }
                if (z) {
                    this.r0.getAdapter().g();
                }
            }
            p3a p3aVar2 = this.x;
            if (p3aVar2 != null) {
                ArrayList arrayList3 = p3aVar2.h.K;
                while (i3 < arrayList3.size()) {
                    ((r2a) arrayList3.get(i3)).b();
                    i3++;
                }
                return;
            }
            return;
        }
        int i6 = jq7.e1;
        if (i != i6 && i != jq7.f1) {
            if (i == jq7.F5) {
                long longValue = ((Long) objArr[0]).longValue();
                int intValue = ((Integer) objArr[1]).intValue();
                i0d i0dVar = this.W0;
                if (i0dVar != null && i0dVar.dialogId == longValue && i0dVar.id == intValue) {
                    this.V0 = true;
                    return;
                }
                return;
            }
            return;
        }
        U();
        if (i != i6) {
            if (this.v1 || x() == null) {
                return;
            }
            x().W0(false);
            return;
        }
        u9b u9bVar = this.D0;
        if (u9bVar == null) {
            this.w1 = 0L;
            return;
        }
        this.w1 = u9bVar.currentPosition;
        this.D0.release(null);
        this.D0 = null;
    }

    @Override // sh0, android.content.DialogInterface
    public final void dismiss() {
        o(true);
    }

    @Override // sh0
    public final int e(int i) {
        return im2.f((((1.0f - this.Z) * 0.5f) + 0.5f) * this.Y, i, -16777216);
    }

    public final void f() {
        if (this.L == null) {
            this.n0 = false;
            this.p0 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.d0, 0.0f);
            this.L = ofFloat;
            ofFloat.addUpdateListener(new f9b(this, (byte) 2));
            this.L.addListener(new g9b(this, (byte) 1));
            this.L.setDuration(250L);
            this.L.setInterpolator(kb.w);
            this.L.start();
        }
    }

    @Override // sh0
    public final boolean g() {
        return false;
    }

    @Override // sh0
    public final void h(int i) {
        if (this.t0 != i) {
            this.t0 = i;
            this.r0.setKeyboardHeight(i);
            this.r0.requestLayout();
            p3a p3aVar = this.x;
            if (p3aVar != null) {
                p3aVar.setKeyboardHeight(i);
            }
        }
    }

    @Override // sh0
    public final boolean i() {
        return this.N0;
    }

    @Override // sh0
    public final d41 j() {
        return null;
    }

    public final void k(boolean z) {
        if (this.y1 == null) {
            if (this.t0 != 0) {
                pm.x1(this.x);
                return;
            }
            if (this.g0 || this.i0 != 0.0f) {
                this.M0.d();
                if (!z) {
                    float f = this.i0;
                    p3a p3aVar = this.x;
                    float f2 = p3aVar.c;
                    if (f == f2) {
                        float f3 = f2 - 1.0f;
                        this.i0 = f3;
                        p3aVar.setOffset(f3);
                    }
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.i0, z ? this.x.c : 0.0f);
                this.y1 = ofFloat;
                ofFloat.addUpdateListener(new f9b(this, (byte) 3));
                this.y1.addListener(new qfa(this, z, (byte) 4));
                ValueAnimator valueAnimator = this.y1;
                if (z) {
                    valueAnimator.setDuration(350L);
                    this.y1.setInterpolator(q33.h);
                } else {
                    valueAnimator.setDuration(350L);
                    this.y1.setInterpolator(q33.f);
                }
                this.y1.start();
            }
        }
    }

    public final void l() {
        LaunchActivity launchActivity;
        if (!this.b || (launchActivity = LaunchActivity.N1) == null) {
            return;
        }
        launchActivity.H(true, true, true);
    }

    public final void n() {
        if (this.x == null) {
            p3a p3aVar = new p3a(this, this.w.getContext());
            this.x = p3aVar;
            this.w.addView(p3aVar, 0);
        }
        f98 currentPeerView = this.r0.getCurrentPeerView();
        if (currentPeerView != null) {
            if (this.R0 == null) {
                this.x.b(currentPeerView.getSelectedPosition(), currentPeerView.getCurrentPeer(), currentPeerView.getStoryItems());
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < this.R0.i.size(); i++) {
                arrayList.add(((n57) this.R0.i.get(i)).l);
            }
            this.x.b(currentPeerView.getListPosition(), this.R0.d, arrayList);
        }
    }

    public final void o(boolean z) {
        pm.x1(this.s);
        this.K0 = true;
        this.k1 = true;
        U();
        Q(false);
        W();
        this.M0.d();
        this.f0 = this.a0;
        this.I = false;
        byte b = 2;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.Y, 0.0f);
        this.J = ofFloat;
        ofFloat.addUpdateListener(new f9b(this, (byte) 0));
        if (z) {
            C();
        } else {
            this.S = 0.0f;
            this.R = 0.0f;
            s9b s9bVar = this.w0;
            ImageReceiver imageReceiver = s9bVar.b;
            if (imageReceiver != null) {
                imageReceiver.t0(true, true);
            }
            ImageReceiver imageReceiver2 = s9bVar.c;
            if (imageReceiver2 != null) {
                imageReceiver2.t0(true, true);
            }
            s9bVar.c = null;
            s9bVar.b = null;
        }
        pm.i3(new p88(this, b), 16L);
        if (this.f1) {
            this.f1 = false;
        }
    }

    @Override // sh0
    public final void p() {
        f98 currentPeerView;
        boolean z = false;
        if (this.i0 == 0.0f) {
            m9b m9bVar = this.r0;
            if (m9bVar != null && (currentPeerView = m9bVar.getCurrentPeerView()) != null) {
                z = currentPeerView.c0();
            }
            if (z) {
                return;
            }
            o(true);
            return;
        }
        p3a p3aVar = this.x;
        if (p3aVar.y > 0) {
            pm.x1(p3aVar);
            return;
        }
        i3a currentPage = p3aVar.getCurrentPage();
        if (currentPage != null) {
            t2a t2aVar = currentPage.r;
            a3a a3aVar = currentPage.f;
            if (a3aVar != null && a3aVar.a) {
                a3aVar.a();
                return;
            } else if (Math.abs(currentPage.c.getTranslationY() - t2aVar.getPaddingTop()) > pm.M(2.0f)) {
                t2aVar.dispatchTouchEvent(pm.S());
                t2aVar.E0(0);
                return;
            }
        }
        k(false);
    }

    public final void q() {
        f98 f98Var;
        m9b m9bVar = this.r0;
        if (m9bVar != null) {
            ArrayList arrayList = m9bVar.T0;
            for (int i = 0; i < m9bVar.getChildCount(); i++) {
                View childAt = m9bVar.getChildAt(i);
                if ((childAt instanceof g4b) && (f98Var = ((g4b) childAt).a) != null && !f98Var.y3) {
                    f98Var.y3 = true;
                    d88 d88Var = f98Var.F1;
                    if (d88Var != null) {
                        d88Var.n1();
                    }
                }
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                f98 f98Var2 = (f98) arrayList.get(i2);
                if (!f98Var2.y3) {
                    f98Var2.y3 = true;
                    d88 d88Var2 = f98Var2.F1;
                    if (d88Var2 != null) {
                        d88Var2.n1();
                    }
                }
            }
        }
    }

    public final void r(KeyEvent keyEvent) {
        if (G1) {
            T();
            return;
        }
        f98 currentPeerView = this.r0.getCurrentPeerView();
        if (currentPeerView != null) {
            e98 e98Var = currentPeerView.s1;
            if (!e98Var.h() && e98Var.e) {
                currentPeerView.R0(true);
                return;
            }
        }
        this.g1.onKeyDown(keyEvent.getKeyCode(), keyEvent);
    }

    @Override // sh0
    public final boolean s() {
        return !this.K0;
    }

    @Override // sh0
    public final boolean t(Dialog dialog) {
        try {
            this.y0 = dialog;
            dialog.setOnDismissListener(new vc8(this, (byte) 11));
            dialog.show();
            U();
            return true;
        } catch (Throwable th) {
            xc4.g(th, true);
            this.y0 = null;
            return false;
        }
    }

    public final void u(Runnable runnable) {
        if (runnable != null) {
            this.B0.add(runnable);
        }
    }

    public final boolean v(k9b k9bVar, float f, float f2, boolean z) {
        d88 d88Var;
        d88 d88Var2;
        if (k9bVar == null) {
            return false;
        }
        if (this.a1) {
            return true;
        }
        if (this.x != null && this.i0 != 0.0f) {
            return true;
        }
        f98 currentPeerView = this.r0.getCurrentPeerView();
        if (currentPeerView != null) {
            if (currentPeerView.s0(currentPeerView, ((f - this.w.getX()) - this.r0.getX()) - currentPeerView.getX(), ((f2 - this.w.getY()) - this.r0.getY()) - currentPeerView.getY(), z)) {
                return true;
            }
            if (currentPeerView.Z1) {
                return false;
            }
        }
        if (z) {
            return false;
        }
        if (currentPeerView != null && (d88Var2 = currentPeerView.F1) != null && d88Var2.getVisibility() == 0) {
            if (f2 > currentPeerView.F1.getY() + currentPeerView.getY() + this.r0.getY() + this.w.getY()) {
                return true;
            }
        }
        if ((currentPeerView == null || (d88Var = currentPeerView.F1) == null || !d88Var.d1()) && this.x1 == null) {
            return pm.Z(k9bVar, f, f2, currentPeerView);
        }
        return true;
    }

    @Override // sh0
    public final boolean w() {
        return this.b && this.s != null;
    }

    public final f98 x() {
        m9b m9bVar = this.r0;
        if (m9bVar == null) {
            return null;
        }
        return m9bVar.getCurrentPeerView();
    }

    public final void z() {
        if (this.q0) {
            pm.x1(this.s);
            this.K0 = true;
            this.N0 = false;
            this.Y = 0.0f;
            this.Z = 0.0f;
            U();
            this.S = 0.0f;
            this.R = 0.0f;
            s9b s9bVar = this.w0;
            ImageReceiver imageReceiver = s9bVar.b;
            if (imageReceiver != null) {
                imageReceiver.t0(true, true);
            }
            ImageReceiver imageReceiver2 = s9bVar.c;
            if (imageReceiver2 != null) {
                imageReceiver2.t0(true, true);
            }
            s9bVar.c = null;
            s9bVar.b = null;
            l9b l9bVar = this.w;
            if (l9bVar != null) {
                l9bVar.a(true);
            }
            this.M0.e();
            x40 x40Var = this.J0;
            if (x40Var != null) {
                x40Var.m();
            }
            M();
            if (this.b) {
                pm.F2(this.s);
            } else {
                this.n.removeView(this.s);
            }
            this.s = null;
            q();
            this.q0 = false;
            this.d = false;
            l();
            p88 p88Var = this.r1;
            if (p88Var != null) {
                p88Var.run();
                this.r1 = null;
            }
        }
    }

    @Override // sh0
    public final void b(boolean z) {
    }

    @Override // sh0
    public final void m(Runnable runnable) {
    }
}
