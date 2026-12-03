// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.media.RemoteControlClient;
import android.opengl.GLES20;
import android.os.SystemClock;
import android.util.Property;
import android.view.TextureView;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.widget.OverScroller;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MusicPlayerService;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
import org.webrtc.VideoFrame;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class y87 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ y87(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.User X1;
        int S;
        View m;
        int M;
        float f;
        int i;
        t84 t84Var;
        byte b = 4;
        switch (this.a) {
            case 0:
                u97 u97Var = (u97) this.b;
                ValueAnimator valueAnimator = u97Var.h;
                if (valueAnimator == null || valueAnimator.isRunning()) {
                    return;
                }
                u97Var.h.start();
                return;
            case 1:
                ((bb7) this.b).U.animate().alpha(1.0f).setDuration(230L);
                return;
            case 2:
                qm7 qm7Var = (qm7) this.b;
                String str = qm7Var.a2;
                if (str != null) {
                    if (qm7Var.d2 >= 0) {
                        ConnectionsManager.getInstance(qm7Var.a).cancelRequest(qm7Var.d2, true);
                        qm7Var.d2 = -1;
                    }
                    Boolean bool = qm7Var.i2;
                    boolean z = bool != null && bool.booleanValue();
                    t65 t65Var = new t65(qm7Var, str, (byte) 9);
                    int i2 = xgc.t0;
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = ix2.r(i2).f0;
                    if (arrayList2 == null || arrayList2.isEmpty()) {
                        ix2.r(i2).A(0L, false);
                    }
                    yg7 s1 = yg7.s1(i2);
                    String lowerCase = str.toLowerCase();
                    String J3 = ol.J3(lowerCase);
                    if (arrayList2 != null) {
                        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                            TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) arrayList2.get(i3);
                            if (tL_contact != null && (X1 = s1.X1(Long.valueOf(tL_contact.user_id))) != null && ((z || !X1.bot) && !lhc.C(X1.id) && !lhc.D(X1))) {
                                String lowerCase2 = lhc.r(X1).toLowerCase();
                                String J32 = ol.J3(lowerCase2);
                                if (lowerCase2.startsWith(lowerCase) || cn9.t(" ", lowerCase, lowerCase2) || J32.startsWith(J3) || J32.contains(" ".concat(J3))) {
                                    arrayList.add(X1);
                                } else if (X1.usernames != null) {
                                    for (int i4 = 0; i4 < X1.usernames.size(); i4++) {
                                        TLRPC.TL_username tL_username = X1.usernames.get(i4);
                                        if (tL_username != null && tL_username.active) {
                                            String lowerCase3 = tL_username.username.toLowerCase();
                                            if (lowerCase3.startsWith(lowerCase) || cn9.t("_", lowerCase, lowerCase3) || lowerCase3.startsWith(J3) || lowerCase3.contains(" ".concat(J3))) {
                                                arrayList.add(X1);
                                            }
                                        }
                                    }
                                } else {
                                    String str2 = X1.username;
                                    if (str2 != null) {
                                        String lowerCase4 = str2.toLowerCase();
                                        if (lowerCase4.startsWith(lowerCase) || cn9.t("_", lowerCase, lowerCase4) || lowerCase4.startsWith(J3) || lowerCase4.contains(" ".concat(J3))) {
                                            arrayList.add(X1);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    t65Var.a(arrayList);
                    return;
                }
                return;
            case 3:
                MusicPlayerService musicPlayerService = (MusicPlayerService) this.b;
                if (musicPlayerService.a == null || MediaController.y().v0 == null) {
                    return;
                }
                if (MediaController.y().v0.j0 == -9223372036854775807L) {
                    ol.e3(this, 500L);
                    return;
                }
                RemoteControlClient.MetadataEditor editMetadata = musicPlayerService.a.editMetadata(false);
                editMetadata.putLong(9, MediaController.y().v0.j0 * 1000);
                editMetadata.apply();
                musicPlayerService.a.setPlaybackState(MediaController.y().F() ? (byte) 2 : (byte) 3, Math.max(MediaController.y().v0.i0 * 1000, 100L), MediaController.y().F() ? 0.0f : 1.0f);
                return;
            case 4:
                a.b.sendBroadcast((Intent) this.b);
                return;
            case 5:
                j64 j64Var = ((rgb) this.b).D0;
                if (j64Var instanceof prb) {
                    ((prb) j64Var).getEditText();
                    return;
                }
                return;
            case 6:
                o28 o28Var = (o28) this.b;
                if (o28Var.n && o28Var.isAttachedToWindow()) {
                    o28Var.d();
                    o28Var.postOnAnimation(this);
                    return;
                }
                return;
            case 7:
                ((d48) this.b).d();
                return;
            case 8:
                nb8 nb8Var = (nb8) this.b;
                if (nb8Var.E1 && nb8Var.V0) {
                    gib gibVar = ((xhb) nb8Var.K1).d;
                    gibVar.l1 = false;
                    gibVar.U();
                    return;
                }
                return;
            case 9:
                md8 md8Var = (md8) this.b;
                TextView textView = md8Var.b;
                textView.setTag(null);
                AnimatorSet animatorSet = new AnimatorSet();
                md8Var.d = animatorSet;
                Property property = View.ALPHA;
                animatorSet.playTogether(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 0.0f), ObjectAnimator.ofFloat(md8Var.a, (Property<TextView, Float>) property, 1.0f));
                md8Var.d.setDuration(250L);
                md8Var.d.setInterpolator(new DecelerateInterpolator());
                md8Var.d.addListener(new jb8(this, r15));
                md8Var.d.start();
                return;
            case 10:
                bn8 bn8Var = (bn8) this.b;
                y87 y87Var = bn8Var.z0;
                en8 en8Var = bn8Var.c0;
                if (en8Var != null) {
                    EditTextBoldCursor editField = en8Var.getEditField();
                    if (bn8Var.V || editField == null || !bn8Var.U || bn8Var.Z || ol.D || ol.E || !ol.P1()) {
                        return;
                    }
                    editField.requestFocus();
                    ol.F3(editField);
                    ol.r(y87Var);
                    ol.e3(y87Var, 100L);
                    return;
                }
                return;
            case 11:
                wp8 wp8Var = (wp8) this.b;
                ArrayList arrayList3 = wp8Var.o3;
                if (wp8Var.v3) {
                    if (!arrayList3.isEmpty() && (S = RecyclerView.S((ir8) z00.g(1, arrayList3))) >= 0 && (m = wp8Var.g3.m(S + 1)) != null) {
                        wp8Var.l3 = false;
                        wp8Var.G1(m, true);
                        wp8Var.A0(0, m.getTop() - ((wp8Var.getMeasuredHeight() - m.getMeasuredHeight()) / 2), ol.H);
                    }
                    wp8Var.H1();
                    return;
                }
                return;
            case 12:
                p39 p39Var = (p39) this.b;
                p39Var.y = true;
                ValueAnimator valueAnimator2 = p39Var.z;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                p39Var.x = 0.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                p39Var.z = ofFloat;
                ofFloat.addUpdateListener(p39Var.b0);
                p39Var.z.setInterpolator(new LinearInterpolator());
                p39Var.z.setDuration(150L);
                p39Var.z.start();
                return;
            case 13:
                t49 t49Var = (t49) this.b;
                CameraView cameraView = t49Var.b;
                if (!t49Var.i0 || cameraView == null) {
                    return;
                }
                TextureView textureView = cameraView.getTextureView();
                int width = textureView.getWidth();
                int height = textureView.getHeight();
                if (width > 0 && height > 0) {
                    if (width > 720 || height > 720) {
                        float f2 = width;
                        float f3 = height;
                        float min = Math.min(720.0f / f2, 720.0f / f3);
                        width = Math.max(1, (int) (f2 * min));
                        height = Math.max(1, (int) (f3 * min));
                    }
                    Bitmap bitmap = ((t49) this.b).l0;
                    if (bitmap == null || bitmap.getWidth() != width || ((t49) this.b).l0.getHeight() != height) {
                        ((t49) this.b).l0 = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                    }
                    try {
                        textureView.getBitmap(((t49) this.b).l0);
                        t49 t49Var2 = (t49) this.b;
                        dm4 f4 = t49.f(t49Var2.l0, t49Var2.j0, t49Var2.k0, t49Var2.P);
                        if (f4 != null) {
                            ol.d3(new r49(this, f4, r3));
                            return;
                        }
                    } catch (Throwable th) {
                        ue4.g(th, true);
                    }
                }
                if (((t49) this.b).i0) {
                    ((t49) this.b).h0.postDelayed(this, 150L);
                    return;
                }
                return;
            case 14:
                lc9 lc9Var = (lc9) this.b;
                f54 f54Var = lc9Var.g2;
                int[] iArr = lc9Var.l2;
                bw1 bw1Var = (bw1) f54Var.d;
                iArr[0] = (int) bw1Var.R9;
                iArr[1] = bw1Var.ab;
                if (lc9Var.i2) {
                    M = -ol.M(12.0f);
                    lc9Var.Q0(0.0f, lc9Var.l2[0]);
                } else {
                    M = ol.M(12.0f);
                    lc9Var.Q0(0.0f, lc9Var.getMeasuredHeight() - lc9Var.l2[1]);
                }
                ((bw1) lc9Var.g2.d).A0.scrollBy(0, M);
                if (lc9Var.h2) {
                    ol.d3(lc9Var.D2);
                    return;
                }
                return;
            case 15:
                sb9 sb9Var = (sb9) this.b;
                y87 y87Var2 = sb9Var.j0;
                if (sb9Var.n) {
                    ol.r(y87Var2);
                    ol.e3(y87Var2, 4000L);
                    return;
                } else {
                    sb9Var.V = false;
                    sb9Var.invalidate();
                    return;
                }
            case 16:
                sd9 sd9Var = (sd9) this.b;
                RecyclerView recyclerView = sd9Var.a;
                if (recyclerView != null) {
                    if (sd9Var.g) {
                        recyclerView.scrollBy(0, -sd9Var.i);
                        ol.d3(this);
                        return;
                    } else {
                        if (sd9Var.h) {
                            recyclerView.scrollBy(0, sd9Var.i);
                            ol.d3(this);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 17:
                ((wg3) this.b).c();
                return;
            case 18:
                wf9 wf9Var = (wf9) this.b;
                if (!wf9Var.f || wf9Var.E.E) {
                    return;
                }
                wf9Var.a();
                GLES20.glBindFramebuffer(36160, 0);
                wf9 wf9Var2 = (wf9) this.b;
                GLES20.glViewport(0, 0, wf9Var2.n, wf9Var2.r);
                GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                GLES20.glClear(TLObject.FLAG_14);
                l28 l28Var = ((wf9) this.b).E.c;
                if (l28Var.r != null) {
                    if (l28Var.D != null && l28Var.F != null && l28Var.E) {
                        GLES20.glBindFramebuffer(36160, 0);
                        bia biaVar = (bia) l28Var.r.get("videoBlur");
                        if (biaVar != null) {
                            GLES20.glUseProgram(biaVar.a);
                            GLES20.glUniformMatrix4fv(biaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(l28Var.y));
                            GLES20.glUniform1f(biaVar.d("flipy"), 0.0f);
                            GLES20.glUniform1i(biaVar.d("texture"), 0);
                            GLES20.glActiveTexture(33984);
                            GLES20.glBindTexture(3553, l28Var.D.c());
                            GLES20.glTexParameteri(3553, 10241, 9729);
                            GLES20.glUniform1i(biaVar.d("blured"), 1);
                            GLES20.glActiveTexture(33985);
                            vm0 vm0Var = l28Var.F.m;
                            GLES20.glBindTexture(3553, vm0Var != null ? vm0Var.s[2] : -1);
                            if (l28Var.b == null || !(l28Var.i instanceof p11)) {
                                GLES20.glUniform1f(biaVar.d("eraser"), 0.0f);
                            } else {
                                GLES20.glUniform1f(biaVar.d("eraser"), 1.0f);
                                GLES20.glUniform1i(biaVar.d("mask"), 2);
                                GLES20.glActiveTexture(33986);
                                GLES20.glBindTexture(3553, l28Var.g());
                            }
                            GLES20.glBlendFunc(1, 0);
                            GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) l28Var.m);
                            GLES20.glEnableVertexAttribArray(0);
                            GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) l28Var.n);
                            GLES20.glEnableVertexAttribArray(1);
                            synchronized (l28Var.F.h) {
                                GLES20.glDrawArrays(5, 0, 4);
                            }
                        }
                    }
                    if (l28Var.b != null) {
                        l28Var.n(l28Var.g(), l28Var.b, (1.0f - (l28Var.I * 0.5f)) - (l28Var.J * 0.5f));
                    } else if (l28Var.c != null) {
                        l28Var.o(l28Var.j(), l28Var.g(), l28Var.c, 1.0f);
                    } else {
                        int j = l28Var.j();
                        f = 0.5f;
                        bia biaVar2 = (bia) l28Var.r.get(l28Var.G ? "maskingBlit" : "blit");
                        if (j != 0 && biaVar2 != null) {
                            GLES20.glUseProgram(biaVar2.a);
                            GLES20.glUniformMatrix4fv(biaVar2.d("mvpMatrix"), 1, false, FloatBuffer.wrap(l28Var.y));
                            GLES20.glUniform1f(biaVar2.d("alpha"), 1.0f);
                            if (l28Var.G) {
                                GLES20.glUniform1i(biaVar2.d("texture"), 1);
                                GLES20.glUniform1i(biaVar2.d("mask"), 0);
                                GLES20.glUniform1f(biaVar2.d("preview"), 0.4f);
                                GLES20.glActiveTexture(33984);
                                GLES20.glBindTexture(3553, j);
                                GLES20.glActiveTexture(33985);
                                GLES20.glBindTexture(3553, l28Var.l.c());
                            } else {
                                GLES20.glUniform1i(biaVar2.d("texture"), 0);
                                GLES20.glActiveTexture(33984);
                                GLES20.glBindTexture(3553, j);
                            }
                            GLES20.glBlendFunc(1, 771);
                            GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) l28Var.m);
                            GLES20.glEnableVertexAttribArray(0);
                            GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) l28Var.n);
                            GLES20.glEnableVertexAttribArray(1);
                            GLES20.glDrawArrays(5, 0, 4);
                            f9f.a();
                        }
                        i = l28Var.q;
                        if (i != 0 && l28Var.d != null && l28Var.I > 0.0f) {
                            l28Var.o(i, l28Var.g(), l28Var.d, (l28Var.J * f) + (l28Var.I * f));
                        }
                    }
                    f = 0.5f;
                    i = l28Var.q;
                    if (i != 0) {
                        l28Var.o(i, l28Var.g(), l28Var.d, (l28Var.J * f) + (l28Var.I * f));
                    }
                }
                GLES20.glBlendFunc(1, 771);
                wf9 wf9Var3 = (wf9) this.b;
                wf9Var3.b.eglSwapBuffers(wf9Var3.c, wf9Var3.e);
                yf9 yf9Var = ((wf9) this.b).E;
                if (!yf9Var.s) {
                    yf9Var.s = true;
                    ol.d3(new ta9(this, (byte) 6));
                }
                if (((wf9) this.b).h) {
                    return;
                }
                ((wf9) this.b).h = true;
                return;
            case 19:
                ((pk9) this.b).i();
                return;
            case 20:
                xp9 xp9Var = (xp9) this.b;
                OverScroller overScroller = xp9Var.p0;
                if (overScroller == null || xp9Var.Y == null || !overScroller.computeScrollOffset()) {
                    return;
                }
                int currX = xp9Var.p0.getCurrX();
                r3 = currX >= 0 ? currX : (byte) 0;
                int i5 = xp9Var.f0;
                if (r3 > i5) {
                    r3 = i5;
                }
                if (r3 != xp9Var.g0) {
                    xp9Var.g0 = r3;
                    xp9Var.Y.invalidate();
                }
                if (xp9Var.p0.isFinished()) {
                    return;
                }
                xp9Var.Y.postOnAnimation(this);
                return;
            case 21:
                aq9 aq9Var = (aq9) this.b;
                OverScroller overScroller2 = aq9Var.x0;
                if (overScroller2 == null || aq9Var.Y == null || !overScroller2.computeScrollOffset()) {
                    return;
                }
                int currX2 = aq9Var.x0.getCurrX();
                r3 = currX2 >= 0 ? currX2 : (byte) 0;
                int i6 = aq9Var.d0;
                if (r3 > i6) {
                    r3 = i6;
                }
                if (r3 != aq9Var.e0) {
                    aq9Var.e0 = r3;
                    aq9Var.a0(aq9Var.V, aq9Var.W, aq9Var.X);
                    aq9Var.Y.invalidate();
                }
                if (aq9Var.x0.isFinished()) {
                    return;
                }
                aq9Var.Y.postOnAnimation(this);
                return;
            case 22:
                fq9 fq9Var = (fq9) this.b;
                OverScroller overScroller3 = fq9Var.B0;
                if (overScroller3 == null || fq9Var.Y == null || !overScroller3.computeScrollOffset()) {
                    return;
                }
                int currX3 = fq9Var.B0.getCurrX();
                r3 = currX3 >= 0 ? currX3 : (byte) 0;
                int i7 = fq9Var.k0;
                if (r3 > i7) {
                    r3 = i7;
                }
                if (r3 != fq9Var.l0) {
                    fq9Var.l0 = r3;
                    fq9Var.a0(fq9Var.V, fq9Var.W, fq9Var.X);
                    fq9Var.Y.invalidate();
                }
                if (fq9Var.B0.isFinished()) {
                    return;
                }
                fq9Var.Y.postOnAnimation(this);
                return;
            case 23:
                su9 su9Var = (su9) this.b;
                if (su9Var.b0 == 5 && (t84Var = su9Var.X) != null && su9Var.A) {
                    long k = t84Var.k();
                    long j2 = su9Var.L;
                    if (k < j2 || k >= su9Var.M) {
                        su9Var.X.k1(j2);
                    }
                    su9Var.d.getClass();
                    su9Var.i.postDelayed(this, 33L);
                    return;
                }
                return;
            case 24:
                sw9 sw9Var = (sw9) this.b;
                oj8 oj8Var = sw9Var.e;
                if (oj8Var != null) {
                    if (!sw9Var.b.a(sw9Var.s)) {
                        qw9 qw9Var = sw9Var.h;
                        if (qw9Var == null) {
                            qw9Var = new qw9();
                            sw9Var.h = qw9Var;
                        }
                        VideoFrame videoFrame = qw9Var.b;
                        if (videoFrame != null) {
                            oj8Var.onFrame(videoFrame);
                        }
                    }
                    ol.e3(this, 500L);
                    return;
                }
                return;
            case 25:
                rw9 rw9Var = (rw9) this.b;
                rw9Var.a();
                if (rw9Var.b) {
                    ol.e3(this, 500L);
                    return;
                }
                return;
            case 26:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = (ScrollSlidingTextTabStrip) this.b;
                if (scrollSlidingTextTabStrip.I) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (elapsedRealtime > 17) {
                        elapsedRealtime = 17;
                    }
                    float f5 = (elapsedRealtime / scrollSlidingTextTabStrip.c0) + scrollSlidingTextTabStrip.T;
                    scrollSlidingTextTabStrip.T = f5;
                    scrollSlidingTextTabStrip.setAnimationIdicatorProgress(scrollSlidingTextTabStrip.O.getInterpolation(f5));
                    float f6 = scrollSlidingTextTabStrip.T;
                    if (f6 > 1.0f) {
                        scrollSlidingTextTabStrip.T = 1.0f;
                        f6 = 1.0f;
                    }
                    if (f6 < 1.0f) {
                        ol.d3(scrollSlidingTextTabStrip.e0);
                        return;
                    }
                    scrollSlidingTextTabStrip.I = false;
                    scrollSlidingTextTabStrip.setEnabled(true);
                    k0a k0aVar = scrollSlidingTextTabStrip.b;
                    if (k0aVar != null) {
                        k0aVar.a(1.0f);
                        return;
                    }
                    return;
                }
                return;
            case 27:
                d8a d8aVar = (d8a) this.b;
                String str3 = d8aVar.e2;
                if (str3 != null) {
                    d8aVar.V0(d8aVar.i2, str3, false);
                    return;
                }
                return;
            case 28:
                laa laaVar = (laa) this.b;
                laaVar.a();
                RectF rectF = laaVar.r;
                laaVar.invalidate(((int) rectF.left) - 5, ((int) rectF.top) - 5, ((int) rectF.right) + 5, ((int) rectF.bottom) + 5);
                ol.e3(laaVar.E, 1000L);
                return;
            default:
                qka qkaVar = (qka) this.b;
                dg0 dg0Var = qkaVar.b;
                if (dg0Var == null) {
                    dg0Var = new dg0(qkaVar, b);
                    qkaVar.b = dg0Var;
                }
                int i8 = qkaVar.c + 1;
                qkaVar.c = i8;
                dg0Var.b = i8;
                qkaVar.postDelayed(dg0Var, ViewConfiguration.getLongPressTimeout() - ViewConfiguration.getTapTimeout());
                return;
        }
    }
}
