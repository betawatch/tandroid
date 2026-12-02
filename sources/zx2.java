// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.AccelerateInterpolator;
import android.widget.FrameLayout;
import java.io.File;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;
import org.telegram.ui.PhotoViewer;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class zx2 extends FrameLayout implements qr3 {
    public int E;
    public StaticLayout F;
    public final int G;
    public StaticLayout H;
    public final int I;
    public StaticLayout J;
    public TLRPC.BotInlineResult K;
    public TLRPC.User L;
    public TLRPC.Document M;
    public int N;
    public TLRPC.Photo O;
    public TLRPC.PhotoSize P;
    public byte Q;
    public boolean R;
    public z77 S;
    public AnimatorSet T;
    public final Paint U;
    public final int V;
    public int W;
    public final ImageReceiver a;
    public final RadialProgress2 a0;
    public boolean b;
    public boolean b0;
    public final u56 c;
    public final qh2 c0;
    public final int d;
    public yx2 d0;
    public Object e;
    public h51 e0;
    public final atb f;
    public boolean f0;
    public String g0;
    public z5d h;
    public boolean h0;
    public float i0;
    public final f20 j0;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    static {
        new AccelerateInterpolator(0.5f);
    }

    public zx2(atb atbVar, Context context, boolean z) {
        super(context);
        int i = dgc.t0;
        this.d = i;
        this.G = gl.M(7.0f);
        this.I = gl.M(27.0f);
        this.i0 = 1.0f;
        this.j0 = new f20(this, (byte) 2);
        this.f = atbVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.a = imageReceiver;
        imageReceiver.A1 = true;
        imageReceiver.m0(1);
        imageReceiver.w0 = true;
        this.c = new u56(0, atbVar);
        this.a0 = new RadialProgress2(this, null);
        this.V = sr3.q(i).k();
        setFocusable(true);
        if (z) {
            Paint paint = new Paint();
            this.U = paint;
            int i2 = etb.Ci;
            paint.setColor(etb.v0(i2, atbVar));
            qh2 qh2Var = new qh2(21, atbVar, context);
            this.c0 = qh2Var;
            qh2Var.setVisibility(4);
            qh2Var.b(-1, i2, etb.k7);
            qh2Var.setDrawUnchecked(false);
            qh2Var.setDrawBackgroundAsArc(1);
            addView(qh2Var, vxe.d(24, 24.0f, 53, 0.0f, 1.0f, 1.0f, 0.0f));
        }
        setWillNotDraw(false);
    }

    private int getIconForCurrentState() {
        byte b = this.Q;
        RadialProgress2 radialProgress2 = this.a0;
        if (b != 3 && b != 5) {
            radialProgress2.g(etb.cf, etb.df, etb.ef, etb.ff);
            return this.W == 1 ? 10 : 4;
        }
        radialProgress2.g(etb.Ze, etb.af, etb.ld, etb.md);
        int i = this.W;
        if (i == 1) {
            return 1;
        }
        if (i == 2) {
            return 2;
        }
        return i == 4 ? 3 : 0;
    }

    @Override // qr3
    public final void B(boolean z) {
        f(true, z);
    }

    @Override // qr3
    public final void O(String str) {
        this.h0 = true;
        this.a0.o(true, 1.0f);
        f(false, true);
    }

    public final void a() {
        int i;
        byte b = this.Q;
        if (b == 3 || b == 5) {
            int i2 = this.W;
            RadialProgress2 radialProgress2 = this.a0;
            if (i2 == 0) {
                if (MediaController.z().V(this.S)) {
                    this.W = 1;
                    radialProgress2.setIcon(getIconForCurrentState(), false, true);
                    invalidate();
                    return;
                }
                return;
            }
            if (i2 == 1) {
                if (MediaController.z().U(this.S, true)) {
                    this.W = 0;
                    radialProgress2.setIcon(getIconForCurrentState(), false, true);
                    invalidate();
                    return;
                }
                return;
            }
            int i3 = this.d;
            if (i2 != 2) {
                if (i2 == 4) {
                    if (this.M != null) {
                        ud4.H(i3).g(this.M);
                    } else if (this.K.content instanceof TLRPC.TL_webDocument) {
                        ud4.H(i3).e(null, null, c3d.c(this.K.content), null, null, null);
                    }
                    this.W = 2;
                    radialProgress2.setIcon(getIconForCurrentState(), false, true);
                    invalidate();
                    return;
                }
                return;
            }
            radialProgress2.o(false, 0.0f);
            if (this.M != null) {
                ud4.H(i3).Z(this.M, this.K, 1, 0);
            } else if (this.K.content instanceof TLRPC.TL_webDocument) {
                i = 4;
                ud4.H(i3).Y(null, null, c3d.c(this.K.content), null, null, null, null, 0L, 3, 1);
                this.W = i;
                radialProgress2.setIcon(getIconForCurrentState(), false, true);
                invalidate();
            }
            i = 4;
            this.W = i;
            radialProgress2.setIcon(getIconForCurrentState(), false, true);
            invalidate();
        }
    }

    public final void b() {
        this.S = null;
        this.Q = (byte) 0;
        TLRPC.Document document = this.M;
        if (document == null) {
            TLRPC.BotInlineResult botInlineResult = this.K;
            if (botInlineResult != null) {
                if (botInlineResult.photo != null) {
                    this.Q = (byte) 7;
                } else if (botInlineResult.type.equals(MediaStreamTrack.AUDIO_TRACK_KIND)) {
                    this.Q = (byte) 5;
                } else if (this.K.type.equals("voice")) {
                    this.Q = (byte) 3;
                }
            }
        } else if (z77.s3(document, false)) {
            this.Q = (byte) 2;
        } else if (z77.t4(this.M) || z77.K2(this.M, true)) {
            this.Q = (byte) 6;
        } else if (z77.J3(this.M)) {
            this.Q = (byte) 5;
        } else if (z77.P4(this.M)) {
            this.Q = (byte) 3;
        }
        byte b = this.Q;
        if (b == 3 || b == 5) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.out = true;
            tL_message.id = -Utilities.b.nextInt();
            tL_message.peer_id = new TLRPC.TL_peerUser();
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_message.from_id = tL_peerUser;
            TLRPC.Peer peer = tL_message.peer_id;
            int i = this.d;
            long e = dgc.h(i).e();
            tL_peerUser.user_id = e;
            peer.user_id = e;
            tL_message.date = (int) (System.currentTimeMillis() / 1000);
            tL_message.message = "";
            TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
            tL_message.media = tL_messageMediaDocument;
            tL_messageMediaDocument.flags |= 3;
            tL_messageMediaDocument.document = new TLRPC.TL_document();
            TLRPC.MessageMedia messageMedia = tL_message.media;
            messageMedia.document.file_reference = new byte[0];
            tL_message.flags |= 768;
            TLRPC.Document document2 = this.M;
            if (document2 != null) {
                messageMedia.document = document2;
                tL_message.attachPath = "";
            } else {
                String x = hq5.x(this.K.content.url, this.Q == 5 ? "mp3" : "ogg");
                TLRPC.Document document3 = tL_message.media.document;
                document3.id = 0L;
                document3.access_hash = 0L;
                document3.date = tL_message.date;
                document3.mime_type = m00.i("audio/", x);
                TLRPC.Document document4 = tL_message.media.document;
                document4.size = 0L;
                document4.dc_id = 0;
                TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
                tL_documentAttributeAudio.duration = z77.f1(this.K);
                TLRPC.BotInlineResult botInlineResult2 = this.K;
                String str = botInlineResult2.title;
                if (str == null) {
                    str = "";
                }
                tL_documentAttributeAudio.title = str;
                String str2 = botInlineResult2.description;
                tL_documentAttributeAudio.performer = str2 != null ? str2 : "";
                tL_documentAttributeAudio.flags |= 3;
                if (this.Q == 3) {
                    tL_documentAttributeAudio.voice = true;
                }
                tL_message.media.document.attributes.add(tL_documentAttributeAudio);
                TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
                StringBuilder sb = new StringBuilder();
                sb.append(Utilities.a(this.K.content.url));
                sb.append(".");
                sb.append(hq5.x(this.K.content.url, this.Q == 5 ? "mp3" : "ogg"));
                tL_documentAttributeFilename.file_name = sb.toString();
                tL_message.media.document.attributes.add(tL_documentAttributeFilename);
                File A = ud4.A(4);
                StringBuilder sb2 = new StringBuilder();
                sb2.append(Utilities.a(this.K.content.url));
                sb2.append(".");
                sb2.append(hq5.x(this.K.content.url, this.Q == 5 ? "mp3" : "ogg"));
                tL_message.attachPath = new File(A, sb2.toString()).getAbsolutePath();
            }
            this.S = new z77(i, tL_message, false, true);
        }
    }

    public final void c(boolean z, boolean z2) {
        qh2 qh2Var = this.c0;
        if (qh2Var == null) {
            return;
        }
        if (qh2Var.getVisibility() != 0) {
            qh2Var.setVisibility(0);
        }
        qh2Var.a(z, z2);
        AnimatorSet animatorSet = this.T;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.T = null;
        }
        if (!z2) {
            this.i0 = z ? 0.85f : 1.0f;
            invalidate();
            return;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.T = animatorSet2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this, this.j0, z ? 0.81f : 1.0f));
        this.T.setDuration(200L);
        this.T.addListener(new y7((byte) 25, (Object) this, z));
        this.T.start();
    }

    public final void d(int i, Object obj, TLRPC.Document document) {
        this.n = false;
        this.s = false;
        this.N = i;
        this.K = null;
        this.e = obj;
        this.M = document;
        this.O = null;
        this.R = true;
        this.y = true;
        b();
        this.Q = (byte) 2;
        requestLayout();
        this.g0 = null;
        this.h0 = false;
        this.f0 = false;
        f(false, false);
    }

    public final void e(TLRPC.BotInlineResult botInlineResult, TLRPC.User user, boolean z, boolean z2, boolean z3, boolean z4) {
        this.n = z2;
        this.s = z3;
        this.L = user;
        this.K = botInlineResult;
        this.e = botInlineResult;
        if (botInlineResult != null) {
            this.M = botInlineResult.document;
            this.O = botInlineResult.photo;
        } else {
            this.M = null;
            this.O = null;
        }
        this.R = z;
        this.y = z4;
        z5d z5dVar = this.h;
        if (z5dVar != null && z5dVar.r) {
            z5dVar.r = false;
            z5dVar.h.q(false);
            z5dVar.h.r();
            e6d.r(z5dVar.c);
        }
        this.h = (botInlineResult == null || !(botInlineResult.send_message instanceof TLRPC.TL_botInlineMessageWidget)) ? null : new z5d(this, this.d, botInlineResult, this.f);
        b();
        if (z4) {
            this.Q = (byte) 2;
        }
        requestLayout();
        this.g0 = null;
        this.h0 = false;
        this.f0 = false;
        f(false, false);
    }

    public final void f(boolean z, boolean z2) {
        boolean containsKey;
        String str = this.g0;
        if (str == null && !this.f0) {
            this.f0 = true;
            Utilities.g.c(new xx2(this, z));
            this.a0.setIcon(4, z, false);
            return;
        }
        if (TextUtils.isEmpty(str)) {
            this.W = -1;
            this.a0.setIcon(4, z, false);
            return;
        }
        if (this.M != null) {
            containsKey = ud4.H(this.d).U(this.g0);
        } else {
            containsKey = hq5.z().C.containsKey(this.g0);
        }
        if (containsKey || !this.h0) {
            sr3.q(this.d).a(this.g0, null, this);
            byte b = this.Q;
            if (b != 5 && b != 3) {
                this.W = 1;
                Float s = hq5.z().s(this.g0);
                this.a0.o(false, s != null ? s.floatValue() : 0.0f);
            } else if (containsKey) {
                this.W = 4;
                Float s2 = hq5.z().s(this.g0);
                RadialProgress2 radialProgress2 = this.a0;
                if (s2 != null) {
                    radialProgress2.o(z2, s2.floatValue());
                } else {
                    radialProgress2.o(z2, 0.0f);
                }
            } else {
                this.W = 2;
            }
        } else {
            sr3.q(this.d).v(this);
            byte b2 = this.Q;
            if (b2 == 5 || b2 == 3) {
                boolean H = MediaController.z().H(this.S);
                if (!H || (H && MediaController.z().G())) {
                    this.W = 0;
                } else {
                    this.W = 1;
                }
                this.a0.o(z2, 1.0f);
            } else {
                this.W = -1;
            }
        }
        this.a0.setIcon(getIconForCurrentState(), z, z2);
        invalidate();
    }

    public TLRPC.BotInlineResult getBotInlineResult() {
        return this.K;
    }

    public int getDate() {
        return this.N;
    }

    public TLRPC.Document getDocument() {
        return this.M;
    }

    public TLRPC.User getInlineBot() {
        return this.L;
    }

    public z77 getMessageObject() {
        return this.S;
    }

    @Override // qr3
    public int getObserverTag() {
        return this.V;
    }

    public Object getParentObject() {
        return this.e;
    }

    public ImageReceiver getPhotoImage() {
        return this.a;
    }

    public TLRPC.BotInlineResult getResult() {
        return this.K;
    }

    @Override // qr3
    public final void h(long j, long j2) {
        this.a0.o(true, Math.min(1.0f, j / j2));
        byte b = this.Q;
        if (b == 3 || b == 5) {
            if (this.W != 4) {
                f(false, true);
            }
        } else if (this.W != 1) {
            f(false, true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.a.I()) {
            f(false, false);
        }
        this.a0.e();
        if (this.h == null || getMeasuredWidth() <= 0) {
            return;
        }
        this.h.c(getMeasuredWidth() - gl.M(this.R ? 4.0f : 16.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.K();
        this.a0.f();
        sr3.q(this.d).v(this);
        z5d z5dVar = this.h;
        if (z5dVar == null || !z5dVar.r) {
            return;
        }
        z5dVar.r = false;
        z5dVar.h.q(false);
        z5dVar.h.r();
        e6d.r(z5dVar.c);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        byte b;
        z5d z5dVar = this.h;
        if (z5dVar != null) {
            z5dVar.a(canvas, gl.M(this.R ? 2.0f : 8.0f), gl.M(this.R ? 2.0f : 6.0f));
            if (!this.n || this.R) {
                return;
            }
            canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, etb.j0);
            return;
        }
        ImageReceiver imageReceiver = this.a;
        qh2 qh2Var = this.c0;
        if (qh2Var != null && (qh2Var.a.q || !imageReceiver.B() || imageReceiver.i1 != 1.0f || PhotoViewer.P0((z77) this.e))) {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), this.U);
        }
        if (this.H != null) {
            canvas.save();
            canvas.translate(gl.M(ue6.a0 ? 8.0f : gl.C), this.G);
            this.H.draw(canvas);
            canvas.restore();
        }
        StaticLayout staticLayout = this.J;
        atb atbVar = this.f;
        if (staticLayout != null) {
            etb.g3.setColor(etb.v0(etb.z6, atbVar));
            canvas.save();
            canvas.translate(gl.M(ue6.a0 ? 8.0f : gl.C), this.I);
            this.J.draw(canvas);
            canvas.restore();
        }
        if (this.F != null) {
            etb.g3.setColor(etb.v0(etb.J6, atbVar));
            canvas.save();
            canvas.translate(gl.M(ue6.a0 ? 8.0f : gl.C), this.E);
            this.F.draw(canvas);
            canvas.restore();
        }
        boolean z = this.R;
        RadialProgress2 radialProgress2 = this.a0;
        if (z) {
            TLRPC.BotInlineResult botInlineResult = this.K;
            if (botInlineResult != null) {
                TLRPC.BotInlineMessage botInlineMessage = botInlineResult.send_message;
                if ((botInlineMessage instanceof TLRPC.TL_botInlineMessageMediaGeo) || (botInlineMessage instanceof TLRPC.TL_botInlineMessageMediaVenue)) {
                    int intrinsicWidth = etb.o4.getIntrinsicWidth();
                    int intrinsicHeight = etb.o4.getIntrinsicHeight();
                    float f = imageReceiver.L0;
                    float f2 = imageReceiver.N0;
                    int z2 = (int) pp1.z(f2, intrinsicWidth, 2.0f, f);
                    float f3 = imageReceiver.M0;
                    float f4 = imageReceiver.O0;
                    int z3 = (int) pp1.z(f4, intrinsicHeight, 2.0f, f3);
                    canvas.drawRect(f, f3, f2 + f, f3 + f4, u56.k);
                    etb.o4.setBounds(z2, z3, intrinsicWidth + z2, intrinsicHeight + z3);
                    etb.o4.draw(canvas);
                }
            }
        } else {
            boolean z4 = this.b;
            u56 u56Var = this.c;
            if (!z4 || PhotoViewer.R0(this.K)) {
                u56Var.setAlpha(or7.d4);
            } else {
                u56Var.setAlpha((int) ((1.0f - imageReceiver.i1) * 255.0f));
            }
            byte b2 = this.Q;
            if (b2 == 3 || b2 == 5) {
                radialProgress2.d = etb.v0(this.r ? etb.ae : etb.Zd, atbVar);
                radialProgress2.draw(canvas);
            } else {
                TLRPC.BotInlineResult botInlineResult2 = this.K;
                if (botInlineResult2 == null || !botInlineResult2.type.equals("file")) {
                    TLRPC.BotInlineResult botInlineResult3 = this.K;
                    if (botInlineResult3 == null || !(botInlineResult3.type.equals(MediaStreamTrack.AUDIO_TRACK_KIND) || this.K.type.equals("voice"))) {
                        TLRPC.BotInlineResult botInlineResult4 = this.K;
                        if (botInlineResult4 == null || !(botInlineResult4.type.equals("venue") || this.K.type.equals("geo"))) {
                            u56Var.draw(canvas);
                        } else {
                            int intrinsicWidth2 = etb.o4.getIntrinsicWidth();
                            int intrinsicHeight2 = etb.o4.getIntrinsicHeight();
                            int M = (int) (imageReceiver.L0 + ((gl.M(52.0f) - intrinsicWidth2) / 2));
                            int M2 = (int) (imageReceiver.M0 + ((gl.M(52.0f) - intrinsicHeight2) / 2));
                            float f5 = imageReceiver.L0;
                            canvas.drawRect(f5, imageReceiver.M0, gl.M(52.0f) + f5, imageReceiver.M0 + gl.M(52.0f), u56.k);
                            etb.o4.setBounds(M, M2, intrinsicWidth2 + M, intrinsicHeight2 + M2);
                            etb.o4.draw(canvas);
                        }
                    } else {
                        int intrinsicWidth3 = etb.n4.getIntrinsicWidth();
                        int intrinsicHeight3 = etb.n4.getIntrinsicHeight();
                        int M3 = (int) (imageReceiver.L0 + ((gl.M(52.0f) - intrinsicWidth3) / 2));
                        int M4 = (int) (imageReceiver.M0 + ((gl.M(52.0f) - intrinsicHeight3) / 2));
                        float f6 = imageReceiver.L0;
                        canvas.drawRect(f6, imageReceiver.M0, gl.M(52.0f) + f6, imageReceiver.M0 + gl.M(52.0f), u56.k);
                        etb.n4.setBounds(M3, M4, intrinsicWidth3 + M3, intrinsicHeight3 + M4);
                        etb.n4.draw(canvas);
                    }
                } else {
                    int intrinsicWidth4 = etb.m4.getIntrinsicWidth();
                    int intrinsicHeight4 = etb.m4.getIntrinsicHeight();
                    int M5 = (int) (imageReceiver.L0 + ((gl.M(52.0f) - intrinsicWidth4) / 2));
                    int M6 = (int) (imageReceiver.M0 + ((gl.M(52.0f) - intrinsicHeight4) / 2));
                    float f7 = imageReceiver.L0;
                    canvas.drawRect(f7, imageReceiver.M0, gl.M(52.0f) + f7, imageReceiver.M0 + gl.M(52.0f), u56.k);
                    etb.m4.setBounds(M5, M6, intrinsicWidth4 + M5, intrinsicHeight4 + M6);
                    etb.m4.draw(canvas);
                }
            }
        }
        if (this.b) {
            if (this.K != null) {
                imageReceiver.v0(!PhotoViewer.R0(r14), false);
            }
            canvas.save();
            float f8 = this.i0;
            h51 h51Var = this.e0;
            if (h51Var != null) {
                f8 *= h51Var.a(0.1f);
            }
            canvas.scale(f8, f8, getMeasuredWidth() / 2, getMeasuredHeight() / 2);
            imageReceiver.h(canvas, null);
            canvas.restore();
        }
        if (this.R && ((b = this.Q) == 7 || b == 2)) {
            radialProgress2.draw(canvas);
        }
        if (this.n && !this.R) {
            if (ue6.a0) {
                canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth() - gl.M(gl.C), getMeasuredHeight() - 1, etb.j0);
            } else {
                canvas.drawLine(gl.M(gl.C), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, etb.j0);
            }
        }
        if (this.s) {
            etb.p4.setBounds(0, 0, getMeasuredWidth(), gl.M(3.0f));
            etb.p4.draw(canvas);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        StringBuilder sb = new StringBuilder();
        switch (this.Q) {
            case 1:
                sb.append(ue6.M0(2131753960, null));
                break;
            case 2:
                sb.append(ue6.M0(2131753956, null));
                break;
            case 3:
                sb.append(ue6.M0(2131753967, null));
                break;
            case 4:
                sb.append(ue6.M0(2131753918, null));
                break;
            case 5:
                sb.append(ue6.M0(2131753937, null));
                break;
            case 6:
                sb.append(ue6.M0(2131753921, null));
                break;
            case 7:
                sb.append(ue6.M0(2131753933, null));
                break;
        }
        StaticLayout staticLayout = this.H;
        boolean z = (staticLayout == null || TextUtils.isEmpty(staticLayout.getText())) ? false : true;
        StaticLayout staticLayout2 = this.J;
        boolean z2 = (staticLayout2 == null || TextUtils.isEmpty(staticLayout2.getText())) ? false : true;
        if (this.Q == 5 && z && z2) {
            sb.append(", ");
            sb.append(ue6.a0("AccDescrMusicInfo", null, 2131754827, this.J.getText(), this.H.getText()));
        } else {
            if (z) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(this.H.getText());
            }
            if (z2) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(this.J.getText());
            }
        }
        accessibilityNodeInfo.setText(sb);
        qh2 qh2Var = this.c0;
        if (qh2Var != null && qh2Var.a.q) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(true);
        }
        byte b = this.Q;
        if (b == 3 || b == 5) {
            int iconForCurrentState = getIconForCurrentState();
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, iconForCurrentState != 1 ? iconForCurrentState != 2 ? iconForCurrentState != 3 ? ue6.M0(2131754925, "AccActionPlay") : ue6.M0(2131754937, "AccActionCancelDownload") : ue6.M0(2131754934, "AccActionDownload") : ue6.M0(2131754926, "AccActionPause")));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x032e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0351 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x05d6  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x06c7  */
    /* JADX WARN: Removed duplicated region for block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0607  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x03d4  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x05bd  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x04bf  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x03cb  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x03bc  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x017d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:264:0x012a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0305  */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v22 */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        ArrayList arrayList;
        ArrayList arrayList2;
        boolean z;
        u56 u56Var;
        float f;
        float f2;
        u56 u56Var2;
        ?? r7;
        float f3;
        float f4;
        TLRPC.Document document;
        TLRPC.PhotoSize x;
        String str;
        TLRPC.BotInlineResult botInlineResult;
        byte b;
        ArrayList arrayList3;
        c3d c3dVar;
        String str2;
        int i3;
        int i4;
        TLRPC.PhotoSize photoSize;
        TLRPC.Document document2;
        ImageReceiver imageReceiver;
        String str3;
        String str4;
        TLRPC.TL_photoStrippedSize S;
        iq5 iq5Var;
        ImageReceiver imageReceiver2;
        ImageReceiver imageReceiver3;
        iq5 i5;
        String n;
        String concat;
        boolean z2;
        float f5;
        int M;
        qh2 qh2Var;
        TLRPC.TL_webDocument tL_webDocument;
        TLRPC.BotInlineMessage botInlineMessage;
        String str5;
        TLRPC.BotInlineResult botInlineResult2;
        String str6;
        boolean z3;
        char c;
        boolean z4;
        int i6 = 0;
        this.b = false;
        this.J = null;
        this.H = null;
        this.F = null;
        this.P = null;
        this.E = gl.M(27.0f);
        if (this.K == null && this.M == null) {
            setMeasuredDimension(gl.M(100.0f), gl.M(100.0f));
            return;
        }
        if (this.h != null) {
            int size = View.MeasureSpec.getSize(i);
            int M2 = size - gl.M(this.R ? 4.0f : 16.0f);
            z5d z5dVar = this.h;
            setMeasuredDimension(size, gl.M(this.R ? 4.0f : 12.0f) + Math.min(e6d.c(z5dVar.b, z5dVar.c, M2), gl.M(320.0f)) + (this.n ? 1 : 0));
            if (isAttachedToWindow()) {
                this.h.c(M2);
                return;
            }
            return;
        }
        int size2 = View.MeasureSpec.getSize(i);
        int M3 = (size2 - gl.M(gl.C)) - gl.M(8.0f);
        if (this.M != null) {
            arrayList2 = new ArrayList(this.M.thumbs);
        } else {
            TLRPC.BotInlineResult botInlineResult3 = this.K;
            if (botInlineResult3 == null || botInlineResult3.photo == null) {
                arrayList = null;
                z = this.R;
                u56Var = this.c;
                if (!z || (botInlineResult2 = this.K) == null) {
                    f = 100.0f;
                    f2 = 1.0f;
                    u56Var2 = u56Var;
                    r7 = 1;
                    f3 = 12.0f;
                    f4 = 4.0f;
                } else {
                    f = 100.0f;
                    if (botInlineResult2.title != null) {
                        f3 = 12.0f;
                        try {
                            f4 = 4.0f;
                            try {
                                this.H = new StaticLayout(TextUtils.ellipsize(yw3.m(this.K.title.replace('\n', ' '), etb.f3.getFontMetricsInt(), false, null, 0), etb.f3, Math.min((int) Math.ceil(etb.f3.measureText(r0)), M3), TextUtils.TruncateAt.END), etb.f3, M3 + gl.M(4.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                            } catch (Exception e) {
                                e = e;
                                zd4.g(e, true);
                                u56Var.a(this.K.title);
                                str6 = this.K.description;
                                if (str6 == null) {
                                }
                                r7 = z4;
                                if (this.K.url != null) {
                                }
                                document = this.M;
                                if (document != null) {
                                }
                            }
                        } catch (Exception e2) {
                            e = e2;
                            f4 = 4.0f;
                        }
                        u56Var.a(this.K.title);
                    } else {
                        f3 = 12.0f;
                        f4 = 4.0f;
                    }
                    str6 = this.K.description;
                    if (str6 == null) {
                        try {
                        } catch (Exception e3) {
                            e = e3;
                            f2 = 1.0f;
                            u56Var2 = u56Var;
                        }
                        try {
                            z3 = true;
                            c = ' ';
                            u56Var2 = u56Var;
                            f2 = 1.0f;
                        } catch (Exception e4) {
                            e = e4;
                            u56Var2 = u56Var;
                            f2 = 1.0f;
                            z3 = true;
                            c = ' ';
                            zd4.g(e, z3);
                            z4 = z3;
                            r7 = z4;
                            if (this.K.url != null) {
                            }
                            document = this.M;
                            if (document != null) {
                            }
                        }
                        try {
                            StaticLayout K1 = yc2.K1(yw3.m(str6, etb.g3.getFontMetricsInt(), false, null, 0), etb.g3, M3, M3, 0, 3);
                            this.J = K1;
                            z4 = z3;
                            if (K1.getLineCount() > 0) {
                                int i7 = this.I;
                                StaticLayout staticLayout = this.J;
                                this.E = i7 + staticLayout.getLineBottom(staticLayout.getLineCount() - 1) + gl.M(1.0f);
                                z4 = z3;
                            }
                        } catch (Exception e5) {
                            e = e5;
                            zd4.g(e, z3);
                            z4 = z3;
                            r7 = z4;
                            if (this.K.url != null) {
                            }
                            document = this.M;
                            if (document != null) {
                            }
                        }
                    } else {
                        f2 = 1.0f;
                        u56Var2 = u56Var;
                        z4 = true;
                        c = ' ';
                    }
                    r7 = z4;
                    if (this.K.url != null) {
                        try {
                            this.F = new StaticLayout(TextUtils.ellipsize(this.K.url.replace('\n', c), etb.g3, Math.min((int) Math.ceil(etb.g3.measureText(r0)), M3), TextUtils.TruncateAt.MIDDLE), etb.g3, M3, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                            r7 = z4;
                        } catch (Exception e6) {
                            zd4.g(e6, z4);
                            r7 = z4;
                        }
                    }
                }
                document = this.M;
                if (document != null) {
                    if (this.y || z77.s3(document, false)) {
                        this.P = ud4.x(this.M.thumbs, 90, false, null, r7);
                    } else {
                        if (z77.t4(this.M) || z77.K2(this.M, r7)) {
                            this.P = ud4.x(this.M.thumbs, 90, false, null, r7);
                            str = "webp";
                            x = null;
                            botInlineResult = this.K;
                            if (botInlineResult == null) {
                                if ((botInlineResult.content instanceof TLRPC.TL_webDocument) && (str5 = botInlineResult.type) != null) {
                                    boolean startsWith = str5.startsWith("gif");
                                    TLRPC.BotInlineResult botInlineResult4 = this.K;
                                    if (startsWith) {
                                        TLRPC.WebDocument webDocument = botInlineResult4.thumb;
                                        tL_webDocument = ((webDocument instanceof TLRPC.TL_webDocument) && "video/mp4".equals(webDocument.mime_type)) ? (TLRPC.TL_webDocument) this.K.thumb : (TLRPC.TL_webDocument) this.K.content;
                                        this.Q = (byte) 2;
                                    } else if (botInlineResult4.type.equals("photo")) {
                                        TLRPC.BotInlineResult botInlineResult5 = this.K;
                                        TLRPC.WebDocument webDocument2 = botInlineResult5.thumb;
                                        tL_webDocument = webDocument2 instanceof TLRPC.TL_webDocument ? (TLRPC.TL_webDocument) webDocument2 : (TLRPC.TL_webDocument) botInlineResult5.content;
                                    }
                                    if (tL_webDocument == null) {
                                        TLRPC.WebDocument webDocument3 = this.K.thumb;
                                        if (webDocument3 instanceof TLRPC.TL_webDocument) {
                                            tL_webDocument = (TLRPC.TL_webDocument) webDocument3;
                                        }
                                    }
                                    if (tL_webDocument == null && this.P == null && x == null) {
                                        botInlineMessage = this.K.send_message;
                                        if (!(botInlineMessage instanceof TLRPC.TL_botInlineMessageMediaVenue) || (botInlineMessage instanceof TLRPC.TL_botInlineMessageMediaGeo)) {
                                            TLRPC.GeoPoint geoPoint = botInlineMessage.geo;
                                            double d = geoPoint.lat;
                                            b = 3;
                                            arrayList3 = arrayList;
                                            double d2 = geoPoint._long;
                                            if (fg7.s1(this.d).f3 != 2) {
                                                c3dVar = c3d.b(this.K.send_message.geo, 72, 72, 15, Math.min(2, (int) Math.ceil(gl.p)));
                                                str2 = null;
                                            } else {
                                                str2 = gl.f0(this.d, d, d2, 72, 72, true, 15, -1);
                                                c3dVar = null;
                                            }
                                            if (tL_webDocument != null) {
                                                c3dVar = c3d.c(tL_webDocument);
                                            }
                                        }
                                    }
                                    b = 3;
                                    arrayList3 = arrayList;
                                    c3dVar = null;
                                    str2 = null;
                                    if (tL_webDocument != null) {
                                    }
                                }
                                tL_webDocument = null;
                                if (tL_webDocument == null) {
                                }
                                if (tL_webDocument == null) {
                                    botInlineMessage = this.K.send_message;
                                    if (!(botInlineMessage instanceof TLRPC.TL_botInlineMessageMediaVenue)) {
                                    }
                                    TLRPC.GeoPoint geoPoint2 = botInlineMessage.geo;
                                    double d3 = geoPoint2.lat;
                                    b = 3;
                                    arrayList3 = arrayList;
                                    double d22 = geoPoint2._long;
                                    if (fg7.s1(this.d).f3 != 2) {
                                    }
                                    if (tL_webDocument != null) {
                                    }
                                }
                                b = 3;
                                arrayList3 = arrayList;
                                c3dVar = null;
                                str2 = null;
                                if (tL_webDocument != null) {
                                }
                            } else {
                                b = 3;
                                arrayList3 = arrayList;
                                c3dVar = null;
                                str2 = null;
                            }
                            if (this.M != null) {
                                for (int i8 = 0; i8 < this.M.attributes.size(); i8++) {
                                    TLRPC.DocumentAttribute documentAttribute = this.M.attributes.get(i8);
                                    if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                                        i3 = documentAttribute.w;
                                        i4 = documentAttribute.h;
                                        break;
                                    }
                                }
                            }
                            i3 = 0;
                            i4 = 0;
                            if (i3 != 0 || i4 == 0) {
                                photoSize = this.P;
                                if (photoSize == null) {
                                    if (x != null) {
                                        x.size = -1;
                                    }
                                    i3 = photoSize.w;
                                    i4 = photoSize.h;
                                } else {
                                    TLRPC.BotInlineResult botInlineResult6 = this.K;
                                    if (botInlineResult6 != null) {
                                        int[] g1 = z77.g1(botInlineResult6);
                                        int i9 = g1[0];
                                        i4 = g1[r7];
                                        i3 = i9;
                                    }
                                }
                            }
                            if (i3 != 0 || i4 == 0) {
                                i3 = gl.M(80.0f);
                                i4 = i3;
                            }
                            document2 = this.M;
                            imageReceiver = this.a;
                            if (document2 != null && this.P == null && c3dVar == null && str2 == null) {
                                imageReceiver3 = imageReceiver;
                            } else {
                                if (this.R) {
                                    str3 = "52_52_b";
                                    str4 = "52_52";
                                } else {
                                    int min = Math.min(i3, i4) / 3;
                                    if (this.Q == 2) {
                                        Locale locale = Locale.US;
                                        String n2 = pp1.n((int) (min / gl.p), "_80_b");
                                        boolean z5 = wja.a;
                                        if (mb6.e(2048) || this.x) {
                                            str4 = n2;
                                            str3 = str4;
                                        } else {
                                            concat = n2.concat("_firstframe");
                                            n = n2.concat("_firstframe");
                                        }
                                    } else {
                                        Locale locale2 = Locale.US;
                                        n = pp1.n((int) (min / gl.p), "_80");
                                        concat = n.concat("_b");
                                    }
                                    str4 = n;
                                    str3 = concat;
                                }
                                imageReceiver.S0 = this.Q != 6 ? r7 : false;
                                S = ud4.S(arrayList3);
                                if (S != null) {
                                    TLRPC.Document document3 = this.M;
                                    if (document3 != null) {
                                        i5 = iq5.c(S, document3);
                                    } else {
                                        TLRPC.Photo photo = this.O;
                                        if (photo != null) {
                                            i5 = iq5.i(S, photo);
                                        }
                                    }
                                    iq5Var = i5;
                                    if (this.Q == 2) {
                                        TLRPC.Document document4 = this.M;
                                        if (document4 != null) {
                                            TLRPC.VideoSize J0 = z77.J0(document4);
                                            TLRPC.Document document5 = this.M;
                                            if (J0 != null) {
                                                iq5 d4 = iq5.d(J0, document5);
                                                StringBuilder sb = new StringBuilder("100_100");
                                                boolean z6 = wja.a;
                                                sb.append((mb6.e(2048) || this.x) ? "" : "_firstframe");
                                                imageReceiver2 = imageReceiver;
                                                imageReceiver2.Y(d4, sb.toString(), iq5.c(this.P, this.M), str4, iq5Var, str3, null, -1L, str, this.e, 1);
                                            } else {
                                                imageReceiver2 = imageReceiver;
                                                iq5 b2 = iq5.b(document5);
                                                if (this.y) {
                                                    b2.p = (byte) 2;
                                                }
                                                StringBuilder sb2 = new StringBuilder("100_100");
                                                boolean z7 = wja.a;
                                                sb2.append((mb6.e(2048) || this.x) ? "" : "_firstframe");
                                                imageReceiver2.Y(b2, sb2.toString(), iq5.c(this.P, this.M), str4, iq5Var, str3, null, this.M.size, str, this.e, 0);
                                            }
                                        } else {
                                            imageReceiver2 = imageReceiver;
                                            if (c3dVar != null) {
                                                imageReceiver2.Y(iq5.p(c3dVar), "100_100", iq5.i(this.P, this.O), str4, iq5Var, str3, null, -1L, str, this.e, 1);
                                            } else {
                                                imageReceiver2.Y(iq5.g(str2), "100_100", iq5.i(this.P, this.O), str4, iq5Var, str3, null, -1L, str, this.e, 1);
                                            }
                                        }
                                    } else {
                                        imageReceiver2 = imageReceiver;
                                        if (this.P != null) {
                                            jlb f6 = rq3.f(this.M, etb.a7, f2, null);
                                            if (z77.p(this.M)) {
                                                TLRPC.Document document6 = this.M;
                                                if (f6 != null) {
                                                    imageReceiver2.Y(iq5.b(document6), "80_80", null, null, iq5Var, str3, f6, this.P.size, str, this.e, 0);
                                                } else {
                                                    imageReceiver2.Y(iq5.b(document6), "80_80", iq5.c(this.P, this.M), str3, iq5Var, str3, null, this.P.size, str, this.e, 0);
                                                }
                                            } else {
                                                TLRPC.Document document7 = this.M;
                                                if (document7 != null) {
                                                    TLRPC.PhotoSize photoSize2 = this.P;
                                                    if (f6 != null) {
                                                        imageReceiver2.Y(iq5.c(photoSize2, document7), str4, null, null, iq5Var, str3, f6, this.P.size, str, this.e, 0);
                                                    } else {
                                                        imageReceiver2.Y(iq5.c(photoSize2, document7), str4, iq5.i(x, this.O), str3, iq5Var, str3, null, this.P.size, str, this.e, 0);
                                                    }
                                                } else {
                                                    imageReceiver2.Y(iq5.i(this.P, this.O), str4, iq5.i(x, this.O), str3, iq5Var, str3, null, this.P.size, str, this.e, 0);
                                                }
                                            }
                                        } else if (c3dVar != null) {
                                            imageReceiver2.Y(iq5.p(c3dVar), str4, iq5.i(x, this.O), str3, iq5Var, str3, null, -1L, str, this.e, 1);
                                        } else {
                                            imageReceiver2.Y(iq5.g(str2), str4, iq5.i(x, this.O), str3, iq5Var, str3, null, -1L, str, this.e, 1);
                                        }
                                    }
                                    imageReceiver3 = imageReceiver2;
                                    boolean z8 = wja.a;
                                    if (!mb6.e(2048) || this.x) {
                                        imageReceiver3.u0 = r7;
                                        imageReceiver3.w0(false);
                                    } else {
                                        imageReceiver3.u0 = false;
                                        imageReceiver3.x0();
                                    }
                                    this.b = r7;
                                }
                                iq5Var = null;
                                if (this.Q == 2) {
                                }
                                imageReceiver3 = imageReceiver2;
                                boolean z82 = wja.a;
                                if (mb6.e(2048)) {
                                }
                                imageReceiver3.u0 = r7;
                                imageReceiver3.w0(false);
                                this.b = r7;
                            }
                            z2 = this.R;
                            RadialProgress2 radialProgress2 = this.a0;
                            if (z2) {
                                StaticLayout staticLayout2 = this.H;
                                if (staticLayout2 != null && staticLayout2.getLineCount() != 0) {
                                    StaticLayout staticLayout3 = this.H;
                                    i6 = staticLayout3.getLineBottom(staticLayout3.getLineCount() - r7);
                                }
                                StaticLayout staticLayout4 = this.J;
                                if (staticLayout4 != null && staticLayout4.getLineCount() != 0) {
                                    StaticLayout staticLayout5 = this.J;
                                    i6 += staticLayout5.getLineBottom(staticLayout5.getLineCount() - r7);
                                }
                                StaticLayout staticLayout6 = this.F;
                                if (staticLayout6 != null && staticLayout6.getLineCount() > 0) {
                                    StaticLayout staticLayout7 = this.F;
                                    i6 += staticLayout7.getLineBottom(staticLayout7.getLineCount() - r7);
                                }
                                setMeasuredDimension(View.MeasureSpec.getSize(i), rw6.e(16.0f, Math.max(gl.M(52.0f), i6), gl.M(68.0f)) + (this.n ? 1 : 0));
                                int M4 = gl.M(52.0f);
                                if (ue6.a0) {
                                    f5 = 8.0f;
                                    M = rw6.y(8.0f, View.MeasureSpec.getSize(i), M4);
                                } else {
                                    f5 = 8.0f;
                                    M = gl.M(8.0f);
                                }
                                u56Var2.setBounds(M, gl.M(f5), M + M4, gl.M(60.0f));
                                float f7 = M4;
                                imageReceiver3.i0(M, gl.M(f5), f7, f7);
                                byte b3 = this.Q;
                                if (b3 == b || b3 == 5) {
                                    radialProgress2.setCircleRadius(gl.M(24.0f));
                                    radialProgress2.p(gl.M(f4) + M, gl.M(f3), gl.M(48.0f) + M, gl.M(56.0f));
                                }
                            } else {
                                int size3 = View.MeasureSpec.getSize(i2);
                                if (size3 == 0) {
                                    size3 = gl.M(f);
                                }
                                setMeasuredDimension(size2, size3);
                                int D = zo8.D(24.0f, size2, 2);
                                int D2 = zo8.D(24.0f, size3, 2);
                                radialProgress2.p(D, D2, gl.M(24.0f) + D, gl.M(24.0f) + D2);
                                radialProgress2.setCircleRadius(gl.M(f3));
                                imageReceiver3.i0(0.0f, 0.0f, size2, size3);
                            }
                            qh2Var = this.c0;
                            if (qh2Var == null) {
                                measureChildWithMargins(qh2Var, i, 0, i2, 0);
                                return;
                            }
                            return;
                        }
                        byte b4 = this.Q;
                        if (b4 != 5 && b4 != 3) {
                            this.P = ud4.x(this.M.thumbs, 90, false, null, r7);
                        }
                    }
                    x = null;
                    str = null;
                    botInlineResult = this.K;
                    if (botInlineResult == null) {
                    }
                    if (this.M != null) {
                    }
                    i3 = 0;
                    i4 = 0;
                    if (i3 != 0) {
                    }
                    photoSize = this.P;
                    if (photoSize == null) {
                    }
                    if (i3 != 0) {
                    }
                    i3 = gl.M(80.0f);
                    i4 = i3;
                    document2 = this.M;
                    imageReceiver = this.a;
                    if (document2 != null) {
                    }
                    if (this.R) {
                    }
                    imageReceiver.S0 = this.Q != 6 ? r7 : false;
                    S = ud4.S(arrayList3);
                    if (S != null) {
                    }
                    iq5Var = null;
                    if (this.Q == 2) {
                    }
                    imageReceiver3 = imageReceiver2;
                    boolean z822 = wja.a;
                    if (mb6.e(2048)) {
                    }
                    imageReceiver3.u0 = r7;
                    imageReceiver3.w0(false);
                    this.b = r7;
                    z2 = this.R;
                    RadialProgress2 radialProgress22 = this.a0;
                    if (z2) {
                    }
                    qh2Var = this.c0;
                    if (qh2Var == null) {
                    }
                } else {
                    TLRPC.BotInlineResult botInlineResult7 = this.K;
                    if (botInlineResult7 != null && botInlineResult7.photo != null) {
                        this.P = ud4.x(arrayList, gl.Z0(false), r7, null, r7);
                        x = ud4.x(arrayList, 80, false, null, r7);
                        if (x != this.P) {
                            str = null;
                            botInlineResult = this.K;
                            if (botInlineResult == null) {
                            }
                            if (this.M != null) {
                            }
                            i3 = 0;
                            i4 = 0;
                            if (i3 != 0) {
                            }
                            photoSize = this.P;
                            if (photoSize == null) {
                            }
                            if (i3 != 0) {
                            }
                            i3 = gl.M(80.0f);
                            i4 = i3;
                            document2 = this.M;
                            imageReceiver = this.a;
                            if (document2 != null) {
                            }
                            if (this.R) {
                            }
                            imageReceiver.S0 = this.Q != 6 ? r7 : false;
                            S = ud4.S(arrayList3);
                            if (S != null) {
                            }
                            iq5Var = null;
                            if (this.Q == 2) {
                            }
                            imageReceiver3 = imageReceiver2;
                            boolean z8222 = wja.a;
                            if (mb6.e(2048)) {
                            }
                            imageReceiver3.u0 = r7;
                            imageReceiver3.w0(false);
                            this.b = r7;
                            z2 = this.R;
                            RadialProgress2 radialProgress222 = this.a0;
                            if (z2) {
                            }
                            qh2Var = this.c0;
                            if (qh2Var == null) {
                            }
                        }
                    }
                    x = null;
                    str = null;
                    botInlineResult = this.K;
                    if (botInlineResult == null) {
                    }
                    if (this.M != null) {
                    }
                    i3 = 0;
                    i4 = 0;
                    if (i3 != 0) {
                    }
                    photoSize = this.P;
                    if (photoSize == null) {
                    }
                    if (i3 != 0) {
                    }
                    i3 = gl.M(80.0f);
                    i4 = i3;
                    document2 = this.M;
                    imageReceiver = this.a;
                    if (document2 != null) {
                    }
                    if (this.R) {
                    }
                    imageReceiver.S0 = this.Q != 6 ? r7 : false;
                    S = ud4.S(arrayList3);
                    if (S != null) {
                    }
                    iq5Var = null;
                    if (this.Q == 2) {
                    }
                    imageReceiver3 = imageReceiver2;
                    boolean z82222 = wja.a;
                    if (mb6.e(2048)) {
                    }
                    imageReceiver3.u0 = r7;
                    imageReceiver3.w0(false);
                    this.b = r7;
                    z2 = this.R;
                    RadialProgress2 radialProgress2222 = this.a0;
                    if (z2) {
                    }
                    qh2Var = this.c0;
                    if (qh2Var == null) {
                    }
                }
            } else {
                arrayList2 = new ArrayList(this.K.photo.sizes);
            }
        }
        arrayList = arrayList2;
        z = this.R;
        u56Var = this.c;
        if (z) {
        }
        f = 100.0f;
        f2 = 1.0f;
        u56Var2 = u56Var;
        r7 = 1;
        f3 = 12.0f;
        f4 = 4.0f;
        document = this.M;
        if (document != null) {
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        TLRPC.WebDocument webDocument;
        if (this.R || this.d0 == null || this.K == null) {
            return super.onTouchEvent(motionEvent);
        }
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        Typeface typeface = gl.a;
        byte b = this.Q;
        u56 u56Var = this.c;
        boolean z = true;
        if (b == 3 || b == 5) {
            boolean contains = u56Var.getBounds().contains(x, y);
            int action = motionEvent.getAction();
            RadialProgress2 radialProgress2 = this.a0;
            if (action == 0) {
                if (contains) {
                    this.r = true;
                    radialProgress2.n(true, false);
                    invalidate();
                }
            } else if (this.r) {
                if (motionEvent.getAction() == 1) {
                    this.r = false;
                    playSoundEffect(0);
                    a();
                    invalidate();
                } else if (motionEvent.getAction() == 3) {
                    this.r = false;
                    invalidate();
                } else if (motionEvent.getAction() == 2 && !contains) {
                    this.r = false;
                    invalidate();
                }
                radialProgress2.n(this.r, false);
            }
            z = false;
        } else {
            TLRPC.BotInlineResult botInlineResult = this.K;
            if (botInlineResult != null && (webDocument = botInlineResult.content) != null && !TextUtils.isEmpty(webDocument.url)) {
                if (motionEvent.getAction() == 0) {
                    if (u56Var.getBounds().contains(x, y)) {
                        this.r = true;
                    }
                } else if (this.r) {
                    if (motionEvent.getAction() == 1) {
                        this.r = false;
                        playSoundEffect(0);
                        ((k47) this.d0).a.W.b.k(getResult());
                    } else if (motionEvent.getAction() == 3) {
                        this.r = false;
                    } else if (motionEvent.getAction() == 2 && !u56Var.getBounds().contains(x, y)) {
                        this.r = false;
                    }
                }
            }
            z = false;
        }
        return !z ? super.onTouchEvent(motionEvent) : z;
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        byte b;
        if (i != 16 || ((b = this.Q) != 3 && b != 5)) {
            return super.performAccessibilityAction(i, bundle);
        }
        a();
        return true;
    }

    public void setCanPreviewGif(boolean z) {
        this.w = z;
    }

    public void setDelegate(yx2 yx2Var) {
        this.d0 = yx2Var;
    }

    public void setIsKeyboard(boolean z) {
        this.x = z;
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        super.setPressed(z);
        h51 h51Var = this.e0;
        if (h51Var != null) {
            h51Var.c(z || this.b0);
        }
    }

    public void setScaled(boolean z) {
        this.b0 = z;
        h51 h51Var = this.e0;
        if (h51Var != null) {
            h51Var.c(isPressed() || this.b0);
        }
    }

    @Override // qr3
    public final void l(long j, long j2) {
    }

    public zx2(Context context) {
        this(null, context, false);
    }
}
