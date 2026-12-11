// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ScrollView;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.voip.VoIPGroupNotification;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.webrtc.SurfaceTextureHelper;
import org.webrtc.SurfaceViewRenderer;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class zt implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ zt(v84 v84Var, SurfaceTexture surfaceTexture, int i, int i2) {
        this.a = (byte) 8;
        this.d = v84Var;
        this.b = i;
        this.c = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b;
        tnc tncVar;
        byte b2 = this.a;
        byte b3 = 2;
        int i = 0;
        int i2 = this.c;
        int i3 = this.b;
        Object obj = this.d;
        switch (b2) {
            case 0:
                uw0 uw0Var = (uw0) obj;
                while (i < i3 - i2) {
                    uw0Var.goBack();
                    i++;
                }
                break;
            case 1:
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", djc.h(i3).e());
                bundle.putInt("message_id", i2);
                ((e) obj).presentFragment(new hw1(bundle));
                break;
            case 2:
                ((ScrollView) obj).scrollTo(0, Math.max(0, (am.M(44.0f) * i3) - (i2 / 2)));
                break;
            case 3:
                le2 le2Var = (le2) obj;
                if (i3 != 0) {
                    SharedPreferences sharedPreferences = li7.s1(i2).Z3;
                    sharedPreferences.edit().putInt("last_selected_mute_until_time", i3).putInt("last_selected_mute_until_time2", sharedPreferences.getInt("last_selected_mute_until_time", 0)).apply();
                }
                le2Var.s(i3);
                break;
            case 4:
                ee2 ee2Var = (ee2) obj;
                if (i3 != 0) {
                    SharedPreferences sharedPreferences2 = li7.s1(i2).Z3;
                    sharedPreferences2.edit().putInt("last_selected_mute_until_time", i3).putInt("last_selected_mute_until_time2", sharedPreferences2.getInt("last_selected_mute_until_time", 0)).apply();
                }
                ee2Var.a(Integer.valueOf(i3));
                break;
            case 5:
                ((ConnectionsManager) obj).lambda$discardConnection$0(i3, i2);
                break;
            case 6:
                wn3 wn3Var = (wn3) obj;
                try {
                    SQLiteCursor queryFinalized = zk7.a0(i3).b.queryFinalized("SELECT did, date FROM search_recent WHERE 1", new Object[0]);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    vn6 vn6Var = new vn6();
                    while (queryFinalized.next()) {
                        long longValue = queryFinalized.longValue(0);
                        if (fi3.B(longValue)) {
                            if (i2 == 0 || i2 == 3) {
                                int i4 = (int) (4294967295L & longValue);
                                if (!arrayList3.contains(Integer.valueOf(i4))) {
                                    arrayList3.add(Integer.valueOf(i4));
                                    b = b3;
                                    xn3 xn3Var = new xn3();
                                    xn3Var.c = longValue;
                                    xn3Var.b = queryFinalized.intValue(1);
                                    arrayList4.add(xn3Var);
                                    vn6Var.k(xn3Var.c, xn3Var);
                                }
                            }
                            b = b3;
                        } else if (fi3.D(longValue)) {
                            if (i2 != b3 && !arrayList.contains(Long.valueOf(longValue))) {
                                arrayList.add(Long.valueOf(longValue));
                                b = b3;
                                xn3 xn3Var2 = new xn3();
                                xn3Var2.c = longValue;
                                xn3Var2.b = queryFinalized.intValue(1);
                                arrayList4.add(xn3Var2);
                                vn6Var.k(xn3Var2.c, xn3Var2);
                            }
                            b = b3;
                        } else {
                            long j = -longValue;
                            b = b3;
                            if (!arrayList2.contains(Long.valueOf(j))) {
                                arrayList2.add(Long.valueOf(j));
                                xn3 xn3Var22 = new xn3();
                                xn3Var22.c = longValue;
                                xn3Var22.b = queryFinalized.intValue(1);
                                arrayList4.add(xn3Var22);
                                vn6Var.k(xn3Var22.c, xn3Var22);
                            }
                        }
                        b3 = b;
                    }
                    queryFinalized.dispose();
                    ArrayList arrayList5 = new ArrayList();
                    if (!arrayList3.isEmpty()) {
                        ArrayList arrayList6 = new ArrayList();
                        zk7.a0(i3).V(TextUtils.join(",", arrayList3), arrayList6, arrayList);
                        for (int i5 = 0; i5 < arrayList6.size(); i5++) {
                            xn3 xn3Var3 = (xn3) vn6Var.f(fi3.E(((TLRPC.EncryptedChat) arrayList6.get(i5)).id));
                            if (xn3Var3 != null) {
                                xn3Var3.a = (TLObject) arrayList6.get(i5);
                            }
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        ArrayList arrayList7 = new ArrayList();
                        zk7.a0(i3).R(TextUtils.join(",", arrayList2), arrayList7);
                        for (int i6 = 0; i6 < arrayList7.size(); i6++) {
                            TLRPC.Chat chat = (TLRPC.Chat) arrayList7.get(i6);
                            long j2 = -chat.id;
                            if (chat.migrated_to != null) {
                                xn3 xn3Var4 = (xn3) vn6Var.f(j2);
                                vn6Var.l(j2);
                                if (xn3Var4 != null) {
                                    arrayList4.remove(xn3Var4);
                                }
                            } else {
                                xn3 xn3Var5 = (xn3) vn6Var.f(j2);
                                if (xn3Var5 != null) {
                                    xn3Var5.a = chat;
                                }
                            }
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        zk7.a0(i3).m0(arrayList, arrayList5, false);
                        while (i < arrayList5.size()) {
                            TLRPC.User user = (TLRPC.User) arrayList5.get(i);
                            xn3 xn3Var6 = (xn3) vn6Var.f(user.id);
                            if (xn3Var6 != null) {
                                xn3Var6.a = user;
                            }
                            i++;
                        }
                    }
                    Collections.sort(arrayList4, new j23((byte) 13));
                    am.f3(new d13(wn3Var, arrayList4, vn6Var, (byte) 7));
                    break;
                } catch (Exception e) {
                    lf4.g(e, true);
                    return;
                }
                break;
            case 7:
                a94 a94Var = (a94) obj;
                a94Var.m.e(24, new vm0(i3, i2, b3));
                a94Var.m1(2, 14, new xua(i3, i2));
                break;
            case 8:
                ((v84) obj).a.f1(i3, i2);
                break;
            case 9:
                yf6 yf6Var = (yf6) obj;
                if (yf6Var.d != i3 || yf6Var.e != i2) {
                    yf6Var.d = i3;
                    yf6Var.e = i2;
                    yf6Var.requestLayout();
                    ((sf6) yf6Var.a.b).n = 0L;
                    break;
                }
                break;
            case 10:
                MediaController mediaController = (MediaController) ((pd) obj).c;
                if (i3 == mediaController.l0 && i2 == 4 && (tncVar = mediaController.k0) != null) {
                    try {
                        tncVar.l0();
                        mediaController.k0 = null;
                        break;
                    } catch (Exception e2) {
                        lf4.g(e2, true);
                        return;
                    }
                }
                break;
            case 11:
                ((rx6) obj).Z[i3] = i2;
                break;
            case 12:
                ya7 ya7Var = (ya7) ((bv) obj).h3;
                View b4 = ya7Var.b();
                bv bvVar = ya7Var.f;
                if (b4 != null) {
                    int top = b4.getTop() + i3;
                    int top2 = b4.getTop() + i2;
                    int i7 = top2 - top;
                    int paddingTop = bvVar.getPaddingTop();
                    int height = bvVar.getHeight() - bvVar.getPaddingBottom();
                    if (i7 <= height - paddingTop) {
                        top = (top + top2) / 2;
                        paddingTop = (paddingTop + height) / 2;
                    }
                    int i8 = top - paddingTop;
                    if (i8 < 0) {
                        bvVar.scrollBy(0, i8);
                        break;
                    }
                }
                break;
            case 13:
                PushListenerController.lambda$sendRegistrationToServer$0(i3, i2, (String) obj);
                break;
            case 14:
                ((SurfaceTextureHelper) obj).lambda$setTextureSize$2(i3, i2);
                break;
            case 15:
                ((SurfaceViewRenderer) obj).lambda$onFrameResolutionChanged$0(i3, i2);
                break;
            case 16:
                lvb lvbVar = (lvb) obj;
                lvbVar.J = null;
                lvbVar.e = i3;
                lvbVar.f = i2;
                lvbVar.g();
                lvbVar.requestLayout();
                break;
            case 17:
                VoIPGroupNotification.decline((Context) obj, i3, i2);
                break;
            default:
                ((VoIPService) obj).lambda$initiateActualEncryptedCall$83(i3, i2);
                break;
        }
    }

    public /* synthetic */ zt(int i, int i2, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = i2;
        this.d = obj;
    }

    public /* synthetic */ zt(Object obj, int i, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = i2;
    }
}
