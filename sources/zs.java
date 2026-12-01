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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zs implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ zs(u74 u74Var, SurfaceTexture surfaceTexture, int i, int i2) {
        this.a = (byte) 8;
        this.d = u74Var;
        this.b = i;
        this.c = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b;
        okc okcVar;
        byte b2 = this.a;
        byte b3 = 2;
        int i = 0;
        int i2 = this.c;
        int i3 = this.b;
        Object obj = this.d;
        switch (b2) {
            case 0:
                yv0 yv0Var = (yv0) obj;
                while (i < i3 - i2) {
                    yv0Var.goBack();
                    i++;
                }
                break;
            case 1:
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", bgc.h(i3).e());
                bundle.putInt("message_id", i2);
                ((e) obj).presentFragment(new ov1(bundle));
                break;
            case 2:
                ((ScrollView) obj).scrollTo(0, Math.max(0, (gl.M(44.0f) * i3) - (i2 / 2)));
                break;
            case 3:
                qd2 qd2Var = (qd2) obj;
                if (i3 != 0) {
                    SharedPreferences sharedPreferences = fg7.s1(i2).X3;
                    sharedPreferences.edit().putInt("last_selected_mute_until_time", i3).putInt("last_selected_mute_until_time2", sharedPreferences.getInt("last_selected_mute_until_time", 0)).apply();
                }
                qd2Var.r(i3);
                break;
            case 4:
                jd2 jd2Var = (jd2) obj;
                if (i3 != 0) {
                    SharedPreferences sharedPreferences2 = fg7.s1(i2).X3;
                    sharedPreferences2.edit().putInt("last_selected_mute_until_time", i3).putInt("last_selected_mute_until_time2", sharedPreferences2.getInt("last_selected_mute_until_time", 0)).apply();
                }
                jd2Var.a(Integer.valueOf(i3));
                break;
            case 5:
                ((ConnectionsManager) obj).lambda$discardConnection$0(i3, i2);
                break;
            case 6:
                wm3 wm3Var = (wm3) obj;
                try {
                    SQLiteCursor queryFinalized = vi7.a0(i3).b.queryFinalized("SELECT did, date FROM search_recent WHERE 1", new Object[0]);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    gl6 gl6Var = new gl6();
                    while (queryFinalized.next()) {
                        long longValue = queryFinalized.longValue(0);
                        if (bh3.B(longValue)) {
                            if (i2 == 0 || i2 == 3) {
                                int i4 = (int) (4294967295L & longValue);
                                if (!arrayList3.contains(Integer.valueOf(i4))) {
                                    arrayList3.add(Integer.valueOf(i4));
                                    b = b3;
                                    xm3 xm3Var = new xm3();
                                    xm3Var.c = longValue;
                                    xm3Var.b = queryFinalized.intValue(1);
                                    arrayList4.add(xm3Var);
                                    gl6Var.k(xm3Var.c, xm3Var);
                                }
                            }
                            b = b3;
                        } else if (bh3.D(longValue)) {
                            if (i2 != b3 && !arrayList.contains(Long.valueOf(longValue))) {
                                arrayList.add(Long.valueOf(longValue));
                                b = b3;
                                xm3 xm3Var2 = new xm3();
                                xm3Var2.c = longValue;
                                xm3Var2.b = queryFinalized.intValue(1);
                                arrayList4.add(xm3Var2);
                                gl6Var.k(xm3Var2.c, xm3Var2);
                            }
                            b = b3;
                        } else {
                            long j = -longValue;
                            b = b3;
                            if (!arrayList2.contains(Long.valueOf(j))) {
                                arrayList2.add(Long.valueOf(j));
                                xm3 xm3Var22 = new xm3();
                                xm3Var22.c = longValue;
                                xm3Var22.b = queryFinalized.intValue(1);
                                arrayList4.add(xm3Var22);
                                gl6Var.k(xm3Var22.c, xm3Var22);
                            }
                        }
                        b3 = b;
                    }
                    queryFinalized.dispose();
                    ArrayList arrayList5 = new ArrayList();
                    if (!arrayList3.isEmpty()) {
                        ArrayList arrayList6 = new ArrayList();
                        vi7.a0(i3).V(TextUtils.join(",", arrayList3), arrayList6, arrayList);
                        for (int i5 = 0; i5 < arrayList6.size(); i5++) {
                            xm3 xm3Var3 = (xm3) gl6Var.f(bh3.E(((TLRPC.EncryptedChat) arrayList6.get(i5)).id));
                            if (xm3Var3 != null) {
                                xm3Var3.a = (TLObject) arrayList6.get(i5);
                            }
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        ArrayList arrayList7 = new ArrayList();
                        vi7.a0(i3).R(TextUtils.join(",", arrayList2), arrayList7);
                        for (int i6 = 0; i6 < arrayList7.size(); i6++) {
                            TLRPC.Chat chat = (TLRPC.Chat) arrayList7.get(i6);
                            long j2 = -chat.id;
                            if (chat.migrated_to != null) {
                                xm3 xm3Var4 = (xm3) gl6Var.f(j2);
                                gl6Var.l(j2);
                                if (xm3Var4 != null) {
                                    arrayList4.remove(xm3Var4);
                                }
                            } else {
                                xm3 xm3Var5 = (xm3) gl6Var.f(j2);
                                if (xm3Var5 != null) {
                                    xm3Var5.a = chat;
                                }
                            }
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        vi7.a0(i3).m0(arrayList, arrayList5, false);
                        while (i < arrayList5.size()) {
                            TLRPC.User user = (TLRPC.User) arrayList5.get(i);
                            xm3 xm3Var6 = (xm3) gl6Var.f(user.id);
                            if (xm3Var6 != null) {
                                xm3Var6.a = user;
                            }
                            i++;
                        }
                    }
                    Collections.sort(arrayList4, new i13((byte) 13));
                    gl.d3(new kw2(wm3Var, arrayList4, gl6Var, (byte) 8));
                    break;
                } catch (Exception e) {
                    ae4.g(e, true);
                    return;
                }
                break;
            case 7:
                z74 z74Var = (z74) obj;
                z74Var.m.e(24, new xl0(i3, i2, b3));
                z74Var.m1(2, 14, new qra(i3, i2));
                break;
            case 8:
                ((u74) obj).a.f1(i3, i2);
                break;
            case 9:
                kd6 kd6Var = (kd6) obj;
                if (kd6Var.d != i3 || kd6Var.e != i2) {
                    kd6Var.d = i3;
                    kd6Var.e = i2;
                    kd6Var.requestLayout();
                    ((ed6) kd6Var.a.b).n = 0L;
                    break;
                }
                break;
            case 10:
                MediaController mediaController = (MediaController) ((dd) obj).c;
                if (i3 == mediaController.l0 && i2 == 4 && (okcVar = mediaController.k0) != null) {
                    try {
                        okcVar.l0();
                        mediaController.k0 = null;
                        break;
                    } catch (Exception e2) {
                        ae4.g(e2, true);
                        return;
                    }
                }
                break;
            case 11:
                ((ov6) obj).Z[i3] = i2;
                break;
            case 12:
                w87 w87Var = (w87) ((eu) obj).g3;
                View b4 = w87Var.b();
                eu euVar = w87Var.f;
                if (b4 != null) {
                    int top = b4.getTop() + i3;
                    int top2 = b4.getTop() + i2;
                    int i7 = top2 - top;
                    int paddingTop = euVar.getPaddingTop();
                    int height = euVar.getHeight() - euVar.getPaddingBottom();
                    if (i7 <= height - paddingTop) {
                        top = (top + top2) / 2;
                        paddingTop = (paddingTop + height) / 2;
                    }
                    int i8 = top - paddingTop;
                    if (i8 < 0) {
                        euVar.scrollBy(0, i8);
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
                esb esbVar = (esb) obj;
                esbVar.J = null;
                esbVar.e = i3;
                esbVar.f = i2;
                esbVar.g();
                esbVar.requestLayout();
                break;
            case 17:
                VoIPGroupNotification.decline((Context) obj, i3, i2);
                break;
            default:
                ((VoIPService) obj).lambda$initiateActualEncryptedCall$83(i3, i2);
                break;
        }
    }

    public /* synthetic */ zs(int i, int i2, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = i2;
        this.d = obj;
    }

    public /* synthetic */ zs(Object obj, int i, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = i2;
    }
}
