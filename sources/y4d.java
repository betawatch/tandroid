// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class y4d extends xe9 {
    public final Context c;
    public final /* synthetic */ WallpapersListActivity d;

    public y4d(WallpapersListActivity wallpapersListActivity, Context context) {
        this.d = wallpapersListActivity;
        this.c = context;
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        return zf9Var.f == 0;
    }

    @Override // df9
    public final int b() {
        return this.d.a;
    }

    @Override // df9
    public final int d(int i) {
        int i2;
        WallpapersListActivity wallpapersListActivity = this.d;
        i2 = wallpapersListActivity.uploadImageRow;
        if (i == i2 || i == wallpapersListActivity.h || i == wallpapersListActivity.b || i == wallpapersListActivity.e) {
            return 0;
        }
        return (i == wallpapersListActivity.f || i == wallpapersListActivity.n) ? 3 : 2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x014c, code lost:
    
        if (((int) (r6.h * 100.0f)) == ((int) (r13.V * 100.0f))) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0122, code lost:
    
        if (r6.f == r13.U) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0130, code lost:
    
        if (r6.a == null) goto L83;
     */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0155  */
    @Override // df9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(zf9 zf9Var, int i) {
        int i2;
        long j;
        Object obj;
        TLRPC.WallPaper wallPaper;
        String str;
        qta qtaVar;
        TLRPC.WallPaperSettings wallPaperSettings;
        WallpapersListActivity wallpapersListActivity = this.d;
        ArrayList arrayList = wallpapersListActivity.b0;
        int i3 = zf9Var.f;
        View view = zf9Var.a;
        if (i3 == 0) {
            btb btbVar = (btb) view;
            i2 = wallpapersListActivity.uploadImageRow;
            if (i == i2) {
                btbVar.o(R.drawable.msg_photos, jh6.M0(2131745306, null), true);
                return;
            }
            if (i == wallpapersListActivity.b) {
                btbVar.o(R.drawable.msg_palette, jh6.M0(2131745188, null), false);
                return;
            }
            if (i == wallpapersListActivity.e) {
                btbVar.k(jh6.M0(2131745763, null), false);
                return;
            } else {
                if (i == wallpapersListActivity.h) {
                    btbVar.o(R.drawable.msg_background, "Choose from gallery", false);
                    btbVar.j(10);
                    return;
                }
                return;
            }
        }
        if (i3 != 2) {
            if (i3 == 3) {
                rtb rtbVar = (rtb) view;
                if (i == wallpapersListActivity.f) {
                    rtbVar.setText(jh6.M0(2131745760, null));
                    return;
                } else {
                    if (i == wallpapersListActivity.n) {
                        rtbVar.setText("Upload your own background for the channel.");
                        return;
                    }
                    return;
                }
            }
            return;
        }
        y3d y3dVar = (y3d) view;
        int i4 = i - wallpapersListActivity.c;
        byte b = wallpapersListActivity.O;
        int i5 = i4 * b;
        y3dVar.d(b, i5 == 0, i5 / b == wallpapersListActivity.d - 1);
        for (int i6 = 0; i6 < wallpapersListActivity.O; i6++) {
            int i7 = i5 + i6;
            Object obj2 = i7 < arrayList.size() ? arrayList.get(i7) : null;
            if (obj2 instanceof TLRPC.TL_wallPaper) {
                TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj2;
                dwb dwbVar = jwb.I.j0;
                obj = (wallpapersListActivity.P.equals(tL_wallPaper.slug) && (!wallpapersListActivity.P.equals(tL_wallPaper.slug) || (wallPaperSettings = tL_wallPaper.settings) == null || (wallpapersListActivity.Q == jwb.Z0(wallPaperSettings.background_color) && wallpapersListActivity.R == jwb.Z0(tL_wallPaper.settings.second_background_color) && wallpapersListActivity.S == jwb.Z0(tL_wallPaper.settings.third_background_color) && wallpapersListActivity.T == jwb.Z0(tL_wallPaper.settings.fourth_background_color) && (wallpapersListActivity.R == 0 || wallpapersListActivity.S != 0 || wallpapersListActivity.U == am.t1(tL_wallPaper.settings.rotation, false) || !tL_wallPaper.pattern || Math.abs(jwb.T0(((float) tL_wallPaper.settings.intensity) / 100.0f) - wallpapersListActivity.V) <= 0.001f)))) ? tL_wallPaper : null;
                j = tL_wallPaper.id;
            } else {
                j = 0;
                if (obj2 instanceof w4d) {
                    w4d w4dVar = (w4d) obj2;
                    if (!"d".equals(w4dVar.a) || (str = wallpapersListActivity.P) == null || !str.equals(w4dVar.a)) {
                        if (w4dVar.b == wallpapersListActivity.Q) {
                            int i8 = w4dVar.c;
                            int i9 = wallpapersListActivity.R;
                            if (i8 == i9) {
                                if (w4dVar.d == wallpapersListActivity.S) {
                                    if (w4dVar.e == wallpapersListActivity.T) {
                                        if (i9 != 0) {
                                        }
                                        if ("c".equals(wallpapersListActivity.P)) {
                                        }
                                        if (!"c".equals(wallpapersListActivity.P)) {
                                            if (TextUtils.equals(wallpapersListActivity.P, w4dVar.a)) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        obj = null;
                        wallPaper = w4dVar.k;
                        if (wallPaper != null) {
                            j = wallPaper.id;
                        }
                    }
                    obj = obj2;
                    wallPaper = w4dVar.k;
                    if (wallPaper != null) {
                    }
                } else {
                    obj = ((obj2 instanceof x4d) && wallpapersListActivity.P.equals(((x4d) obj2).a)) ? obj2 : null;
                }
            }
            y3dVar.e(obj2, wallpapersListActivity.r ? 1 : 0, i6, obj);
            qtaVar = ((e) wallpapersListActivity).simpleActionBar;
            if (qtaVar.M()) {
                y3dVar.c(i6, wallpapersListActivity.f0.indexOfKey(j) >= 0, !wallpapersListActivity.g0);
            } else {
                y3dVar.c(i6, false, !wallpapersListActivity.g0);
            }
        }
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        View btbVar;
        Context context = this.c;
        if (i == 0) {
            btbVar = new btb(context);
        } else if (i != 3) {
            btbVar = new y32(this, context, (byte) 1);
            btbVar.setTag(-33024);
        } else {
            btbVar = new rtb(context);
        }
        return new ie9(btbVar);
    }
}
