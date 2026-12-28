// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class yze implements d8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ yze(PhotoViewer photoViewer, String str, uu6 uu6Var, long j) {
        this.a = (byte) 7;
        this.c = photoViewer;
        this.e = str;
        this.d = uu6Var;
        this.b = j;
    }

    @Override // d8f
    public final void a(Object obj) {
        byte b = this.a;
        long j = this.b;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                i0f i0fVar = (i0f) obj4;
                xa7 xa7Var = (xa7) obj3;
                String str = (String) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                TLRPC.Message message = xa7Var.k;
                message.translatedSummaryLanguage = tL_textWithEntities != null ? str : null;
                message.translatedSummaryText = tL_textWithEntities;
                if (tL_textWithEntities == null) {
                    message.summarizedOpen = false;
                }
                i0fVar.getMessagesStorage().d2(j, xa7Var.k);
                yv7.f(i0fVar.currentAccount).k(yv7.O1, xa7Var, Boolean.TRUE);
                break;
            case 1:
                ((ab2) obj4).o0((ze) obj3, (ahd) obj2, this.b, (ji1) obj);
                break;
            case 2:
                zj3 zj3Var = (zj3) obj4;
                yj3 yj3Var = (yj3) obj2;
                ((ze) obj3).dismiss();
                if (((Boolean) obj).booleanValue()) {
                    xjb D = xjb.D(zj3Var.i0.getParentActivity(), zj3Var.f);
                    D.R = j;
                    njb njbVar = D.g1;
                    if (njbVar != null) {
                        njbVar.setDialogId(j);
                    }
                    D.Q = false;
                    D.R(sjb.c(yj3Var));
                    break;
                }
                break;
            case 3:
                e[] eVarArr = (e[]) obj2;
                ((ze) obj3).dismiss();
                zm3 zm3Var = ((yl3) obj4).b;
                zm3Var.getMessagesController().g3(Long.valueOf(j), null, 32);
                tm3 tm3Var = zm3Var.H2;
                zm3Var.removeSelfFromStack();
                if (eVarArr[1] != null) {
                    eVarArr[0].removeSelfFromStack();
                    eVarArr[1].finishFragment();
                } else {
                    eVarArr[0].finishFragment();
                }
                if (tm3Var != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(wl7.a(-j, 0L));
                    tm3Var.t(zm3Var, arrayList, null, false, zm3Var.O2, zm3Var.P2, zm3Var.Q2, null);
                    break;
                }
                break;
            case 4:
                ic4 ic4Var = (ic4) obj4;
                ArrayList arrayList2 = (ArrayList) obj3;
                HashMap hashMap = (HashMap) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                nyd nydVar = new nyd();
                nydVar.msg_id = new ArrayList<>();
                int i = ic4Var.a;
                nydVar.peer = gj7.w1(i).n1(j);
                ArrayList arrayList4 = new ArrayList();
                int i2 = 0;
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    hc4 hc4Var = (hc4) arrayList2.get(i3);
                    g0c g0cVar = (g0c) arrayList3.get(i3);
                    if (g0cVar == null) {
                        arrayList4.add(hc4Var);
                        nydVar.msg_id.add(Integer.valueOf(hc4Var.a));
                    } else {
                        ic4Var.d.remove(hc4Var);
                        d8f d8fVar = (d8f) hashMap.get(hc4Var);
                        if (d8fVar != null) {
                            d8fVar.a(g0cVar);
                            i2++;
                        }
                    }
                }
                if (i2 > 0) {
                    yv7.f(i).k(yv7.H3, new Object[0]);
                }
                if (!nydVar.msg_id.isEmpty()) {
                    ConnectionsManager.getInstance(i).sendRequest(nydVar, new rv0((Object) ic4Var, (Object) nydVar, (Object) arrayList4, (Object) hashMap, (byte) 5));
                    break;
                }
                break;
            case 5:
                j45 j45Var = (j45) obj3;
                d21 d21Var = (d21) obj;
                d21Var.d();
                j45Var.j1(j, new bw0(obj4, (Object) d21Var, obj2, (Object) j45Var, (byte) 11));
                break;
            case 6:
                gj7 gj7Var = (gj7) obj4;
                boolean[] zArr = (boolean[]) obj3;
                m00 m00Var = (m00) obj2;
                e T = LaunchActivity.T();
                if (((Boolean) obj).booleanValue()) {
                    gj7Var.T4.add(Long.valueOf(j));
                    gj7Var.Z4(true);
                    if (T != null) {
                        u41.b0(T).P(R.raw.chats_infotip, nm.I2(nm.S2(ki6.M0(2131745130, null), -1, 2, new xh0(T, (byte) 5), null), true)).k(true);
                    }
                    zArr[0] = true;
                    m00Var.run();
                    break;
                } else if (T != null) {
                    u41.b0(T).I(R.raw.error, ki6.M0(2131754296, null), ki6.M0(2131754297, null)).j();
                    break;
                }
                break;
            case 7:
                PhotoViewer photoViewer = (PhotoViewer) obj4;
                String str2 = (String) obj2;
                uu6 uu6Var = (uu6) obj3;
                Bitmap bitmap = (Bitmap) obj;
                Drawable[] drawableArr = PhotoViewer.i9;
                if (bitmap == null) {
                    nm.h3(new hi8(photoViewer, (byte) 15));
                    break;
                } else {
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(new File(str2));
                        bitmap.compress(Bitmap.CompressFormat.JPEG, 90, fileOutputStream);
                        fileOutputStream.close();
                        Bitmap createBitmap = Bitmap.createBitmap(nm.M(26.0f), nm.M(26.0f), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        Paint paint = new Paint(3);
                        canvas.translate(createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f);
                        float max = Math.max(createBitmap.getWidth() / bitmap.getWidth(), createBitmap.getHeight() / bitmap.getHeight());
                        canvas.scale(max, max);
                        canvas.drawBitmap(bitmap, (-bitmap.getWidth()) / 2.0f, (-bitmap.getHeight()) / 2.0f, paint);
                        nm.h3(new mg7((Object) photoViewer, (Object) uu6Var, this.b, (Object) str2, (Object) createBitmap, (byte) 12));
                        break;
                    } catch (Exception e) {
                        tg4.g(e, true);
                        nm.h3(new hi8(photoViewer, (byte) 16));
                        return;
                    }
                }
            case 8:
                c3b c3bVar = (c3b) obj4;
                c3bVar.e2.setLoading(false);
                gb6 gb6Var = new gb6(26, c3bVar.a, c3bVar.K0, c3bVar.getContext(), new hw0(c3bVar, (byte) 14));
                gb6Var.n1((ji1) obj);
                gb6Var.m1((ahd) obj3, true);
                gb6Var.o1(j);
                tub O0 = ((gj7) obj2).O0(Long.valueOf(-j));
                if (O0 != null) {
                    gb6Var.K2 = new ro0(c3bVar, O0);
                }
                gb6Var.show();
                break;
            case 9:
                deb debVar = (deb) obj4;
                d8f d8fVar2 = (d8f) obj3;
                gj7 gj7Var2 = (gj7) obj2;
                ahd ahdVar = (ahd) obj;
                if (ahdVar == null) {
                    d8fVar2.a(Boolean.FALSE);
                    break;
                } else {
                    ki1 I0 = gj7Var2.I0();
                    long j2 = this.b;
                    I0.b(j2, ahdVar, new yze((Object) debVar, (Object) d8fVar2, j2, (Object) ahdVar, (byte) 10));
                    d8fVar2.a(Boolean.FALSE);
                    break;
                }
            default:
                deb debVar2 = (deb) obj4;
                d8f d8fVar3 = (d8f) obj3;
                ahd ahdVar2 = (ahd) obj2;
                ji1 ji1Var = (ji1) obj;
                if (ji1Var == null) {
                    d8fVar3.a(Boolean.FALSE);
                    break;
                } else {
                    e R = LaunchActivity.R();
                    vx9 vx9Var = debVar2.i(j) ? new vx9(debVar2, j, (byte) 6) : null;
                    int i4 = gb6.Q2;
                    if (R != null && R.getContext() != null) {
                        gb6 gb6Var2 = new gb6(18, R.getCurrentAccount(), R.getResourceProvider(), R.getContext(), R);
                        gb6Var2.n1(ji1Var);
                        gb6Var2.m1(ahdVar2, true);
                        gb6Var2.o1(j);
                        gb6Var2.K2 = vx9Var;
                        gb6Var2.show();
                    }
                    d8fVar3.a(Boolean.FALSE);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ yze(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
        this.e = obj3;
    }

    public /* synthetic */ yze(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
    }

    public /* synthetic */ yze(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
        this.e = obj3;
    }
}
