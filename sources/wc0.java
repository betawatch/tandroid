// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class wc0 extends e {
    public static final int[][] f0 = {new int[]{-11302949, -11562789, -10430789, -11480359}, new int[]{-11229725, -12014137, -10234219, -10819908}, new int[]{-12927610, -11158198, -3355566, -5191850}, new int[]{-8164117, -5281560, -2200166, -2525971}, new int[]{-1287263, -1350281, -1337532, -885148}, new int[]{-1419145, -1936819, -742839, -1014448}, new int[]{-1017772, -1212871, -998847, -1003446}};
    public static final int[][] g0 = {new int[]{-7035984, -9667705}, new int[]{-1334949, -6199504}, new int[]{-1525432, -4686800}, new int[]{-11117215, -12893369}, new int[]{-15000805, -16777216}, new int[]{-10588271, -12496267}, new int[]{-5344541, -7842635}, new int[]{-5278276, -7777898}, new int[]{-4036162, -7650428}, new int[]{-2459992, -5351279}, new int[]{-1678221, -5814951}, new int[]{-9659148, -10720532}, new int[]{-12149549, -13731672}, new int[]{-12350279, -13802877}, new int[]{-10046854, -13404051}, new int[]{-8276302, -11822442}, new int[]{-10760507, -13200754}, new int[]{-10496401, -13525130}, new int[]{-1668548, -2862189}, new int[]{-9706766, -10062345}, new int[]{-3838476, -10456076}, new int[]{-1324753, -11225016}, new int[]{-10046854, -13404051}, new int[]{-3492512, -7569348}, new int[]{-5394320, -9732780}, new int[]{-7039865, -9408414}, new int[]{-5202023, -7373198}, new int[]{-3701922, -6397115}, new int[]{-4427695, -6859449}, new int[]{-7379371, -9944001}};
    public FrameLayout E;
    public float F;
    public boolean G;
    public ValueAnimator H;
    public q11 I;
    public sc0 J;
    public kc1 K;
    public boolean L;
    public ValueAnimator M;
    public float N;
    public final Paint O;
    public int P;
    public boolean Q;
    public jc0 R;
    public final jt5 S;
    public boolean T;
    public TextView U;
    public TextView V;
    public final lt5 W;
    public int X;
    public final Paint Y;
    public q09 Z;
    public nc0 a;
    public tta a0;
    public pc0 b;
    public xm0 b0;
    public int c;
    public float c0;
    public int d;
    public final a55 d0;
    public View e;
    public rc0 e0;
    public boolean f;
    public boolean h;
    public boolean n;
    public xwb r;
    public CharSequence s;
    public SpannableStringBuilder w;
    public boolean x;
    public l61 y;

    public wc0(lt5 lt5Var, jt5 jt5Var) {
        super(null);
        this.O = new Paint();
        this.Q = true;
        this.Y = new Paint();
        this.c0 = -1.0f;
        this.d0 = new a55(this);
        this.W = lt5Var;
        this.S = jt5Var;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.hasOwnBackground = true;
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(jh6.M0(2131746938, null));
        this.simpleActionBar.setTitlesAlpha(0.0f);
        this.simpleActionBar.setActionBarMenuOnItemClick(new t8(this, (byte) 6));
        qta qtaVar = this.simpleActionBar;
        byte b = 2;
        jt5 jt5Var = this.S;
        tta C = qtaVar.C(1, (jt5Var == null || jt5Var.c != 2) ? jh6.M0(2131745169, null) : jh6.M0(2131743980, null), null, null);
        this.a0 = C;
        byte b2 = 0;
        C.a(true, false);
        this.a0.c(false, false);
        this.r = new xwb(b, getParentActivity(), this);
        mc0 mc0Var = new mc0(this, context);
        hxb.h(jwb.a7, null, mc0Var);
        this.r.setClipChildren(false);
        this.r.setClipToPadding(false);
        this.r.setPadding(0, am.m, 0, 0);
        this.r.setOrientation(1);
        xwb xwbVar = this.r;
        nc0 nc0Var = new nc0(this, getParentActivity(), mc0Var);
        this.a = nc0Var;
        xwbVar.addView(nc0Var);
        TextView textView = new TextView(getParentActivity());
        this.V = textView;
        textView.setText(jh6.M0(2131752098, null));
        TextView textView2 = this.V;
        int i = jwb.y6;
        hxb.X(textView2, i, null);
        this.V.setTextSize(1, 14.0f);
        this.V.setGravity(17);
        this.r.addView(this.V, b1f.t(-1, -2, 0, 21, 10, 21, 10));
        oc0 oc0Var = new oc0(this, getParentActivity());
        sc0 sc0Var = new sc0(this, getParentActivity());
        this.J = sc0Var;
        oc0Var.addView(sc0Var);
        this.r.addView(oc0Var, b1f.t(-1, 48, 0, 12, 0, 12, 0));
        TextView textView3 = new TextView(getParentActivity());
        this.U = textView3;
        textView3.setText(jh6.M0(2131752090, null));
        hxb.X(this.U, i, null);
        this.U.setTextSize(1, 14.0f);
        this.U.setGravity(17);
        this.r.addView(this.U, b1f.t(-1, -2, 0, 21, 18, 21, 10));
        pc0 pc0Var = new pc0(this, this, getParentActivity(), getThemedColor(jwb.G6));
        this.b = pc0Var;
        pc0Var.S = true;
        pc0Var.setAnimationsEnabled(this.fragmentBeginToShow);
        this.b.setClipChildren(false);
        this.r.addView(this.b, b1f.t(-1, -1, 0, 12, 0, 12, 12));
        this.r.setClipChildren(false);
        mc0Var.addView(this.r, b1f.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 64.0f));
        View view = new View(getParentActivity());
        this.e = view;
        view.setVisibility(8);
        l61 l61Var = new l61(this.resourceProvider, context, true);
        this.y = l61Var;
        l61Var.f();
        this.y.d.r(false, false);
        byte b3 = this.W.W;
        if (b3 == 1) {
            this.s = jh6.M0(2131745189, null);
        } else if (b3 == 3) {
            this.s = jh6.M0(2131745186, null);
        } else if (b3 == 2) {
            this.s = jh6.M0(2131745175, null);
        } else if (jt5Var == null || jt5Var.c != 2) {
            this.s = jh6.M0(2131745173, null);
        } else {
            this.s = jh6.M0(2131743980, null);
        }
        this.s = new SpannableStringBuilder(this.s);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.s);
        spannableStringBuilder.append((CharSequence) " l");
        spannableStringBuilder.setSpan(new wo2(R.drawable.msg_mini_lock2, 0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        this.w = spannableStringBuilder;
        this.x = false;
        this.y.i(this.s, false, true);
        this.y.setOnClickListener(new k1(this, (byte) 15));
        this.E = new FrameLayout(context);
        mc0Var.addView(this.y, b1f.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f));
        mc0Var.addView(this.E, b1f.d(-1, 80.0f, 80, 8.0f, 16.0f, 8.0f, 64.0f));
        oh0 baseSimpleGlass = getBaseSimpleGlass();
        q09 q09Var = new q09(this.glassEngine, baseSimpleGlass);
        this.Z = q09Var;
        q09Var.c(1.0f);
        this.simpleActionBar.setButtonsGlass(this.Z.d);
        this.simpleActionBar.setMenuGlassStroke(false);
        baseSimpleGlass.k(mc0Var, this.simpleActionBar, this.resourceProvider);
        qta qtaVar2 = this.simpleActionBar;
        q09 q09Var2 = this.Z;
        tm0 tm0Var = q09Var2.e;
        t45 t45Var = q09Var2.f;
        qtaVar2.B0 = tm0Var;
        qtaVar2.C0 = t45Var;
        qtaVar2.setBackground(null);
        this.b0 = o2e.l(this.resourceProvider);
        this.simpleActionBar.setButtonsGlassColorProvider(this.d0);
        baseSimpleGlass.p = new ic0(this, b2);
        v0();
        mc0Var.addView(this.e, b1f.c(-1.0f, -1));
        kc1 kc1Var = new kc1(mc0Var);
        this.K = kc1Var;
        kc1Var.h = new gc0(this, b2);
        mc0Var.setClipToPadding(false);
        this.fragmentView = mc0Var;
        return mc0Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x003c, code lost:
    
        if (am.B(r4) > 0.721f) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004e, code lost:
    
        r1 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x004c, code lost:
    
        if (am.B(jwb.x0(null, jwb.a7, false)) <= 0.721f) goto L24;
     */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean isLightStatusBar() {
        nc0 nc0Var = this.a;
        boolean z = true;
        if (nc0Var != null && (nc0Var.w || (nc0Var.x >= 0.0f && nc0Var.h != null))) {
            rc0 rc0Var = nc0Var.h;
            int i = rc0Var.c;
            int i2 = rc0Var.d;
            if (i2 != 0) {
                i = vo2.f(0.5f, i, i2);
            }
            int i3 = rc0Var.e;
            if (i3 != 0) {
                i = vo2.f(0.5f, i, i3);
            }
            int i4 = rc0Var.f;
            if (i4 != 0) {
                i = vo2.f(0.5f, i, i4);
            }
        }
        jc0 jc0Var = this.R;
        if (jc0Var != null) {
            am.o3(jc0Var, z);
        }
        return z;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return false;
    }

    public final void l0() {
        ValueAnimator valueAnimator = this.H;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.H.cancel();
            this.H = null;
        }
    }

    public final boolean m0() {
        if (djc.h(this.currentAccount).p()) {
            return false;
        }
        nc0 nc0Var = this.a;
        rc0 rc0Var = nc0Var.h;
        return (rc0Var != null && rc0Var.b) || nc0Var.n;
    }

    public final void n0() {
        int i;
        File file;
        vt6 vt6Var;
        if (this.a.getImageReceiver() == null || !this.a.getImageReceiver().C()) {
            return;
        }
        byte b = 1;
        if (m0()) {
            new m41(this.E, this.resourceProvider).Q(R.raw.star_premium_2, 36, am.Q2(jh6.M0(2131746725, null), -1, 2, new gc0(this, b), null)).j();
            return;
        }
        q11 q11Var = this.I;
        if (q11Var != null) {
            nc0 nc0Var = this.a;
            rc0 rc0Var = nc0Var.h;
            long j = nc0Var.a;
            TLRPC.Document document = nc0Var.b;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) q11Var.b;
            wc0 wc0Var = (wc0) q11Var.c;
            boolean z = ChatAttachAlertPhotoLayout.J1;
            b32 b32Var = chatAttachAlertPhotoLayout.d;
            HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
            hashMap.clear();
            Bitmap createBitmap = Bitmap.createBitmap(800, 800, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            r65 r65Var = new r65();
            if (rc0Var != null) {
                i = 0;
                r65Var.d(rc0Var.c, rc0Var.d, rc0Var.e, rc0Var.f);
            } else {
                i = 0;
                int[] iArr = f0[0];
                r65Var.d(iArr[0], iArr[1], iArr[2], iArr[3]);
            }
            r65Var.b(0.0f, 0.0f, 800.0f, 800.0f);
            canvas.drawRect(0.0f, 0.0f, 800.0f, 800.0f, r65Var.c);
            File A = gf4.A(4);
            StringBuilder sb = new StringBuilder();
            byte b2 = 4;
            sb.append(uma.p());
            sb.append("avatar_background.png");
            File file2 = new File(A, sb.toString());
            try {
                file2.createNewFile();
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                createBitmap.compress(Bitmap.CompressFormat.PNG, i, byteArrayOutputStream);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                fileOutputStream.write(byteArray);
                fileOutputStream.flush();
                fileOutputStream.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
            ImageReceiver imageReceiver = nc0Var.getImageReceiver();
            if (imageReceiver.m() != null) {
                Bitmap p = imageReceiver.m().p();
                ImageReceiver imageReceiver2 = new ImageReceiver(null);
                imageReceiver2.f0(p);
                imageReceiver2.i0(120.0f, 120.0f, 560.0f, 560.0f);
                imageReceiver2.q0(72);
                imageReceiver2.h(canvas, null);
                imageReceiver2.f();
                p.recycle();
                file = file2;
            } else {
                if (imageReceiver.y() != null) {
                    file = file2;
                    imageReceiver.y().J(0, false, true);
                } else {
                    file = file2;
                }
                imageReceiver.i0(120.0f, 120.0f, 560.0f, 560.0f);
                imageReceiver.q0(72);
                imageReceiver.h(canvas, null);
            }
            File file3 = new File(gf4.A(4), uma.p() + "avatar_background.png");
            try {
                file3.createNewFile();
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                createBitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream2);
                byte[] byteArray2 = byteArrayOutputStream2.toByteArray();
                FileOutputStream fileOutputStream2 = new FileOutputStream(file3);
                fileOutputStream2.write(byteArray2);
                fileOutputStream2.flush();
                fileOutputStream2.close();
            } catch (IOException e2) {
                e2.printStackTrace();
            }
            if (nc0Var.getImageReceiver().m() == null && nc0Var.getImageReceiver().y() == null) {
                vt6Var = new vt6(0, file3.getPath(), 0, false, 0, 0);
            } else {
                vt6Var = new vt6(0, file.getPath(), 0, false, 0, 0);
                vt6Var.c = file3.getPath();
                if (nc0Var.a != 0) {
                    TLRPC.TL_videoSizeEmojiMarkup tL_videoSizeEmojiMarkup = new TLRPC.TL_videoSizeEmojiMarkup();
                    tL_videoSizeEmojiMarkup.emoji_id = nc0Var.a;
                    tL_videoSizeEmojiMarkup.background_colors.add(Integer.valueOf(nc0Var.h.c));
                    int i2 = nc0Var.h.d;
                    if (i2 != 0) {
                        tL_videoSizeEmojiMarkup.background_colors.add(Integer.valueOf(i2));
                    }
                    int i3 = nc0Var.h.e;
                    if (i3 != 0) {
                        tL_videoSizeEmojiMarkup.background_colors.add(Integer.valueOf(i3));
                    }
                    int i4 = nc0Var.h.f;
                    if (i4 != 0) {
                        tL_videoSizeEmojiMarkup.background_colors.add(Integer.valueOf(i4));
                    }
                    vt6Var.S = tL_videoSizeEmojiMarkup;
                } else if (nc0Var.b != null) {
                    TLRPC.TL_videoSizeStickerMarkup tL_videoSizeStickerMarkup = new TLRPC.TL_videoSizeStickerMarkup();
                    TLRPC.Document document2 = nc0Var.b;
                    tL_videoSizeStickerMarkup.sticker_id = document2.id;
                    tL_videoSizeStickerMarkup.stickerset = ca7.j1(document2);
                    tL_videoSizeStickerMarkup.background_colors.add(Integer.valueOf(nc0Var.h.c));
                    int i5 = nc0Var.h.d;
                    if (i5 != 0) {
                        tL_videoSizeStickerMarkup.background_colors.add(Integer.valueOf(i5));
                    }
                    int i6 = nc0Var.h.e;
                    if (i6 != 0) {
                        tL_videoSizeStickerMarkup.background_colors.add(Integer.valueOf(i6));
                    }
                    int i7 = nc0Var.h.f;
                    if (i7 != 0) {
                        tL_videoSizeStickerMarkup.background_colors.add(Integer.valueOf(i7));
                    }
                    vt6Var.S = tL_videoSizeStickerMarkup;
                }
                wmc wmcVar = new wmc();
                vt6Var.s = wmcVar;
                wmcVar.o = file.getPath();
                wmc wmcVar2 = vt6Var.s;
                wmcVar2.k = 800;
                wmcVar2.l = 800;
                wmcVar2.h = 800;
                wmcVar2.i = 800;
                wmcVar2.I = true;
                wmcVar2.m = -1;
                wmcVar2.t = true;
                wmcVar2.a = 0L;
                wmcVar2.d = 0.0f;
                wmcVar2.b = nc0Var.getDuration();
                wmc wmcVar3 = vt6Var.s;
                wmcVar3.n = 30;
                wmcVar3.c = 0L;
                long j2 = wmcVar3.b;
                wmcVar3.q = (int) ((j2 / 1000.0f) * 115200.0f);
                wmcVar3.r = j2;
                umc umcVar = new umc();
                umcVar.a = (byte) 0;
                if (document == null) {
                    document = pm.e(djc.t0, j);
                }
                if (document != null) {
                    umcVar.q = 560;
                    umcVar.r = 560;
                    umcVar.f = 0.7f;
                    umcVar.g = 0.7f;
                    umcVar.c = 0.15f;
                    umcVar.d = 0.15f;
                    umcVar.B = document;
                    umcVar.C = null;
                    gf4.H(djc.t0);
                    umcVar.j = gf4.L(document, null, true, true).getAbsolutePath();
                    umcVar.s = 0.13f;
                    if (ca7.L2(document, true) || ca7.O4(document)) {
                        boolean L2 = ca7.L2(document, true);
                        byte b3 = umcVar.b;
                        if (L2) {
                            b2 = 1;
                        }
                        umcVar.b = (byte) (b3 | b2);
                    }
                    if (ca7.C4(document)) {
                        umcVar.l = -1;
                        umcVar.b = (byte) (umcVar.b | 8);
                    }
                    vt6Var.s.G = new ArrayList();
                    vt6Var.s.G.add(umcVar);
                }
            }
            hashMap.put(-1, vt6Var);
            ChatAttachAlertPhotoLayout.M1.add(-1);
            b32Var.d3.D0(7, true, false, 0, 0, 0L, b32Var.w0(), false, 0L);
            if (!wc0Var.Q) {
                e eVar = b32Var.k1;
                if (eVar != null) {
                    eVar.removeSelfFromStack();
                }
                wc0Var.finishFragment();
            }
        }
        if (this.Q) {
            finishFragment();
        }
    }

    public final void o0(boolean z, boolean z2, boolean z3) {
        if (this.T) {
            return;
        }
        l0();
        byte b = 2;
        byte b2 = 1;
        this.H = ValueAnimator.ofFloat(this.F, z ? 1.0f : 0.0f);
        if (z2) {
            this.a.x = this.F;
            ru7.e().k(ru7.w4, new Object[0]);
        }
        this.H.addUpdateListener(new k30(b2, this, z2));
        this.H.addListener(new y5(this, z, z2, b));
        ValueAnimator valueAnimator = this.H;
        if (z3) {
            valueAnimator.setInterpolator(r63.h);
            this.H.setDuration(350L);
            this.H.setStartDelay(150L);
        } else {
            valueAnimator.setInterpolator(r63.f);
            this.H.setDuration(250L);
        }
        this.H.start();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!this.n) {
            return super.onBackPressed(z);
        }
        byte b = 0;
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = jh6.M0(2131746936, null);
            ce ceVar = alertDialog$Builder.a;
            ceVar.U = M0;
            ceVar.S = jh6.M0(2131751364, null);
            alertDialog$Builder.j(jh6.M0(2131747238, null), new hc0(this, b));
            alertDialog$Builder.g(jh6.M0(2131752564, null), null);
            showDialog(ceVar);
            ceVar.i();
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        View view = this.fragmentView;
        if (view != null) {
            view.setPadding(0, 0, 0, Math.max(i4, this.X));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final kbd onInsetsInternal(View view, kbd kbdVar) {
        this.X = kbdVar.a.f(8).d;
        return super.onInsetsInternal(view, kbdVar);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        am.Y2(getParentActivity(), getClassGuid());
    }

    public final void p0(boolean z, long j, TLRPC.Document document) {
        nc0 nc0Var = this.a;
        nc0Var.a = j;
        nc0Var.b = document;
        uc0 uc0Var = nc0Var.c;
        if (j == 0) {
            uc0Var.setAnimatedEmojiDrawable(null);
            this.a.c.getImageReceiver().Z(vs5.b(document), "100_100", null, null, ur3.f(document, jwb.m6, 0.2f, null), 0L, "tgs", document, 0);
        } else {
            uc0Var.setAnimatedEmojiDrawable(new pm(14, this.currentAccount, j));
            this.a.c.getImageReceiver().f();
        }
        if (this.a.getImageReceiver() != null && this.a.getImageReceiver().m() != null) {
            this.a.getImageReceiver().m().y(0L, true, false);
        }
        if (this.a.getImageReceiver() != null && this.a.getImageReceiver().y() != null) {
            this.a.getImageReceiver().y().J(0, false, true);
        }
        this.n = true;
        u0();
    }

    public final void q0(boolean z, float f) {
        this.F = f;
        float f2 = ((this.d - this.c) - am.m) * f;
        if (this.N == 0.0f) {
            this.r.setTranslationY(f2);
            this.y.setTranslationY(f2);
        }
        this.a.setTranslationY(((-(this.d - this.c)) / 2.0f) * f);
        this.fragmentView.invalidate();
        if (z) {
            this.a.setExpanded(f > 0.5f);
        }
    }

    public final void r0(long j) {
        nc0 nc0Var = this.a;
        if (nc0Var == null) {
            return;
        }
        rc0 rc0Var = new rc0();
        int[] iArr = f0[0];
        rc0Var.c = iArr[0];
        rc0Var.d = iArr[1];
        rc0Var.e = iArr[2];
        rc0Var.f = iArr[3];
        nc0Var.b(rc0Var, false);
        u0();
        nc0 nc0Var2 = this.a;
        nc0Var2.a = j;
        nc0Var2.c.setAnimatedEmojiDrawable(new pm(14, this.currentAccount, j));
        this.J.G1(rc0Var);
        this.b.setForUser(false);
    }

    public final void s0(yc0 yc0Var) {
        rc0 backgroundGradient = yc0Var.getBackgroundGradient();
        nc0 nc0Var = this.a;
        if (nc0Var == null) {
            return;
        }
        nc0Var.b(backgroundGradient, false);
        u0();
        if (yc0Var.getAnimatedEmoji() != null) {
            long h = yc0Var.getAnimatedEmoji().h();
            nc0 nc0Var2 = this.a;
            nc0Var2.a = h;
            nc0Var2.c.setAnimatedEmojiDrawable(new pm(14, this.currentAccount, h));
        }
        this.J.G1(backgroundGradient);
        this.b.setForUser(false);
    }

    public final void t0(TLRPC.VideoSize videoSize) {
        rc0 rc0Var = new rc0();
        rc0Var.c = vo2.o(videoSize.background_colors.get(0).intValue(), ru7.d4);
        rc0Var.d = videoSize.background_colors.size() > 1 ? vo2.o(videoSize.background_colors.get(1).intValue(), ru7.d4) : 0;
        rc0Var.e = videoSize.background_colors.size() > 2 ? vo2.o(videoSize.background_colors.get(2).intValue(), ru7.d4) : 0;
        rc0Var.f = videoSize.background_colors.size() > 3 ? vo2.o(videoSize.background_colors.get(3).intValue(), ru7.d4) : 0;
        this.a.b(rc0Var, false);
        u0();
        TLRPC.Document document = null;
        if (videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup) {
            p0(false, ((TLRPC.TL_videoSizeEmojiMarkup) videoSize).emoji_id, null);
        } else {
            TLRPC.TL_videoSizeStickerMarkup tL_videoSizeStickerMarkup = new TLRPC.TL_videoSizeStickerMarkup();
            TLRPC.TL_messages_stickerSet n0 = rx6.d0(this.currentAccount).n0(tL_videoSizeStickerMarkup.stickerset, false);
            if (n0 != null) {
                for (int i = 0; i < n0.documents.size(); i++) {
                    if (n0.documents.get(i).id == tL_videoSizeStickerMarkup.sticker_id) {
                        document = n0.documents.get(i);
                    }
                }
            }
            p0(false, 0L, document);
        }
        this.J.G1(rc0Var);
        this.b.setForUser(true);
    }

    public final void u0() {
        boolean m0 = m0();
        if (this.x != m0) {
            l61 l61Var = this.y;
            this.x = m0;
            l61Var.i(m0 ? this.w : this.s, true, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        nc0 nc0Var;
        q09 q09Var = this.Z;
        if (q09Var == null || (nc0Var = this.a) == null) {
            return;
        }
        float f = this.T ? 0.0f : nc0Var.s.c * (1.0f - this.N);
        float f2 = 1.0f - f;
        if (this.c0 != f2) {
            this.c0 = f2;
            if (q09Var.n != f2) {
                q09Var.n = f2;
                q09Var.b();
            }
            this.simpleActionBar.d0(vo2.f(f, getThemedColor(jwb.G6), -1), false);
            this.simpleActionBar.h0();
        }
        this.a0.c(f > 0.5f, true);
    }
}
