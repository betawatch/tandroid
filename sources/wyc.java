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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class wyc extends k99 {
    public final Context c;
    public final /* synthetic */ WallpapersListActivity d;

    public wyc(WallpapersListActivity wallpapersListActivity, Context context) {
        this.d = wallpapersListActivity;
        this.c = context;
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        return na9Var.f == 0;
    }

    @Override // r99
    public final int b() {
        return this.d.a;
    }

    @Override // r99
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
    @Override // r99
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(na9 na9Var, int i) {
        int i2;
        long j;
        Object obj;
        TLRPC.WallPaper wallPaper;
        String str;
        vna vnaVar;
        TLRPC.WallPaperSettings wallPaperSettings;
        WallpapersListActivity wallpapersListActivity = this.d;
        ArrayList arrayList = wallpapersListActivity.b0;
        int i3 = na9Var.f;
        View view = na9Var.a;
        if (i3 == 0) {
            hnb hnbVar = (hnb) view;
            i2 = wallpapersListActivity.uploadImageRow;
            if (i == i2) {
                hnbVar.o(R.drawable.msg_photos, sc6.M0(2131745376, null), true);
                return;
            }
            if (i == wallpapersListActivity.b) {
                hnbVar.o(R.drawable.msg_palette, sc6.M0(2131745258, null), false);
                return;
            }
            if (i == wallpapersListActivity.e) {
                hnbVar.k(sc6.M0(2131745827, null), false);
                return;
            } else {
                if (i == wallpapersListActivity.h) {
                    hnbVar.o(R.drawable.msg_background, "Choose from gallery", false);
                    hnbVar.j(10);
                    return;
                }
                return;
            }
        }
        if (i3 != 2) {
            if (i3 == 3) {
                xnb xnbVar = (xnb) view;
                if (i == wallpapersListActivity.f) {
                    xnbVar.setText(sc6.M0(2131745824, null));
                    return;
                } else {
                    if (i == wallpapersListActivity.n) {
                        xnbVar.setText("Upload your own background for the channel.");
                        return;
                    }
                    return;
                }
            }
            return;
        }
        zxc zxcVar = (zxc) view;
        int i4 = i - wallpapersListActivity.c;
        byte b = wallpapersListActivity.O;
        int i5 = i4 * b;
        zxcVar.d(b, i5 == 0, i5 / b == wallpapersListActivity.d - 1);
        for (int i6 = 0; i6 < wallpapersListActivity.O; i6++) {
            int i7 = i5 + i6;
            Object obj2 = i7 < arrayList.size() ? arrayList.get(i7) : null;
            if (obj2 instanceof TLRPC.TL_wallPaper) {
                TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj2;
                jqb jqbVar = pqb.I.j0;
                obj = (wallpapersListActivity.P.equals(tL_wallPaper.slug) && (!wallpapersListActivity.P.equals(tL_wallPaper.slug) || (wallPaperSettings = tL_wallPaper.settings) == null || (wallpapersListActivity.Q == pqb.Y0(wallPaperSettings.background_color) && wallpapersListActivity.R == pqb.Y0(tL_wallPaper.settings.second_background_color) && wallpapersListActivity.S == pqb.Y0(tL_wallPaper.settings.third_background_color) && wallpapersListActivity.T == pqb.Y0(tL_wallPaper.settings.fourth_background_color) && (wallpapersListActivity.R == 0 || wallpapersListActivity.S != 0 || wallpapersListActivity.U == gl.r1(tL_wallPaper.settings.rotation, false) || !tL_wallPaper.pattern || Math.abs(pqb.S0(((float) tL_wallPaper.settings.intensity) / 100.0f) - wallpapersListActivity.V) <= 0.001f)))) ? tL_wallPaper : null;
                j = tL_wallPaper.id;
            } else {
                j = 0;
                if (obj2 instanceof uyc) {
                    uyc uycVar = (uyc) obj2;
                    if (!"d".equals(uycVar.a) || (str = wallpapersListActivity.P) == null || !str.equals(uycVar.a)) {
                        if (uycVar.b == wallpapersListActivity.Q) {
                            int i8 = uycVar.c;
                            int i9 = wallpapersListActivity.R;
                            if (i8 == i9) {
                                if (uycVar.d == wallpapersListActivity.S) {
                                    if (uycVar.e == wallpapersListActivity.T) {
                                        if (i9 != 0) {
                                        }
                                        if ("c".equals(wallpapersListActivity.P)) {
                                        }
                                        if (!"c".equals(wallpapersListActivity.P)) {
                                            if (TextUtils.equals(wallpapersListActivity.P, uycVar.a)) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        obj = null;
                        wallPaper = uycVar.k;
                        if (wallPaper != null) {
                            j = wallPaper.id;
                        }
                    }
                    obj = obj2;
                    wallPaper = uycVar.k;
                    if (wallPaper != null) {
                    }
                } else {
                    obj = ((obj2 instanceof vyc) && wallpapersListActivity.P.equals(((vyc) obj2).a)) ? obj2 : null;
                }
            }
            zxcVar.e(obj2, wallpapersListActivity.r ? 1 : 0, i6, obj);
            vnaVar = ((e) wallpapersListActivity).simpleActionBar;
            if (vnaVar.z()) {
                zxcVar.c(i6, wallpapersListActivity.f0.indexOfKey(j) >= 0, !wallpapersListActivity.g0);
            } else {
                zxcVar.c(i6, false, !wallpapersListActivity.g0);
            }
        }
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        View hnbVar;
        Context context = this.c;
        if (i == 0) {
            hnbVar = new hnb(context);
        } else if (i != 3) {
            hnbVar = new q22(this, context, (byte) 1);
            hnbVar.setTag(-33024);
        } else {
            hnbVar = new xnb(context);
        }
        return new v89(hnbVar);
    }
}
