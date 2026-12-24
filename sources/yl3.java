// default package

import android.app.Activity;
import android.graphics.Typeface;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_photos_uploadProfilePhoto;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class yl3 implements uu5 {
    public final /* synthetic */ om3 a;

    public yl3(om3 om3Var) {
        this.a = om3Var;
    }

    @Override // uu5
    public final void I(float f) {
        b41 b41Var = this.a.k4;
        if (b41Var != null) {
            ((s31) b41Var.e).setProgress(f * 0.9f);
        }
    }

    @Override // uu5
    public final void O(boolean z, boolean z2) {
        k0c k0cVar;
        k0c k0cVar2;
        om3 om3Var = this.a;
        b41 b41Var = om3Var.k4;
        if (b41Var != null) {
            b41Var.b();
            om3Var.k4 = null;
        }
        Activity parentActivity = om3Var.getParentActivity();
        k0cVar = ((e) om3Var).resourceProvider;
        s31 s31Var = new s31(parentActivity, k0cVar);
        r31 r31Var = new r31(s31Var, parentActivity);
        s31Var.b = r31Var;
        r31Var.setWillNotDraw(false);
        s31Var.addView(r31Var, n6f.i(32.0f, 32.0f, 8388627, 12.0f, 8.0f, 12.0f, 8.0f));
        mf0 mf0Var = new mf0(parentActivity);
        s31Var.c = mf0Var;
        mf0Var.setRoundRadius(bm.M(14.0f));
        r31Var.addView(mf0Var, n6f.e(28, 28, 17));
        jo joVar = new jo(parentActivity, false, false, false);
        s31Var.d = joVar;
        joVar.setTypeface(Typeface.SANS_SERIF);
        joVar.setTextSize(bm.M(15.0f));
        joVar.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        s31Var.addView(joVar, n6f.i(-2.0f, 18.0f, 8388627, 56.0f, 0.0f, 8.0f, 0.0f));
        s31Var.setTextColor(s31Var.getThemedColor(p0c.qj));
        s31Var.setBackground(s31Var.getThemedColor(p0c.oj));
        if (z) {
            mf0Var.setImageBitmap(om3Var.h4.r);
        } else {
            mf0Var.setImageBitmap(PhotoViewer.s0().B4.m());
        }
        Activity parentActivity2 = om3Var.getParentActivity();
        k0cVar2 = ((e) om3Var).resourceProvider;
        z31 z31Var = new z31(k0cVar2, parentActivity2, true);
        z31Var.e(wi6.M0(2131743037, null));
        z31Var.b = new uf3(this, (byte) 8);
        s31Var.setButton(z31Var);
        s31Var.getButton().setVisibility(8);
        joVar.c(wi6.M0(z2 ? 2131742166 : 2131742168, null), true, true);
        b41 b = j41.b0(om3Var).b(s31Var, -1);
        om3Var.k4 = b;
        b.s = false;
        b.i(false);
        b41 b41Var2 = om3Var.k4;
        b41Var2.t = true;
        b41Var2.j();
    }

    @Override // uu5
    public final void U(final TLRPC.InputFile inputFile, final TLRPC.InputFile inputFile2, final double d, final String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, final boolean z, final TLRPC.VideoSize videoSize) {
        bm.g3(new Runnable() { // from class: xl3
            @Override // java.lang.Runnable
            public final void run() {
                a aVar;
                yl3 yl3Var = yl3.this;
                om3 om3Var = yl3Var.a;
                TLRPC.InputFile inputFile3 = inputFile;
                TLRPC.InputFile inputFile4 = inputFile2;
                TLRPC.VideoSize videoSize2 = videoSize;
                if (inputFile3 == null && inputFile4 == null && videoSize2 == null) {
                    om3Var.i4 = photoSize2.location;
                    om3Var.j4 = photoSize.location;
                } else {
                    if (om3Var.i4 == null) {
                        return;
                    }
                    TLMethod_photos_uploadProfilePhoto tLMethod_photos_uploadProfilePhoto = new TLMethod_photos_uploadProfilePhoto();
                    if (inputFile3 != null) {
                        tLMethod_photos_uploadProfilePhoto.file = inputFile3;
                        tLMethod_photos_uploadProfilePhoto.flags |= 1;
                    }
                    if (inputFile4 != null) {
                        tLMethod_photos_uploadProfilePhoto.video = inputFile4;
                        int i = tLMethod_photos_uploadProfilePhoto.flags;
                        tLMethod_photos_uploadProfilePhoto.video_start_ts = d;
                        tLMethod_photos_uploadProfilePhoto.flags = i | 6;
                    }
                    if (videoSize2 != null) {
                        tLMethod_photos_uploadProfilePhoto.video_emoji_markup = videoSize2;
                        tLMethod_photos_uploadProfilePhoto.flags |= 16;
                    }
                    om3Var.getConnectionsManager().sendRequest(tLMethod_photos_uploadProfilePhoto, new fk1(yl3Var, str, z, (byte) 2));
                }
                aVar = ((e) om3Var).actionBar;
                aVar.w().requestLayout();
            }
        });
    }

    @Override // uu5
    public final boolean d() {
        return true;
    }

    @Override // uu5
    public final rn8 getCloseIntoObject() {
        om3 om3Var = this.a;
        b41 b41Var = om3Var.k4;
        if (b41Var == null) {
            return null;
        }
        s31 s31Var = (s31) b41Var.e;
        rn8 rn8Var = new rn8();
        int[] iArr = new int[2];
        mf0 mf0Var = s31Var.c;
        mf0 mf0Var2 = s31Var.c;
        mf0Var.getLocationInWindow(iArr);
        rn8Var.b = iArr[0];
        rn8Var.c = iArr[1];
        rn8Var.d = om3Var.fragmentView;
        ImageReceiver imageReceiver = mf0Var2.getImageReceiver();
        rn8Var.a = imageReceiver;
        rn8Var.e = imageReceiver.o();
        rn8Var.i = 0;
        rn8Var.h = rn8Var.a.X0;
        rn8Var.k = mf0Var2.getScaleX();
        return rn8Var;
    }

    @Override // uu5
    public final String getInitialSearchString() {
        return null;
    }

    @Override // uu5
    public final boolean x() {
        return true;
    }

    @Override // uu5
    public final void T() {
    }
}
