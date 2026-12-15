// default package

import android.app.Activity;
import android.graphics.Typeface;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class yl3 implements fu5 {
    public final /* synthetic */ nm3 a;

    public yl3(nm3 nm3Var) {
        this.a = nm3Var;
    }

    @Override // fu5
    public final void J(float f) {
        e41 e41Var = this.a.k4;
        if (e41Var != null) {
            ((v31) e41Var.e).setProgress(f * 0.9f);
        }
    }

    @Override // fu5
    public final void P(boolean z, boolean z2) {
        rxb rxbVar;
        rxb rxbVar2;
        nm3 nm3Var = this.a;
        e41 e41Var = nm3Var.k4;
        if (e41Var != null) {
            e41Var.b();
            nm3Var.k4 = null;
        }
        Activity parentActivity = nm3Var.getParentActivity();
        rxbVar = ((e) nm3Var).resourceProvider;
        v31 v31Var = new v31(parentActivity, rxbVar);
        u31 u31Var = new u31(v31Var, parentActivity);
        v31Var.b = u31Var;
        u31Var.setWillNotDraw(false);
        v31Var.addView(u31Var, x2f.i(32.0f, 32.0f, 8388627, 12.0f, 8.0f, 12.0f, 8.0f));
        mf0 mf0Var = new mf0(parentActivity);
        v31Var.c = mf0Var;
        mf0Var.setRoundRadius(bm.M(14.0f));
        u31Var.addView(mf0Var, x2f.e(28, 28, 17));
        jo joVar = new jo(parentActivity, false, false, false);
        v31Var.d = joVar;
        joVar.setTypeface(Typeface.SANS_SERIF);
        joVar.setTextSize(bm.M(15.0f));
        joVar.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        v31Var.addView(joVar, x2f.i(-2.0f, 18.0f, 8388627, 56.0f, 0.0f, 8.0f, 0.0f));
        v31Var.setTextColor(v31Var.getThemedColor(vxb.qj));
        v31Var.setBackground(v31Var.getThemedColor(vxb.oj));
        if (z) {
            mf0Var.setImageBitmap(nm3Var.h4.r);
        } else {
            mf0Var.setImageBitmap(PhotoViewer.r0().B4.n());
        }
        Activity parentActivity2 = nm3Var.getParentActivity();
        rxbVar2 = ((e) nm3Var).resourceProvider;
        c41 c41Var = new c41(rxbVar2, parentActivity2, true);
        c41Var.e(fi6.M0(2131743118, null));
        c41Var.b = new xf3(this, (byte) 8);
        v31Var.setButton(c41Var);
        v31Var.getButton().setVisibility(8);
        joVar.c(fi6.M0(z2 ? 2131742249 : 2131742251, null), true, true);
        e41 b = m41.b0(nm3Var).b(v31Var, -1);
        nm3Var.k4 = b;
        b.s = false;
        b.i(false);
        e41 e41Var2 = nm3Var.k4;
        e41Var2.t = true;
        e41Var2.j();
    }

    @Override // fu5
    public final void V(final TLRPC.InputFile inputFile, final TLRPC.InputFile inputFile2, final double d, final String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, final boolean z, final TLRPC.VideoSize videoSize) {
        bm.f3(new Runnable() { // from class: xl3
            @Override // java.lang.Runnable
            public final void run() {
                a aVar;
                yl3 yl3Var = yl3.this;
                nm3 nm3Var = yl3Var.a;
                TLRPC.InputFile inputFile3 = inputFile;
                TLRPC.InputFile inputFile4 = inputFile2;
                TLRPC.VideoSize videoSize2 = videoSize;
                if (inputFile3 == null && inputFile4 == null && videoSize2 == null) {
                    nm3Var.i4 = photoSize2.location;
                    nm3Var.j4 = photoSize.location;
                } else {
                    if (nm3Var.i4 == null) {
                        return;
                    }
                    TLRPC.TL_photos_uploadProfilePhoto tL_photos_uploadProfilePhoto = new TLRPC.TL_photos_uploadProfilePhoto();
                    if (inputFile3 != null) {
                        tL_photos_uploadProfilePhoto.file = inputFile3;
                        tL_photos_uploadProfilePhoto.flags |= 1;
                    }
                    if (inputFile4 != null) {
                        tL_photos_uploadProfilePhoto.video = inputFile4;
                        int i = tL_photos_uploadProfilePhoto.flags;
                        tL_photos_uploadProfilePhoto.video_start_ts = d;
                        tL_photos_uploadProfilePhoto.flags = i | 6;
                    }
                    if (videoSize2 != null) {
                        tL_photos_uploadProfilePhoto.video_emoji_markup = videoSize2;
                        tL_photos_uploadProfilePhoto.flags |= 16;
                    }
                    nm3Var.getConnectionsManager().sendRequest(tL_photos_uploadProfilePhoto, new ik1(yl3Var, str, z, (byte) 2));
                }
                aVar = ((e) nm3Var).actionBar;
                aVar.x().requestLayout();
            }
        });
    }

    @Override // fu5
    public final boolean e() {
        return true;
    }

    @Override // fu5
    public final vl8 getCloseIntoObject() {
        nm3 nm3Var = this.a;
        e41 e41Var = nm3Var.k4;
        if (e41Var == null) {
            return null;
        }
        v31 v31Var = (v31) e41Var.e;
        vl8 vl8Var = new vl8();
        int[] iArr = new int[2];
        mf0 mf0Var = v31Var.c;
        mf0 mf0Var2 = v31Var.c;
        mf0Var.getLocationInWindow(iArr);
        vl8Var.b = iArr[0];
        vl8Var.c = iArr[1];
        vl8Var.d = nm3Var.fragmentView;
        ImageReceiver imageReceiver = mf0Var2.getImageReceiver();
        vl8Var.a = imageReceiver;
        vl8Var.e = imageReceiver.p();
        vl8Var.i = 0;
        vl8Var.h = vl8Var.a.X0;
        vl8Var.k = mf0Var2.getScaleX();
        return vl8Var;
    }

    @Override // fu5
    public final String getInitialSearchString() {
        return null;
    }

    @Override // fu5
    public final boolean y() {
        return true;
    }

    @Override // fu5
    public final void U() {
    }
}
