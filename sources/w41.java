// default package

import android.graphics.SurfaceTexture;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.CancellationSignal;
import android.util.SparseBooleanArray;
import android.view.View;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class w41 implements je6, fz7, kt6, kpc, n99 {
    public final /* synthetic */ byte a;
    public boolean b;
    public Object c;

    public w41(boolean z, boolean z2, boolean z3) {
        this.a = (byte) 8;
        this.b = z || z2 || z3;
    }

    @Override // fz7
    public final void A2(Object obj) {
        this.b = true;
        SignInHubActivity signInHubActivity = (SignInHubActivity) ((rid) this.c).b;
        signInHubActivity.setResult(signInHubActivity.S, signInHubActivity.T);
        signInHubActivity.finish();
    }

    @Override // kt6
    public final boolean U() {
        return true;
    }

    @Override // n99
    public final void a(m99 m99Var, int i) {
        StringBuilder sb = (StringBuilder) this.c;
        if (this.b) {
            this.b = false;
        } else {
            sb.append(", ");
        }
        sb.append(i);
    }

    public final void b(int i) {
        a7f.p(!this.b);
        ((SparseBooleanArray) this.c).append(i, true);
    }

    public final void c(fo4 fo4Var) {
        for (int i = 0; i < fo4Var.a.size(); i++) {
            b(fo4Var.a(i));
        }
    }

    @Override // kt6
    public final MediaCodecInfo d(int i) {
        MediaCodecInfo[] mediaCodecInfoArr = (MediaCodecInfo[]) this.c;
        if (mediaCodecInfoArr == null) {
            mediaCodecInfoArr = new MediaCodecList(this.b ? 1 : 0).getCodecInfos();
            this.c = mediaCodecInfoArr;
        }
        return mediaCodecInfoArr[i];
    }

    public final void e(int... iArr) {
        for (int i : iArr) {
            b(i);
        }
    }

    @Override // je6
    public final void e2(int i, int i2) {
        ((fg9) this.c).n(i, i2, null);
    }

    public final fo4 f() {
        a7f.p(!this.b);
        this.b = true;
        return new fo4((SparseBooleanArray) this.c);
    }

    public final void g() {
        synchronized (this) {
            if (this.b) {
                return;
            }
            this.b = true;
            CancellationSignal cancellationSignal = (CancellationSignal) this.c;
            if (cancellationSignal != null) {
                try {
                    cancellationSignal.cancel();
                } catch (Throwable th) {
                    synchronized (this) {
                        notifyAll();
                        throw th;
                    }
                }
            }
            synchronized (this) {
                notifyAll();
            }
        }
    }

    public final boolean h() {
        return this.b;
    }

    @Override // kt6
    public final boolean i(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported(str);
    }

    public final boolean j(int i, CharSequence charSequence) {
        if (charSequence == null || i < 0 || charSequence.length() - i < 0) {
            fd8.h();
            return false;
        }
        if (((bm2) this.c) == null) {
            return h();
        }
        char c = 2;
        for (int i2 = 0; i2 < i && c == 2; i2++) {
            byte directionality = Character.getDirectionality(charSequence.charAt(i2));
            w41 w41Var = bvb.a;
            if (directionality != 0) {
                if (directionality != 1 && directionality != 2) {
                    switch (directionality) {
                        case 14:
                        case 15:
                            break;
                        case 16:
                        case 17:
                            break;
                        default:
                            c = 2;
                            break;
                    }
                }
                c = 0;
            }
            c = 1;
        }
        if (c == 0) {
            return true;
        }
        if (c != 1) {
            return h();
        }
        return false;
    }

    @Override // kt6
    public final boolean k(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureRequired(str);
    }

    @Override // kt6
    public final int l() {
        MediaCodecInfo[] mediaCodecInfoArr = (MediaCodecInfo[]) this.c;
        if (mediaCodecInfoArr == null) {
            mediaCodecInfoArr = new MediaCodecList(this.b ? 1 : 0).getCodecInfos();
            this.c = mediaCodecInfoArr;
        }
        return mediaCodecInfoArr.length;
    }

    @Override // je6
    public final void l1(int i, int i2) {
        this.b = true;
        ((fg9) this.c).q(i, i2);
    }

    public final void m() {
        this.b = false;
    }

    public final void n(char c) {
        il1 il1Var = (il1) this.c;
        il1Var.a(il1Var.c, 1);
        char[] cArr = il1Var.b;
        int i = il1Var.c;
        il1Var.c = i + 1;
        cArr[i] = c;
    }

    public final void o(String str) {
        int i;
        str.getClass();
        il1 il1Var = (il1) this.c;
        il1Var.a(il1Var.c, str.length() + 2);
        char[] cArr = il1Var.b;
        int i2 = il1Var.c;
        int i3 = i2 + 1;
        cArr[i2] = '\"';
        int length = str.length();
        str.getChars(0, length, cArr, i3);
        int i4 = length + i3;
        int i5 = i3;
        while (i5 < i4) {
            char c = cArr[i5];
            byte[] bArr = umb.b;
            if (c < bArr.length && bArr[c] != 0) {
                int length2 = str.length();
                for (int i6 = i5 - i3; i6 < length2; i6++) {
                    il1Var.a(i5, 2);
                    char charAt = str.charAt(i6);
                    byte[] bArr2 = umb.b;
                    if (charAt < bArr2.length) {
                        byte b = bArr2[charAt];
                        if (b == 0) {
                            i = i5 + 1;
                            il1Var.b[i5] = charAt;
                        } else {
                            if (b == 1) {
                                String str2 = umb.a[charAt];
                                str2.getClass();
                                il1Var.a(i5, str2.length());
                                str2.getChars(0, str2.length(), il1Var.b, i5);
                                int length3 = str2.length() + i5;
                                il1Var.c = length3;
                                i5 = length3;
                            } else {
                                char[] cArr2 = il1Var.b;
                                cArr2[i5] = '\\';
                                cArr2[i5 + 1] = (char) b;
                                i5 += 2;
                                il1Var.c = i5;
                            }
                        }
                    } else {
                        i = i5 + 1;
                        il1Var.b[i5] = charAt;
                    }
                    i5 = i;
                }
                il1Var.a(i5, 1);
                il1Var.b[i5] = '\"';
                il1Var.c = i5 + 1;
                return;
            }
            i5++;
        }
        cArr[i4] = '\"';
        il1Var.c = i4 + 1;
    }

    @Override // kpc
    public final void onError(mpc mpcVar, Exception exc) {
        View findViewWithTag;
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        if (photoViewer.G2 == mpcVar) {
            zf4.g(exc, true);
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = photoViewer.p0.b;
            if (actionBarPopupWindow$ActionBarPopupWindowLayout == null || (findViewWithTag = actionBarPopupWindow$ActionBarPopupWindowLayout.findViewWithTag(10)) == null || findViewWithTag.getVisibility() != 0) {
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, photoViewer.w2, photoViewer.E);
            String M0 = fi6.M0(R.string.AppName, "AppName");
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = fi6.M0(2131752537, null);
            alertDialog$Builder.j(fi6.M0(2131747459, "Open"), new u78((Object) this, (byte) 6));
            alertDialog$Builder.g(fi6.M0(2131752564, "Cancel"), null);
            photoViewer.b2(alertDialog$Builder);
        }
    }

    @Override // kpc
    public final void onRenderedFirstFrame() {
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        byte b = 1;
        if (!photoViewer.H3) {
            photoViewer.H3 = true;
            photoViewer.f0.invalidate();
        }
        if (!photoViewer.E2) {
            photoViewer.D0();
            photoViewer.q(false);
        }
        if (photoViewer.F2 != null) {
            mpc mpcVar = photoViewer.G2;
            if (mpcVar == null || !mpcVar.X) {
                bm.g3(new pk8(this, b), 64L);
            }
        }
    }

    @Override // kpc
    public final void onStateChanged(boolean z, int i) {
        mpc mpcVar;
        int i2;
        qoc qocVar;
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        mpc mpcVar2 = photoViewer.G2;
        if (mpcVar2 != null) {
            mpcVar2.s0(gp.w() || photoViewer.r);
        }
        if (this.b && (mpcVar = photoViewer.G2) != null && mpcVar.U() != -9223372036854775807L) {
            this.b = false;
            if (photoViewer.X6.isEmpty() && photoViewer.d7.isEmpty() && photoViewer.Z6.isEmpty() && !photoViewer.g7.isEmpty() && (i2 = photoViewer.P4) >= 0 && i2 < photoViewer.g7.size()) {
                Object obj = photoViewer.g7.get(photoViewer.P4);
                if (obj instanceof qu6) {
                    qu6 qu6Var = (qu6) obj;
                    if (qu6Var.b && (qocVar = qu6Var.s) != null) {
                        photoViewer.G2.o0((long) (qocVar.d * r2.U()));
                        zj8 zj8Var = photoViewer.Z7;
                        if (zj8Var != null) {
                            zj8Var.setProgress(qu6Var.s.d);
                        }
                    }
                }
            }
        }
        photoViewer.M2(i, z);
    }

    @Override // kpc
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // kpc
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        bm.f3(new pk8(this, (byte) 0));
    }

    @Override // kpc
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        if (photoViewer.z2 != null) {
            float f2 = i * f;
            int i4 = (int) f2;
            photoViewer.V = i4;
            float f3 = i2;
            photoViewer.W = (int) (f * f3);
            photoViewer.I0();
            rk8 rk8Var = photoViewer.z2;
            float f4 = i2 == 0 ? 1.0f : f2 / f3;
            byte b = 0;
            rk8Var.a(f4, 0);
            if (photoViewer.C2 instanceof moc) {
                ((moc) photoViewer.C2).setHDRInfo(photoViewer.G2.V(null));
                moc mocVar = (moc) photoViewer.C2;
                mocVar.d = i4;
                mocVar.e = i2;
                pj4 pj4Var = mocVar.b;
                if (pj4Var != null) {
                    pj4Var.postRunnable(new lj4(pj4Var, i4, i2, b));
                }
                if (photoViewer.d2 == 1) {
                    photoViewer.I1();
                }
            }
            photoViewer.I3 = true;
        }
    }

    @Override // je6
    public final void q0(int i, int i2) {
        this.b = true;
        ((fg9) this.c).p(i, i2);
    }

    public final void r(z3f z3fVar) {
        if (this.b) {
            ewd.h("BillingLogger", "Skipping logging since initialization failed.");
            return;
        }
        try {
            ((hfc) this.c).a(ya0.a(z3fVar), new gfc((byte) 0));
        } catch (Throwable unused) {
            ewd.h("BillingLogger", "logging failed.");
        }
    }

    public final String toString() {
        switch (this.a) {
            case 6:
                return ((rid) this.c).toString();
            default:
                return super.toString();
        }
    }

    @Override // je6
    public final void z(int i, int i2) {
        this.b = true;
        ((fg9) this.c).j(i, i2);
    }

    public /* synthetic */ w41(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
    }

    public /* synthetic */ w41(Object obj, byte b) {
        this.a = b;
        this.c = obj;
        this.b = true;
    }

    public final void p() {
    }

    public final void q() {
    }

    public w41() {
        this.a = (byte) 5;
        this.c = new SparseBooleanArray();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public w41(bm2 bm2Var, boolean z) {
        this((byte) 11, (Object) bm2Var, false);
        this.a = (byte) 11;
        this.b = z;
    }

    public w41(wp6 wp6Var, boolean z) {
        this.a = (byte) 7;
        this.c = wp6Var;
        this.b = z;
    }

    public w41(ejd ejdVar, rid ridVar) {
        this.a = (byte) 6;
        this.b = false;
        this.c = ridVar;
    }

    @Override // kpc
    public final void onSeekFinished(ok okVar) {
    }

    @Override // kpc
    public final void onSeekStarted(ok okVar) {
    }

    public /* synthetic */ w41(byte b) {
        this.a = b;
    }

    @Override // kpc
    public final void onRenderedFirstFrame(ok okVar) {
        long j = okVar.e;
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        if (j == photoViewer.e8) {
            photoViewer.d8 = j;
            photoViewer.e8 = -1L;
            photoViewer.n();
        }
        if (photoViewer.F2 != null) {
            mpc mpcVar = photoViewer.G2;
            if (mpcVar == null || !mpcVar.X) {
                bm.g3(new pk8(this, (byte) 2), 64L);
            }
        }
    }
}
