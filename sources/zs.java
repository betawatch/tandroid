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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zs implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ zs(t74 t74Var, SurfaceTexture surfaceTexture, int i, int i2) {
        this.a = (byte) 8;
        this.d = t74Var;
        this.b = i;
        this.c = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b;
        rkc rkcVar;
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
                bundle.putLong("user_id", dgc.h(i3).e());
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
                qd2Var.s(i3);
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
                vm3 vm3Var = (vm3) obj;
                try {
                    SQLiteCursor queryFinalized = vi7.a0(i3).b.queryFinalized("SELECT did, date FROM search_recent WHERE 1", new Object[0]);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    fl6 fl6Var = new fl6();
                    while (queryFinalized.next()) {
                        long longValue = queryFinalized.longValue(0);
                        if (bh3.B(longValue)) {
                            if (i2 == 0 || i2 == 3) {
                                int i4 = (int) (4294967295L & longValue);
                                if (!arrayList3.contains(Integer.valueOf(i4))) {
                                    arrayList3.add(Integer.valueOf(i4));
                                    b = b3;
                                    wm3 wm3Var = new wm3();
                                    wm3Var.c = longValue;
                                    wm3Var.b = queryFinalized.intValue(1);
                                    arrayList4.add(wm3Var);
                                    fl6Var.k(wm3Var.c, wm3Var);
                                }
                            }
                            b = b3;
                        } else if (bh3.D(longValue)) {
                            if (i2 != b3 && !arrayList.contains(Long.valueOf(longValue))) {
                                arrayList.add(Long.valueOf(longValue));
                                b = b3;
                                wm3 wm3Var2 = new wm3();
                                wm3Var2.c = longValue;
                                wm3Var2.b = queryFinalized.intValue(1);
                                arrayList4.add(wm3Var2);
                                fl6Var.k(wm3Var2.c, wm3Var2);
                            }
                            b = b3;
                        } else {
                            long j = -longValue;
                            b = b3;
                            if (!arrayList2.contains(Long.valueOf(j))) {
                                arrayList2.add(Long.valueOf(j));
                                wm3 wm3Var22 = new wm3();
                                wm3Var22.c = longValue;
                                wm3Var22.b = queryFinalized.intValue(1);
                                arrayList4.add(wm3Var22);
                                fl6Var.k(wm3Var22.c, wm3Var22);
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
                            wm3 wm3Var3 = (wm3) fl6Var.f(bh3.E(((TLRPC.EncryptedChat) arrayList6.get(i5)).id));
                            if (wm3Var3 != null) {
                                wm3Var3.a = (TLObject) arrayList6.get(i5);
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
                                wm3 wm3Var4 = (wm3) fl6Var.f(j2);
                                fl6Var.l(j2);
                                if (wm3Var4 != null) {
                                    arrayList4.remove(wm3Var4);
                                }
                            } else {
                                wm3 wm3Var5 = (wm3) fl6Var.f(j2);
                                if (wm3Var5 != null) {
                                    wm3Var5.a = chat;
                                }
                            }
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        vi7.a0(i3).m0(arrayList, arrayList5, false);
                        while (i < arrayList5.size()) {
                            TLRPC.User user = (TLRPC.User) arrayList5.get(i);
                            wm3 wm3Var6 = (wm3) fl6Var.f(user.id);
                            if (wm3Var6 != null) {
                                wm3Var6.a = user;
                            }
                            i++;
                        }
                    }
                    Collections.sort(arrayList4, new i13((byte) 13));
                    gl.d3(new kw2(vm3Var, arrayList4, fl6Var, (byte) 8));
                    break;
                } catch (Exception e) {
                    zd4.g(e, true);
                    return;
                }
                break;
            case 7:
                y74 y74Var = (y74) obj;
                y74Var.m.e(24, new xl0(i3, i2, b3));
                y74Var.m1(2, 14, new rra(i3, i2));
                break;
            case 8:
                ((t74) obj).a.f1(i3, i2);
                break;
            case 9:
                jd6 jd6Var = (jd6) obj;
                if (jd6Var.d != i3 || jd6Var.e != i2) {
                    jd6Var.d = i3;
                    jd6Var.e = i2;
                    jd6Var.requestLayout();
                    ((dd6) jd6Var.a.b).n = 0L;
                    break;
                }
                break;
            case 10:
                MediaController mediaController = (MediaController) ((dd) obj).c;
                if (i3 == mediaController.l0 && i2 == 4 && (rkcVar = mediaController.k0) != null) {
                    try {
                        rkcVar.l0();
                        mediaController.k0 = null;
                        break;
                    } catch (Exception e2) {
                        zd4.g(e2, true);
                        return;
                    }
                }
                break;
            case 11:
                ((nv6) obj).Z[i3] = i2;
                break;
            case 12:
                v87 v87Var = (v87) ((eu) obj).g3;
                View b4 = v87Var.b();
                eu euVar = v87Var.f;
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
                gsb gsbVar = (gsb) obj;
                gsbVar.J = null;
                gsbVar.e = i3;
                gsbVar.f = i2;
                gsbVar.g();
                gsbVar.requestLayout();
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
