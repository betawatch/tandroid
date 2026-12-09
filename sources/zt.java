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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zt implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ zt(w84 w84Var, SurfaceTexture surfaceTexture, int i, int i2) {
        this.a = (byte) 8;
        this.d = w84Var;
        this.b = i;
        this.c = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b;
        doc docVar;
        byte b2 = this.a;
        byte b3 = 2;
        int i = 0;
        int i2 = this.c;
        int i3 = this.b;
        Object obj = this.d;
        switch (b2) {
            case 0:
                vw0 vw0Var = (vw0) obj;
                while (i < i3 - i2) {
                    vw0Var.goBack();
                    i++;
                }
                break;
            case 1:
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", njc.h(i3).e());
                bundle.putInt("message_id", i2);
                ((e) obj).presentFragment(new kw1(bundle));
                break;
            case 2:
                ((ScrollView) obj).scrollTo(0, Math.max(0, (bm.M(44.0f) * i3) - (i2 / 2)));
                break;
            case 3:
                me2 me2Var = (me2) obj;
                if (i3 != 0) {
                    SharedPreferences sharedPreferences = xi7.s1(i2).Z3;
                    sharedPreferences.edit().putInt("last_selected_mute_until_time", i3).putInt("last_selected_mute_until_time2", sharedPreferences.getInt("last_selected_mute_until_time", 0)).apply();
                }
                me2Var.t(i3);
                break;
            case 4:
                ge2 ge2Var = (ge2) obj;
                if (i3 != 0) {
                    SharedPreferences sharedPreferences2 = xi7.s1(i2).Z3;
                    sharedPreferences2.edit().putInt("last_selected_mute_until_time", i3).putInt("last_selected_mute_until_time2", sharedPreferences2.getInt("last_selected_mute_until_time", 0)).apply();
                }
                ge2Var.a(Integer.valueOf(i3));
                break;
            case 5:
                ((ConnectionsManager) obj).lambda$discardConnection$0(i3, i2);
                break;
            case 6:
                xn3 xn3Var = (xn3) obj;
                try {
                    SQLiteCursor queryFinalized = ml7.a0(i3).b.queryFinalized("SELECT did, date FROM search_recent WHERE 1", new Object[0]);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    wn6 wn6Var = new wn6();
                    while (queryFinalized.next()) {
                        long longValue = queryFinalized.longValue(0);
                        if (gi3.B(longValue)) {
                            if (i2 == 0 || i2 == 3) {
                                int i4 = (int) (4294967295L & longValue);
                                if (!arrayList3.contains(Integer.valueOf(i4))) {
                                    arrayList3.add(Integer.valueOf(i4));
                                    b = b3;
                                    yn3 yn3Var = new yn3();
                                    yn3Var.c = longValue;
                                    yn3Var.b = queryFinalized.intValue(1);
                                    arrayList4.add(yn3Var);
                                    wn6Var.k(yn3Var.c, yn3Var);
                                }
                            }
                            b = b3;
                        } else if (gi3.D(longValue)) {
                            if (i2 != b3 && !arrayList.contains(Long.valueOf(longValue))) {
                                arrayList.add(Long.valueOf(longValue));
                                b = b3;
                                yn3 yn3Var2 = new yn3();
                                yn3Var2.c = longValue;
                                yn3Var2.b = queryFinalized.intValue(1);
                                arrayList4.add(yn3Var2);
                                wn6Var.k(yn3Var2.c, yn3Var2);
                            }
                            b = b3;
                        } else {
                            long j = -longValue;
                            b = b3;
                            if (!arrayList2.contains(Long.valueOf(j))) {
                                arrayList2.add(Long.valueOf(j));
                                yn3 yn3Var22 = new yn3();
                                yn3Var22.c = longValue;
                                yn3Var22.b = queryFinalized.intValue(1);
                                arrayList4.add(yn3Var22);
                                wn6Var.k(yn3Var22.c, yn3Var22);
                            }
                        }
                        b3 = b;
                    }
                    queryFinalized.dispose();
                    ArrayList arrayList5 = new ArrayList();
                    if (!arrayList3.isEmpty()) {
                        ArrayList arrayList6 = new ArrayList();
                        ml7.a0(i3).V(TextUtils.join(",", arrayList3), arrayList6, arrayList);
                        for (int i5 = 0; i5 < arrayList6.size(); i5++) {
                            yn3 yn3Var3 = (yn3) wn6Var.f(gi3.E(((TLRPC.EncryptedChat) arrayList6.get(i5)).id));
                            if (yn3Var3 != null) {
                                yn3Var3.a = (TLObject) arrayList6.get(i5);
                            }
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        ArrayList arrayList7 = new ArrayList();
                        ml7.a0(i3).R(TextUtils.join(",", arrayList2), arrayList7);
                        for (int i6 = 0; i6 < arrayList7.size(); i6++) {
                            TLRPC.Chat chat = (TLRPC.Chat) arrayList7.get(i6);
                            long j2 = -chat.id;
                            if (chat.migrated_to != null) {
                                yn3 yn3Var4 = (yn3) wn6Var.f(j2);
                                wn6Var.l(j2);
                                if (yn3Var4 != null) {
                                    arrayList4.remove(yn3Var4);
                                }
                            } else {
                                yn3 yn3Var5 = (yn3) wn6Var.f(j2);
                                if (yn3Var5 != null) {
                                    yn3Var5.a = chat;
                                }
                            }
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        ml7.a0(i3).m0(arrayList, arrayList5, false);
                        while (i < arrayList5.size()) {
                            TLRPC.User user = (TLRPC.User) arrayList5.get(i);
                            yn3 yn3Var6 = (yn3) wn6Var.f(user.id);
                            if (yn3Var6 != null) {
                                yn3Var6.a = user;
                            }
                            i++;
                        }
                    }
                    Collections.sort(arrayList4, new l23((byte) 13));
                    bm.f3(new nx2(xn3Var, arrayList4, wn6Var, (byte) 8));
                    break;
                } catch (Exception e) {
                    mf4.g(e, true);
                    return;
                }
                break;
            case 7:
                b94 b94Var = (b94) obj;
                b94Var.m.e(24, new um0(i3, i2, b3));
                b94Var.m1(2, 14, new dva(i3, i2));
                break;
            case 8:
                ((w84) obj).a.f1(i3, i2);
                break;
            case 9:
                zf6 zf6Var = (zf6) obj;
                if (zf6Var.d != i3 || zf6Var.e != i2) {
                    zf6Var.d = i3;
                    zf6Var.e = i2;
                    zf6Var.requestLayout();
                    ((tf6) zf6Var.a.b).n = 0L;
                    break;
                }
                break;
            case 10:
                MediaController mediaController = (MediaController) ((qd) obj).c;
                if (i3 == mediaController.l0 && i2 == 4 && (docVar = mediaController.k0) != null) {
                    try {
                        docVar.l0();
                        mediaController.k0 = null;
                        break;
                    } catch (Exception e2) {
                        mf4.g(e2, true);
                        return;
                    }
                }
                break;
            case 11:
                ((dy6) obj).Z[i3] = i2;
                break;
            case 12:
                lb7 lb7Var = (lb7) ((cv) obj).h3;
                View b4 = lb7Var.b();
                cv cvVar = lb7Var.f;
                if (b4 != null) {
                    int top = b4.getTop() + i3;
                    int top2 = b4.getTop() + i2;
                    int i7 = top2 - top;
                    int paddingTop = cvVar.getPaddingTop();
                    int height = cvVar.getHeight() - cvVar.getPaddingBottom();
                    if (i7 <= height - paddingTop) {
                        top = (top + top2) / 2;
                        paddingTop = (paddingTop + height) / 2;
                    }
                    int i8 = top - paddingTop;
                    if (i8 < 0) {
                        cvVar.scrollBy(0, i8);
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
                pvb pvbVar = (pvb) obj;
                pvbVar.J = null;
                pvbVar.e = i3;
                pvbVar.f = i2;
                pvbVar.g();
                pvbVar.requestLayout();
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
