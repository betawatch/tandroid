// default package

import android.content.Context;
import android.content.Intent;
import android.graphics.RectF;
import android.location.Address;
import android.location.Geocoder;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.webkit.WebView;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.telegram.messenger.NotificationBadge$ZukHomeBadger;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.m;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wu7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ wu7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j;
        long j2;
        int i;
        int i2;
        tub O0;
        String a0;
        n41 I;
        mb8 mb8Var;
        mb8 mb8Var2;
        long j3 = 0;
        String str = "";
        byte b = 2;
        int i3 = 0;
        switch (this.a) {
            case 0:
                xu7 xu7Var = (xu7) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                try {
                    SerializedData serializedData = new SerializedData();
                    serializedData.writeInt32(1);
                    serializedData.writeInt32(arrayList.size());
                    int size = arrayList.size();
                    while (i3 < size) {
                        Object obj = arrayList.get(i3);
                        i3++;
                        Map.Entry entry = (Map.Entry) obj;
                        serializedData.writeString((String) entry.getKey());
                        serializedData.writeString(((yu7) entry.getValue()).a);
                        ((yu7) entry.getValue()).b.serializeToStream(serializedData);
                    }
                    File file = new File(xu7Var.a().getPath() + ".tmp");
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        fileOutputStream.write(serializedData.toByteArray());
                        fileOutputStream.close();
                        serializedData.cleanup();
                        if (file.renameTo(xu7Var.a())) {
                            return;
                        }
                        tg4.b("news translations: can't save");
                        return;
                    } finally {
                    }
                } catch (Exception e) {
                    tg4.g(e, true);
                    return;
                }
            case 1:
                xu7 xu7Var2 = (xu7) this.b;
                LinkedHashMap linkedHashMap = (LinkedHashMap) this.c;
                ArrayList arrayList2 = xu7Var2.e;
                tw4 tw4Var = xu7Var2.b;
                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                    if (!tw4Var.containsKey(entry2.getKey())) {
                        tw4Var.put((String) entry2.getKey(), (yu7) entry2.getValue());
                    }
                }
                xu7Var2.c = true;
                xu7Var2.d = false;
                ArrayList arrayList3 = new ArrayList(arrayList2);
                arrayList2.clear();
                int size2 = arrayList3.size();
                while (i3 < size2) {
                    Object obj2 = arrayList3.get(i3);
                    i3++;
                    ((Runnable) obj2).run();
                }
                return;
            case 2:
                Intent intent = (Intent) this.b;
                Intent intent2 = (Intent) this.c;
                a.b.sendBroadcast(intent);
                a.b.sendBroadcast(intent2);
                return;
            case 3:
                try {
                    a.b.getContentResolver().call(((NotificationBadge$ZukHomeBadger) this.b).a, "setAppBadgeCount", (String) null, (Bundle) this.c);
                    return;
                } catch (Exception e2) {
                    tg4.g(e2, true);
                    return;
                }
            case 4:
                Uri uri = (Uri) this.b;
                File file2 = (File) this.c;
                try {
                    a.b.revokeUriPermission(uri, 1);
                } catch (Exception e3) {
                    tg4.g(e3, true);
                }
                if (file2 != null) {
                    try {
                        file2.delete();
                        return;
                    } catch (Exception e4) {
                        tg4.g(e4, true);
                        return;
                    }
                }
                return;
            case 5:
                xx7 xx7Var = (xx7) this.b;
                if (xx7Var.s.remove((String) this.c)) {
                    xx7Var.Z(true);
                    return;
                }
                return;
            case 6:
                ((fy8) this.b).x((HashSet) this.c);
                return;
            case 7:
                xx7 xx7Var2 = (xx7) this.b;
                xo6 xo6Var = (xo6) this.c;
                ArrayList arrayList4 = xx7Var2.b;
                ArrayList arrayList5 = xx7Var2.a;
                int m = xo6Var.m();
                int i4 = 0;
                boolean z = false;
                while (i4 < m) {
                    xo6Var.j(i4);
                    ArrayList arrayList6 = (ArrayList) xo6Var.n(i4);
                    int size3 = arrayList6.size();
                    int i5 = 0;
                    while (true) {
                        if (i5 < size3) {
                            xa7 xa7Var = (xa7) arrayList6.get(i5);
                            j = j3;
                            boolean z2 = xa7Var.J;
                            TLRPC.Message message = xa7Var.k;
                            if (z2) {
                                j2 = xa7.E0(message);
                            } else {
                                long j4 = message.peer_id.channel_id;
                                j2 = j4 != j ? -j4 : j;
                            }
                            SparseArray sparseArray = (SparseArray) xx7Var2.c.f(j2);
                            if (sparseArray != null) {
                                xa7 xa7Var2 = (xa7) sparseArray.get(xa7Var.j1());
                                if (xa7Var2 != null && (xa7Var2.I || xa7Var2.J)) {
                                    xa7Var2 = null;
                                }
                                if (xa7Var2 != null) {
                                    sparseArray.put(xa7Var.j1(), xa7Var);
                                    int indexOf = arrayList5.indexOf(xa7Var2);
                                    if (indexOf >= 0) {
                                        arrayList5.set(indexOf, xa7Var);
                                    }
                                    int indexOf2 = arrayList4.indexOf(xa7Var2);
                                    if (indexOf2 >= 0) {
                                        arrayList4.set(indexOf2, xa7Var);
                                    }
                                    z = true;
                                }
                                i5++;
                                j3 = j;
                            }
                        } else {
                            j = j3;
                        }
                    }
                    i4++;
                    j3 = j;
                }
                if (z) {
                    xx7Var2.Z(false);
                    return;
                }
                return;
            case 8:
                ((NotificationsCustomSettingsActivity) this.b).v0((ArrayList) this.c);
                return;
            case 9:
                dz0[] dz0VarArr = (dz0[]) this.b;
                boolean[] zArr = (boolean[]) this.c;
                dz0VarArr[0] = null;
                hz7.a = null;
                zArr[0] = true;
                return;
            case 10:
                uz7 uz7Var = (uz7) this.b;
                xa7 xa7Var3 = (xa7) this.c;
                y92 y92Var = uz7Var.a;
                if (y92Var.getMessageObject() == xa7Var3) {
                    y92Var.e0(xa7Var3, true);
                    y92Var.requestLayout();
                    return;
                }
                return;
            case 11:
                u41.b0((e) this.b).g0((TLRPC.TL_error) this.c, false);
                return;
            case 12:
                ((q28) this.b).h0(((d3f) this.c).d);
                return;
            case 13:
                y58 y58Var = (y58) this.b;
                View view = (View) this.c;
                if (view instanceof n74) {
                    n74 n74Var = (n74) view;
                    n74Var.m();
                    y58Var.x0(n74Var, true);
                    return;
                }
                return;
            case 14:
                TLRPC.MessageMedia messageMedia = (TLRPC.MessageMedia) this.b;
                bbc bbcVar = (bbc) this.c;
                try {
                    List<Address> fromLocationName = new Geocoder(a.b, ki6.D0().y).getFromLocationName(messageMedia.title, 1);
                    if (fromLocationName.size() > 0) {
                        bbcVar.geo.lat = fromLocationName.get(0).getLatitude();
                        bbcVar.geo._long = fromLocationName.get(0).getLongitude();
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 15:
                i68 i68Var = (i68) this.b;
                pi9 pi9Var = (pi9) this.c;
                i68Var.v = true;
                ByteBuffer byteBuffer = (ByteBuffer) i68Var.h(i68Var.f(), true, false, false).c;
                RectF f = i68Var.f();
                Object obj3 = i68Var.a.b;
                i68Var.w = new cz(byteBuffer, 0, f);
                i68Var.a(false);
                pi9Var.run();
                return;
            case 16:
                PasscodeActivity passcodeActivity = (PasscodeActivity) this.b;
                Runnable runnable = (Runnable) this.c;
                hm2[] hm2VarArr = passcodeActivity.n.f;
                int length = hm2VarArr.length;
                while (i3 < length) {
                    hm2VarArr[i3].E(0.0f);
                    i3++;
                }
                runnable.run();
                return;
            case 17:
                gb2 gb2Var = (gb2) this.b;
                a8 a8Var = (a8) this.c;
                PasscodeActivity passcodeActivity2 = (PasscodeActivity) gb2Var.c;
                a8Var.setText(ki6.M0(!passcodeActivity2.H ? 2131747218 : 2131747219, null));
                a8Var.setIcon(!passcodeActivity2.H ? R.drawable.msg_permissions : R.drawable.msg_pin_code);
                passcodeActivity2.F0();
                if (passcodeActivity2.y0()) {
                    passcodeActivity2.h.setInputType(524417);
                    nm.Y3(passcodeActivity2.s, true, 0.1f, true, false);
                    return;
                }
                return;
            case 18:
                ((PasskeysActivity) this.b).h0((uhc) this.c);
                return;
            case 19:
                ((w7f) this.b).a(null, ((Throwable) this.c).getMessage());
                return;
            case 20:
                u98 u98Var = (u98) this.b;
                to7 to7Var = (to7) this.c;
                int[] iArr = u98Var.y;
                rnc rncVar = rnc.c;
                rnc rncVar2 = rnc.f;
                rnc rncVar3 = rnc.h;
                rnc rncVar4 = rnc.e;
                byte b2 = to7Var.a;
                if (b2 == 2) {
                    if (u98Var.J.type != rncVar4) {
                        int size4 = u98Var.K.size();
                        int i6 = 0;
                        while (true) {
                            if (i6 < size4) {
                                cnc cncVar = (cnc) u98Var.K.get(i6);
                                if (cncVar.type == rncVar4) {
                                    u98Var.J = cncVar;
                                    u98Var.b2();
                                } else {
                                    i6++;
                                }
                            }
                        }
                    }
                } else if (b2 == 1) {
                    if (u98Var.J.type != rncVar3) {
                        int size5 = u98Var.K.size();
                        int i7 = 0;
                        while (true) {
                            if (i7 < size5) {
                                cnc cncVar2 = (cnc) u98Var.K.get(i7);
                                if (cncVar2.type == rncVar3) {
                                    u98Var.J = cncVar2;
                                    u98Var.b2();
                                } else {
                                    i7++;
                                }
                            }
                        }
                    }
                } else if (b2 == 3) {
                    if (u98Var.J.type != rncVar2) {
                        int size6 = u98Var.K.size();
                        int i8 = 0;
                        while (true) {
                            if (i8 < size6) {
                                cnc cncVar3 = (cnc) u98Var.K.get(i8);
                                if (cncVar3.type == rncVar2) {
                                    u98Var.J = cncVar3;
                                    u98Var.b2();
                                } else {
                                    i8++;
                                }
                            }
                        }
                    }
                } else if (b2 == 4 && u98Var.J.type != rncVar) {
                    int size7 = u98Var.K.size();
                    int i9 = 0;
                    while (true) {
                        if (i9 < size7) {
                            cnc cncVar4 = (cnc) u98Var.K.get(i9);
                            if (cncVar4.type == rncVar) {
                                u98Var.J = cncVar4;
                                u98Var.b2();
                            } else {
                                i9++;
                            }
                        }
                    }
                }
                if (!TextUtils.isEmpty(to7Var.b)) {
                    u98Var.c0[0].setText(to7Var.b);
                }
                if (!TextUtils.isEmpty(to7Var.d)) {
                    u98Var.c0[1].setText(to7Var.d);
                }
                if (!TextUtils.isEmpty(to7Var.c)) {
                    u98Var.c0[2].setText(to7Var.c);
                }
                if (!TextUtils.isEmpty(to7Var.e)) {
                    u98Var.c0[7].setText(to7Var.e);
                }
                int i10 = to7Var.n;
                if (i10 != 0) {
                    if (i10 == 1) {
                        u98Var.x = "male";
                        u98Var.c0[4].setText(ki6.M0(2131747073, null));
                    } else if (i10 == 2) {
                        u98Var.x = "female";
                        u98Var.c0[4].setText(ki6.M0(2131747134, null));
                    }
                }
                if (!TextUtils.isEmpty(to7Var.m)) {
                    String str2 = to7Var.m;
                    u98Var.s = str2;
                    String str3 = (String) u98Var.c1.get(str2);
                    if (str3 != null) {
                        u98Var.c0[5].setText(str3);
                    }
                }
                if (!TextUtils.isEmpty(to7Var.l)) {
                    String str4 = to7Var.l;
                    u98Var.w = str4;
                    String str5 = (String) u98Var.c1.get(str4);
                    if (str5 != null) {
                        u98Var.c0[6].setText(str5);
                    }
                }
                int i11 = to7Var.k;
                if (i11 > 0 && to7Var.j > 0 && to7Var.i > 0) {
                    u98Var.c0[3].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i11), Integer.valueOf(to7Var.j), Integer.valueOf(to7Var.i)));
                }
                int i12 = to7Var.h;
                if (i12 <= 0 || (i = to7Var.g) <= 0 || (i2 = to7Var.f) <= 0) {
                    iArr[2] = 0;
                    iArr[1] = 0;
                    iArr[0] = 0;
                    u98Var.c0[8].setText(ki6.M0(2131747059, null));
                    return;
                }
                iArr[0] = i2;
                iArr[1] = i;
                iArr[2] = i12;
                u98Var.c0[8].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i12), Integer.valueOf(to7Var.g), Integer.valueOf(to7Var.f)));
                return;
            case 21:
                u98 u98Var2 = (u98) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject != null) {
                    p3d p3dVar = (p3d) tLObject;
                    u98Var2.N = p3dVar;
                    if (!TwoStepVerificationActivity.j0(p3dVar, false)) {
                        qk.u0(u98Var2.getParentActivity(), ki6.M0(2131743269, null), true);
                        return;
                    }
                    TwoStepVerificationActivity.n0(u98Var2.N);
                    u98Var2.d2();
                    if (u98Var2.d0[0].getVisibility() == 0) {
                        u98Var2.c0[0].requestFocus();
                        nm.J3(u98Var2.c0[0]);
                    }
                    if (u98Var2.R0 == 1) {
                        u98Var2.M1(true);
                        return;
                    }
                    return;
                }
                return;
            case 22:
                u98 u98Var3 = (u98) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (tL_error == null) {
                    u98Var3.j1 = true;
                    u98Var3.V0(true);
                    u98Var3.finishFragment();
                    return;
                } else {
                    u98Var3.Y1(false, false);
                    if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                        qk.u0(u98Var3.getParentActivity(), ki6.M0(2131743269, null), true);
                        return;
                    } else {
                        u98Var3.X1(ki6.M0(R.string.AppName, null), tL_error.text);
                        return;
                    }
                }
            case 23:
                ((p98) this.b).a.O = ((TLRPC.TL_error) this.c).text;
                return;
            case 24:
                m mVar = (m) this.b;
                View view2 = (View) this.c;
                mVar.R0(false);
                view2.callOnClick();
                return;
            case 25:
                m mVar2 = (m) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                mVar2.V0(true, false);
                if (tL_error2 == null) {
                    if (mVar2.getParentActivity() != null) {
                        qa8 qa8Var = mVar2.h0;
                        if (qa8Var != null) {
                            nm.r(qa8Var);
                            mVar2.h0 = null;
                        }
                        mVar2.q0();
                        return;
                    }
                    return;
                }
                if (!tL_error2.text.startsWith("CODE_INVALID")) {
                    if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                        mVar2.T0(ki6.M0(R.string.AppName, null), tL_error2.text);
                        return;
                    } else {
                        int intValue = Utilities.A(tL_error2.text).intValue();
                        mVar2.T0(ki6.M0(R.string.AppName, null), ki6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? ki6.G(intValue, "Seconds", new Object[0]) : ki6.G(intValue / 60, "Minutes", new Object[0])));
                        return;
                    }
                }
                by3 by3Var = mVar2.W;
                try {
                    by3Var.performHapticFeedback(3, 2);
                } catch (Exception unused2) {
                }
                nm.F3(2.5f, by3Var, null);
                by3 by3Var2 = mVar2.W;
                by3Var2.a.setText("");
                by3Var2.setWillNotDraw(true);
                return;
            case 26:
                ((m) this.b).D0((mgd) this.c);
                return;
            case 27:
                m mVar3 = (m) this.b;
                TLRPC.Message[] messageArr = (TLRPC.Message[]) this.c;
                Context parentActivity = mVar3.getParentActivity();
                if (parentActivity == null) {
                    parentActivity = a.b;
                }
                if (parentActivity == null) {
                    parentActivity = LaunchActivity.N1;
                }
                if (parentActivity != null) {
                    mVar3.e1 = true;
                    mVar3.j1 = 1;
                    l4c l4cVar = mVar3.f1;
                    boolean z3 = l4cVar instanceof z4c;
                    boolean z4 = z3 && (((z4c) l4cVar).purpose instanceof s8c);
                    boolean z5 = z3 && (((z4c) l4cVar).purpose instanceof t8c);
                    if (!z3 && (mb8Var2 = mVar3.d1) != null) {
                        mb8Var2.d(1);
                    }
                    mVar3.q0();
                    if (z3 && (mb8Var = mVar3.d1) != null) {
                        mb8Var.d(mVar3.j1);
                    }
                    long n0 = mVar3.n0();
                    if (n0 > 0) {
                        str = n6f.l(mVar3.getMessagesController().b2(Long.valueOf(n0)));
                    } else if (n0 < 0 && (O0 = mVar3.getMessagesController().O0(Long.valueOf(-n0))) != null) {
                        str = O0.title;
                    }
                    long m0 = mVar3.m0();
                    int i13 = z3 ? (z4 || z5) ? R.raw.stars_send : R.raw.stars_topup : R.raw.payment_success;
                    String M0 = z3 ? ki6.M0(z5 ? 2131744545 : z4 ? 2131744553 : 2131744612, null) : null;
                    if (!z3) {
                        a0 = ki6.a0(null, null, 2131746966, mVar3.V0[0], mVar3.u0);
                    } else if (z5) {
                        a0 = ki6.H(',', "StarsGiveawaySentPopupInfo", (int) m0);
                    } else {
                        a0 = ki6.K(z4 ? "StarsGiftSentPopupInfo" : "StarsAcquiredInfo", (int) m0, ',', str);
                    }
                    SpannableStringBuilder X2 = nm.X2(a0);
                    e T = LaunchActivity.T();
                    if (T != null) {
                        u41 b0 = u41.b0(T);
                        if (n0 == 0 || M0 == null || z5) {
                            String str6 = M0;
                            I = str6 != null ? b0.I(i13, str6, X2) : b0.Q(i13, 36, X2);
                        } else {
                            I = b0.L(i13, M0, X2, ki6.M0(2131742998, null), new y57(b, n0));
                        }
                        n41 n41Var = I;
                        n41Var.s = false;
                        n41Var.j = 5000;
                        if (messageArr[0] != null) {
                            e93 e93Var = new e93(mVar3, n41Var, z4, messageArr, (byte) 4);
                            s31 s31Var = n41Var.e;
                            if (s31Var != null) {
                                s31Var.setOnClickListener(e93Var);
                            }
                        }
                        n41Var.k(z5);
                        return;
                    }
                    return;
                }
                return;
            case 28:
                m mVar4 = (m) this.b;
                hfd hfdVar = (hfd) this.c;
                d8f d8fVar = mVar4.h1;
                if (d8fVar != null) {
                    d8fVar.a(hfdVar);
                }
                mVar4.R0(false);
                mVar4.D0 = true;
                mVar4.V0(true, true);
                ry2 ry2Var = mVar4.r;
                if (ry2Var != null) {
                    ry2Var.setVisibility(0);
                }
                r7 r7Var = mVar4.n;
                if (r7Var != null) {
                    r7Var.setEnabled(false);
                    mVar4.n.getContentView().setVisibility(4);
                }
                mVar4.getMessagesController().h4 = new ew2((Object) mVar4, (Object) mVar4.getParentLayout(), (Object) mVar4.getParentActivity(), (byte) 21);
                WebView webView = mVar4.x;
                if (webView != null) {
                    webView.setVisibility(0);
                    WebView webView2 = mVar4.x;
                    String str7 = hfdVar.url;
                    mVar4.y = str7;
                    webView2.loadUrl(str7);
                }
                mVar4.e1 = true;
                mVar4.j1 = 3;
                mb8 mb8Var3 = mVar4.d1;
                if (mb8Var3 != null) {
                    mb8Var3.d(3);
                    return;
                }
                return;
            default:
                uc8 uc8Var = (uc8) this.b;
                ArrayList arrayList7 = (ArrayList) this.c;
                int size8 = arrayList7.size();
                while (i3 < size8) {
                    Object obj4 = arrayList7.get(i3);
                    i3++;
                    gj7 messagesController = uc8Var.getMessagesController();
                    messagesController.D4++;
                    messagesController.E4++;
                    uc8Var.getConnectionsManager().sendRequest((end) obj4, new ld7(messagesController, (byte) 27));
                }
                return;
        }
    }
}
