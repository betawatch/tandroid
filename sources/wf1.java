// default package

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.util.Pair;
import android.view.View;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Serializable;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.camera.CameraController;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ChatsWidgetConfigActivity;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.Components.q;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wf1 implements yd3, wd, wvc, ya6, mj9, jr7, bs0, n16, rm9, CameraController.VideoTakeCallback, kn8, a42, gub, ResultCallback, d04, o7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wf1(ps1 ps1Var, boolean z) {
        this.a = (byte) 8;
        this.b = ps1Var;
    }

    @Override // yd3
    public final void a(zd3 zd3Var) {
        ig1 ig1Var = (ig1) this.b;
        hg1 hg1Var = (hg1) zd3Var;
        hg1Var.clear();
        ig1Var.b.add(hg1Var);
    }

    @Override // n16
    public final boolean b(kn4 kn4Var, int i, Bundle bundle) {
        b12 b12Var = (b12) this.b;
        ChatActivityEnterView chatActivityEnterView = b12Var.j2;
        if (chatActivityEnterView.f9) {
            return true;
        }
        int i2 = d31.a;
        if (Build.VERSION.SDK_INT >= 25 && (i & 1) != 0) {
            try {
                ((p16) kn4Var.a).e();
            } catch (Exception unused) {
                return false;
            }
        }
        p16 p16Var = (p16) kn4Var.a;
        if (!p16Var.getDescription().hasMimeType("image/gif") && !noa.w0(p16Var.d(), null)) {
            b12Var.K(p16Var.d(), p16Var.getDescription().getMimeType(0));
            return true;
        }
        if (chatActivityEnterView.d()) {
            ek.I(chatActivityEnterView.G3, chatActivityEnterView.H3.a(), new g21((Object) b12Var, (Object) kn4Var, (byte) 23), chatActivityEnterView.N4);
            return true;
        }
        b12Var.M(kn4Var, true, 0, 0);
        return true;
    }

    @Override // gub
    public final void b0(long j, int i, hl8 hl8Var) {
        hl8Var.run();
    }

    @Override // mj9
    public final void c(ArrayList arrayList) {
        or1 or1Var = (or1) this.b;
        zw1 zw1Var = or1Var.p;
        if (zw1Var.getParentActivity() == null || zw1Var.getParentActivity() == null) {
            return;
        }
        nr1 nr1Var = new nr1(or1Var, zw1Var, zw1Var.getParentActivity(), zw1Var.Ka, arrayList);
        boolean b8 = zw1Var.b8();
        nr1Var.j0 = b8;
        nr1Var.h = b8;
        nr1Var.q0 = false;
        zw1Var.S5(false);
        zw1Var.showDialog(nr1Var);
    }

    @Override // rm9
    public final boolean d(int i, View view) {
        Object O;
        j62 j62Var = (j62) this.b;
        gn9 adapter = j62Var.N.getAdapter();
        b62 b62Var = j62Var.P;
        if (adapter == b62Var) {
            O = b62Var.E(i);
        } else {
            i62 i62Var = j62Var.S;
            O = i62Var.O(i62Var.S(i), i62Var.Q(i));
        }
        return j62Var.h0(view, O);
    }

    @Override // d04
    public final void e() {
        ChatsWidgetConfigActivity chatsWidgetConfigActivity = (ChatsWidgetConfigActivity) this.b;
        int i = ChatsWidgetConfigActivity.J;
        Intent intent = new Intent();
        intent.putExtra("appWidgetId", chatsWidgetConfigActivity.I);
        chatsWidgetConfigActivity.setResult(-1, intent);
        chatsWidgetConfigActivity.finish();
    }

    public final xf1 f(p97 p97Var) {
        yf1 yf1Var = (yf1) this.b;
        URL url = (URL) p97Var.b;
        String c = qef.c("CctTransportBackend");
        if (Log.isLoggable(c, 4)) {
            Log.i(c, String.format("Making request to: %s", url));
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(30000);
        httpURLConnection.setReadTimeout(130000);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty("User-Agent", "datatransport/3.3.0 android/");
        httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
        httpURLConnection.setRequestProperty("Content-Type", "application/json");
        httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
        String str = (String) p97Var.d;
        if (str != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                try {
                    ah3 ah3Var = yf1Var.a;
                    s90 s90Var = (s90) p97Var.c;
                    BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(gZIPOutputStream));
                    o86 o86Var = (o86) ah3Var.a;
                    u86 u86Var = new u86(bufferedWriter, o86Var.a, o86Var.b, o86Var.c, o86Var.d);
                    u86Var.h(s90Var);
                    u86Var.j();
                    u86Var.b.flush();
                    gZIPOutputStream.close();
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    Integer valueOf = Integer.valueOf(responseCode);
                    String c2 = qef.c("CctTransportBackend");
                    if (Log.isLoggable(c2, 4)) {
                        Log.i(c2, String.format("Status Code: %d", valueOf));
                    }
                    qef.a(httpURLConnection.getHeaderField("Content-Type"), "CctTransportBackend", "Content-Type: %s");
                    qef.a(httpURLConnection.getHeaderField("Content-Encoding"), "CctTransportBackend", "Content-Encoding: %s");
                    if (responseCode == 302 || responseCode == 301 || responseCode == 307) {
                        return new xf1(responseCode, new URL(httpURLConnection.getHeaderField("Location")), 0L);
                    }
                    if (responseCode != 200) {
                        return new xf1(responseCode, null, 0L);
                    }
                    InputStream inputStream = httpURLConnection.getInputStream();
                    try {
                        InputStream gZIPInputStream = "gzip".equals(httpURLConnection.getHeaderField("Content-Encoding")) ? new GZIPInputStream(inputStream) : inputStream;
                        try {
                            xf1 xf1Var = new xf1(responseCode, null, yb0.a(new BufferedReader(new InputStreamReader(gZIPInputStream))).a);
                            if (gZIPInputStream != null) {
                                gZIPInputStream.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            return xf1Var;
                        } finally {
                        }
                    } finally {
                    }
                } finally {
                }
            } finally {
            }
        } catch (ConnectException e) {
            e = e;
            qef.b("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new xf1(500, null, 0L);
        } catch (UnknownHostException e2) {
            e = e2;
            qef.b("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new xf1(500, null, 0L);
        } catch (IOException e3) {
            e = e3;
            qef.b("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new xf1(400, null, 0L);
        } catch (l94 e4) {
            e = e4;
            qef.b("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new xf1(400, null, 0L);
        }
    }

    @Override // o7
    public final void g(int i) {
        xp2 xp2Var = ((q) this.b).a;
        if (i == 1 || i == 2) {
            xp2Var.a(i == 2);
        } else if (i == 3) {
            xp2Var.b();
        }
    }

    @Override // a42
    public final float get() {
        return ((v32) this.b).getBottom();
    }

    public final void i(String str) {
        zw1 zw1Var = ((iv1) this.b).U;
        if (str.startsWith("@")) {
            zw1Var.getMessagesController().I3(str.substring(1), zw1Var, 0, null);
            return;
        }
        if (str.startsWith("#") || str.startsWith("$")) {
            bp3 bp3Var = new bp3(null);
            bp3Var.s2 = str;
            zw1Var.presentFragment(bp3Var);
        } else {
            if (!str.startsWith("/")) {
                zw1Var.Sa(0, str, null, null, false);
                return;
            }
            zw1Var.d0.N1(null, str, false, false);
            if (zw1Var.d0.getFieldText() == null) {
                zw1Var.H7(false);
            }
        }
    }

    @Override // ya6
    public final void j(Exception exc) {
        ((ds0) this.b).setClickable(false);
    }

    @Override // wvc
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 3:
                ll1 ll1Var = (ll1) obj3;
                zqc zqcVar = (zqc) obj;
                nl1 nl1Var = ll1Var.f;
                Object obj4 = zqcVar.H;
                if (!(obj4 instanceof TL_stars.StarsTransaction)) {
                    if (obj4 instanceof TL_stats.BroadcastRevenueTransaction) {
                        rl1.N(ll1Var.getContext(), ll1Var.c, (TL_stats.BroadcastRevenueTransaction) zqcVar.H, nl1Var.f, ll1Var.b);
                        break;
                    }
                } else {
                    fhb.t1(ll1Var.getContext(), true, nl1Var.f, ll1Var.c, (TL_stars.StarsTransaction) zqcVar.H, ll1Var.b);
                    break;
                }
                break;
            default:
                yx2 yx2Var = (yx2) obj3;
                View view = (View) obj2;
                int i = ((zqc) obj).d;
                if (i != 1) {
                    if (i == 2) {
                        boolean z = !yx2Var.b0;
                        yx2Var.b0 = z;
                        ((f3c) view).setChecked(z);
                        break;
                    }
                } else {
                    TLRPC.User X1 = yx2Var.getMessagesController().X1(Long.valueOf(yx2Var.L));
                    if (X1 != null && yx2Var.getParentActivity() != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yx2Var.r, yx2Var.getParentActivity());
                        String M0 = on6.M0(2131751511, null);
                        ee eeVar = alertDialog$Builder.a;
                        eeVar.V = M0;
                        eeVar.X = on6.M0(2131754088, null);
                        alertDialog$Builder.j(on6.M0(2131751557, null), new oa2((Object) yx2Var, (Object) X1, (byte) 10));
                        alertDialog$Builder.g(on6.M0(2131752564, null), null);
                        alertDialog$Builder.c(-1);
                        alertDialog$Builder.o();
                        break;
                    }
                }
                break;
        }
    }

    @Override // jr7
    public final void m(boolean z) {
        aw5 aw5Var;
        aw5 aw5Var2;
        aw5 aw5Var3;
        aw5 aw5Var4;
        aw5 aw5Var5;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 8:
                zw1 zw1Var = ((ps1) obj).b.b;
                zw1Var.La(zw1Var.v4, true);
                break;
            case 9:
                zw1 zw1Var2 = ((wu1) obj).l1;
                if (z) {
                    zw1Var2.o6();
                    UndoView undoView = zw1Var2.Q3;
                    if (undoView != null) {
                        undoView.j(76, 0L, null);
                        break;
                    }
                }
                break;
            default:
                mj2 mj2Var = ((ej2) obj).l1;
                if (z) {
                    aw5Var = ((e) mj2Var).parentLayout;
                    if (aw5Var != null) {
                        aw5Var2 = ((e) mj2Var).parentLayout;
                        List fragmentStack = aw5Var2.getFragmentStack();
                        aw5Var3 = ((e) mj2Var).parentLayout;
                        e eVar = (e) fragmentStack.get(aw5Var3.getFragmentStack().size() - 2);
                        if (!(eVar instanceof ic2)) {
                            mj2Var.finishFragment();
                            break;
                        } else {
                            eVar.removeSelfFromStack();
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", mj2Var.Q);
                            ic2 ic2Var = new ic2(bundle);
                            ic2Var.x0(mj2Var.r);
                            aw5Var4 = ((e) mj2Var).parentLayout;
                            aw5Var5 = ((e) mj2Var).parentLayout;
                            ((ActionBarLayout) aw5Var4).b(aw5Var5.getFragmentStack().size() - 1, ic2Var);
                            mj2Var.finishFragment();
                            ic2Var.c.j(76, 0L, null);
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        ki2 ki2Var = (ki2) this.b;
        Pair pair = (Pair) obj;
        if (pair != null) {
            ki2Var.a.put((Long) pair.first, (Bitmap) pair.second);
        }
    }

    @Override // org.telegram.messenger.camera.CameraController.VideoTakeCallback
    public final void onFinishVideoRecording(String str, long j) {
        int i;
        int i2;
        p07 p07Var;
        y72 y72Var = (y72) this.b;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = y72Var.e;
        d42 d42Var = chatAttachAlertPhotoLayout.d;
        if (y72Var.a == null || d42Var.Z0 || chatAttachAlertPhotoLayout.h0 == null) {
            return;
        }
        ChatAttachAlertPhotoLayout.T1 = false;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(new File(str).getAbsolutePath(), options);
            i = options.outWidth;
            try {
                i2 = options.outHeight;
            } catch (Exception unused) {
                i2 = 0;
                int i3 = i;
                int i4 = ChatAttachAlertPhotoLayout.X1;
                ChatAttachAlertPhotoLayout.X1 = i4 - 1;
                p07Var = new p07(i4, y72Var.a.getAbsolutePath(), 0, true, i3, i2);
                p07Var.E = (int) (j / 1000.0f);
                p07Var.c = str;
                if (d42Var.c2 != 0) {
                    h07 h07Var = new h07();
                    p07Var.A = h07Var;
                    h07Var.l = true;
                    h07Var.u = false;
                    h07Var.v = 1.0f;
                }
                chatAttachAlertPhotoLayout.I0(p07Var, false, false);
            }
        } catch (Exception unused2) {
            i = 0;
        }
        int i32 = i;
        int i42 = ChatAttachAlertPhotoLayout.X1;
        ChatAttachAlertPhotoLayout.X1 = i42 - 1;
        p07Var = new p07(i42, y72Var.a.getAbsolutePath(), 0, true, i32, i2);
        p07Var.E = (int) (j / 1000.0f);
        p07Var.c = str;
        if (d42Var.c2 != 0 && chatAttachAlertPhotoLayout.h0.isFrontface()) {
            h07 h07Var2 = new h07();
            p07Var.A = h07Var2;
            h07Var2.l = true;
            h07Var2.u = false;
            h07Var2.v = 1.0f;
        }
        chatAttachAlertPhotoLayout.I0(p07Var, false, false);
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        int i2;
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.b;
        switch (b) {
            case 2:
                ((mk1) obj).n0(eeVar);
                break;
            case 5:
                ((ko1) obj).run();
                break;
            case 7:
                zw1 zw1Var = ((qs1) obj).b;
                zw1Var.finishFragment();
                zw1Var.getNotificationCenter().k(v18.N1, zw1Var.h4);
                break;
            case 11:
                zw1 zw1Var2 = ((cv1) obj).a.U;
                i2 = ((e) zw1Var2).currentAccount;
                ki2.e(i2).a(zw1Var2.o6, true, true);
                break;
            case 12:
                ((w02) obj).a.Y0.p();
                break;
            case 14:
                ((e02) obj).run();
                ep7.e1().edit().putBoolean("trimvoicehint", false).apply();
                break;
            case 18:
                ((f92) obj).a.T.p();
                break;
            case 21:
                ((oc2) obj).b.l0();
                break;
            case 22:
                sd2 sd2Var = (sd2) obj;
                boolean z = sd2Var.s;
                if (!z || sd2Var.h.linked_chat_id != 0) {
                    ee[] eeVarArr = {new ee(3, null, sd2Var.getParentActivity())};
                    TLRPC.TL_channels_setDiscussionGroup tL_channels_setDiscussionGroup = new TLRPC.TL_channels_setDiscussionGroup();
                    if (z) {
                        tL_channels_setDiscussionGroup.broadcast = ep7.i1(sd2Var.f);
                        tL_channels_setDiscussionGroup.group = new TLRPC.TL_inputChannelEmpty();
                    } else {
                        tL_channels_setDiscussionGroup.broadcast = new TLRPC.TL_inputChannelEmpty();
                        tL_channels_setDiscussionGroup.group = ep7.i1(sd2Var.f);
                    }
                    cm.g3(new gd2(sd2Var, eeVarArr, sd2Var.getConnectionsManager().sendRequest(tL_channels_setDiscussionGroup, new lm(sd2Var, eeVarArr, (byte) 21)), b2), 500L);
                    break;
                }
                break;
            default:
                ((gf) obj).a(1);
                break;
        }
    }

    @Override // gub
    public final boolean s(long j, int i, int i2, int i3, hub hubVar) {
        za2 za2Var = (za2) ((ya2) this.b).T;
        ImageReceiver imageReceiver = za2Var.a;
        hubVar.c = imageReceiver;
        hubVar.l = imageReceiver;
        ya2 ya2Var = za2Var.K;
        hubVar.m = ya2Var;
        boolean z = ya2Var.w;
        za2 za2Var2 = za2Var.O.e;
        hubVar.a = za2Var2;
        hubVar.k = za2Var2.getAlpha();
        hubVar.h = 0.0f;
        hubVar.i = cm.q.y;
        hubVar.g = (View) za2Var.getParent();
        return true;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
    }

    public /* synthetic */ wf1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // gub
    public final void h(boolean z) {
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }
}
