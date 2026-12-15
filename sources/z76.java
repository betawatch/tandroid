// default package

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.net.Uri;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.os.Bundle;
import android.util.SparseArray;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.google.android.gms.tasks.CancellationTokenSource;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z76 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ z76(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0742 A[Catch: all -> 0x07de, InterruptedException -> 0x0820, TryCatch #4 {InterruptedException -> 0x0820, all -> 0x07de, blocks: (B:134:0x062d, B:136:0x0631, B:138:0x063b, B:139:0x0645, B:141:0x064d, B:143:0x0663, B:145:0x066a, B:148:0x0670, B:151:0x0676, B:153:0x067e, B:155:0x0691, B:157:0x0695, B:158:0x06a4, B:159:0x06aa, B:166:0x06e0, B:167:0x06e2, B:172:0x06eb, B:174:0x06ef, B:176:0x06f8, B:178:0x0703, B:180:0x070b, B:182:0x072a, B:184:0x0739, B:185:0x073e, B:187:0x0742, B:192:0x074e, B:194:0x0759, B:195:0x0760, B:204:0x06b5, B:206:0x06ce, B:214:0x0766, B:216:0x0770, B:219:0x0775, B:221:0x077b, B:225:0x078f, B:230:0x07a4, B:232:0x07a8, B:234:0x07b0, B:227:0x07b7, B:241:0x07ba), top: B:133:0x062d }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        byte[] bArr;
        float sqrt;
        long j;
        byte[] bArr2;
        String nativeSessionPush;
        String nativeSessionPush2;
        VoIPService sharedInstance;
        pg6 pg6Var;
        int i2;
        int i3;
        byte b = 5;
        byte b2 = 12;
        byte b3 = 2;
        byte b4 = 0;
        switch (this.a) {
            case 0:
                u11 u11Var = (u11) this.b;
                de deVar = (de) this.c;
                String str = LaunchActivity.D1;
                if (u11Var != null) {
                    u11Var.b();
                }
                deVar.dismiss();
                return;
            case 1:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                String str2 = (String) this.c;
                String str3 = LaunchActivity.D1;
                if (launchActivity.p0.getFragmentStack().isEmpty()) {
                    return;
                }
                launchActivity.p0.getFragmentStack().get(0).presentFragment(new PremiumPreviewFragment(0, Uri.parse(str2).getQueryParameter("ref")));
                return;
            case 2:
                bb6 bb6Var = (bb6) this.b;
                TLObject tLObject = (TLObject) this.c;
                ArrayList arrayList = bb6Var.Z1;
                dg9 dg9Var = bb6Var.j1;
                if (tLObject != null) {
                    arrayList.clear();
                    arrayList.addAll(((TLRPC.TL_messages_chats) tLObject).chats);
                    bb6Var.z2 = false;
                    bb6Var.A2.b(bb6Var.e2 + 4);
                    int i4 = 0;
                    while (true) {
                        if (i4 >= dg9Var.getChildCount()) {
                            i = 0;
                        } else if (dg9Var.getChildAt(i4) instanceof za6) {
                            i = dg9Var.getChildAt(i4).getTop();
                        } else {
                            i4++;
                        }
                    }
                    bb6Var.s1();
                    if (bb6Var.c2 >= 0 && i != 0) {
                        ((nb6) dg9Var.getLayoutManager()).g1(bb6Var.c2 + 1, i);
                    }
                }
                int max = Math.max(arrayList.size(), bb6Var.D2.e);
                bb6Var.o2.j(max, false);
                bb6Var.o2.setBagePosition(max / bb6Var.D2.f);
                ya6 ya6Var = bb6Var.o2;
                ya6Var.I = true;
                ya6Var.requestLayout();
                return;
            case 3:
                ((bb6) this.b).T0((ch6) this.c, true);
                return;
            case 4:
                uc6 uc6Var = (uc6) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                uc6Var.c();
                if (tLObject2 != null) {
                    uc6Var.a.k0((TL_account.Password) tLObject2);
                    return;
                }
                return;
            case 5:
                uc6 uc6Var2 = (uc6) this.b;
                if (((l95) this.c).f()) {
                    zu2.u(null, 2131742484, uc6.d(), R.raw.error, 36);
                    return;
                } else {
                    uc6Var2.v(new j5d(false), false);
                    return;
                }
            case 6:
                ((FiltersSetupActivity) this.c).d0(((uc6) this.b).a.N());
                return;
            case 7:
                ad6 ad6Var = (ad6) this.b;
                if (ad6Var.Q0 == ((gd6) this.c)) {
                    ad6Var.performLongClick();
                    ad6Var.Q0 = null;
                    ad6Var.O0.e(true);
                    return;
                }
                return;
            case 8:
                ((cd6) this.b).m((nh6) this.c, false);
                return;
            case 9:
                kf6 kf6Var = (kf6) this.b;
                lp3 lp3Var = (lp3) this.c;
                kf6Var.getClass();
                DictationAsr.c0();
                SparseArray sparseArray = new SparseArray();
                int i5 = 0;
                while (kf6Var.d) {
                    try {
                        byte[] readIncomingAudio = NativeInstance.readIncomingAudio();
                        long currentTimeMillis = System.currentTimeMillis();
                        if (readIncomingAudio != null) {
                            ByteBuffer order = ByteBuffer.wrap(readIncomingAudio).order(ByteOrder.LITTLE_ENDIAN);
                            while (true) {
                                char c = '\b';
                                if (order.remaining() >= 8) {
                                    int i6 = order.getInt();
                                    int i7 = order.getInt() << 1;
                                    int position = order.position();
                                    if (i7 <= order.remaining()) {
                                        order.position(position + i7);
                                        if (i6 != 0 || ((sharedInstance = VoIPService.getSharedInstance()) != null && !sharedInstance.isMicMute())) {
                                            jf6 jf6Var = (jf6) sparseArray.get(i6);
                                            if (jf6Var == null) {
                                                jf6Var = new jf6(kf6Var, i6);
                                                long j2 = kf6Var.f;
                                                bArr = readIncomingAudio;
                                                kf6Var.f = j2 + 1;
                                                jf6Var.f = j2;
                                                if (i6 == 0 && kf6Var.c) {
                                                    ExecutorService executorService = DictationLid.a;
                                                    jf6Var.k = lj7.e1().getString("tinylid_lang", null);
                                                }
                                                sparseArray.put(i6, jf6Var);
                                            } else {
                                                bArr = readIncomingAudio;
                                            }
                                            int i8 = i7 / 2;
                                            if (i8 == 0) {
                                                sqrt = 0.0f;
                                            } else {
                                                double d = 0.0d;
                                                int i9 = 0;
                                                while (i9 < i8) {
                                                    int i10 = (i9 << 1) + position;
                                                    double d2 = (short) ((bArr[i10] & 255) | (bArr[i10 + 1] << 8));
                                                    d += d2 * d2;
                                                    i9++;
                                                    c = c;
                                                }
                                                sqrt = (float) Math.sqrt(d / i8);
                                            }
                                            boolean z = sqrt >= 400.0f;
                                            if (z) {
                                                jf6Var.e = currentTimeMillis;
                                            }
                                            if (jf6Var.d == null) {
                                                if (z && i5 < 4) {
                                                    String str4 = jf6Var.k;
                                                    lp3 o0 = str4 != null ? DictationAsr.o0(str4, lp3Var, false) : null;
                                                    if (o0 == null || !DictationAsr.H((jp3) o0.b)) {
                                                        o0 = lp3Var;
                                                    }
                                                    pp3 c2 = pp3.c(o0, jf6Var);
                                                    jf6Var.d = c2;
                                                    if (c2 != null) {
                                                        i5++;
                                                        jf6Var.h = 0;
                                                        jf6Var.g = 0;
                                                        jf6Var.e();
                                                        jf6Var.c(0, jf6Var.c, jf6Var.b);
                                                        pp3 pp3Var = jf6Var.d;
                                                        byte[] bArr3 = jf6Var.b;
                                                        int i11 = jf6Var.c;
                                                        long j3 = pp3Var.c;
                                                        if (j3 != 0) {
                                                            j = 0;
                                                            nativeSessionPush2 = DictationAsr.nativeSessionPush(j3, bArr3, 0, i11);
                                                            pp3Var.b(nativeSessionPush2);
                                                        } else {
                                                            j = 0;
                                                        }
                                                        jf6Var.c = 0;
                                                        if (jf6Var.d == null) {
                                                            bArr2 = bArr;
                                                            jf6Var.d(position, i7, bArr2);
                                                            readIncomingAudio = bArr2;
                                                        }
                                                    }
                                                }
                                                j = 0;
                                                if (jf6Var.d == null) {
                                                }
                                            } else {
                                                j = 0;
                                            }
                                            bArr2 = bArr;
                                            jf6Var.c(position, i7, bArr2);
                                            pp3 pp3Var2 = jf6Var.d;
                                            long j4 = pp3Var2.c;
                                            if (j4 != j) {
                                                nativeSessionPush = DictationAsr.nativeSessionPush(j4, bArr2, position, i7);
                                                pp3Var2.b(nativeSessionPush);
                                            }
                                            jf6Var.a();
                                            readIncomingAudio = bArr2;
                                        }
                                    }
                                }
                            }
                        }
                        while (true) {
                            Runnable runnable = (Runnable) kf6Var.b.poll();
                            if (runnable != null) {
                                runnable.run();
                            } else {
                                for (int i12 = 0; i12 < sparseArray.size(); i12++) {
                                    jf6 jf6Var2 = (jf6) sparseArray.valueAt(i12);
                                    long j5 = currentTimeMillis - jf6Var2.e;
                                    pp3 pp3Var3 = jf6Var2.d;
                                    if (pp3Var3 != null) {
                                        if (j5 > 6000) {
                                            pp3Var3.a();
                                            jf6Var2.d = null;
                                            i5--;
                                            jf6Var2.b();
                                            jf6Var2.e();
                                        } else if (j5 > 1600 && jf6Var2.i && !jf6Var2.j.isEmpty()) {
                                            jf6Var2.b();
                                            jf6Var2.g = jf6Var2.h;
                                        }
                                    }
                                }
                                Thread.sleep(60L);
                            }
                        }
                    } catch (InterruptedException unused) {
                        for (int i13 = 0; i13 < sparseArray.size(); i13++) {
                            jf6 jf6Var3 = (jf6) sparseArray.valueAt(i13);
                            pp3 pp3Var4 = jf6Var3.d;
                            if (pp3Var4 != null) {
                                pp3Var4.a();
                                jf6Var3.d = null;
                            }
                            jf6Var3.b();
                        }
                        return;
                    } catch (Throwable th) {
                        try {
                            bg4.e("Dictation: live captions", th);
                            for (int i14 = 0; i14 < sparseArray.size(); i14++) {
                                jf6 jf6Var4 = (jf6) sparseArray.valueAt(i14);
                                pp3 pp3Var5 = jf6Var4.d;
                                if (pp3Var5 != null) {
                                    pp3Var5.a();
                                    jf6Var4.d = null;
                                }
                                jf6Var4.b();
                            }
                            return;
                        } catch (Throwable th2) {
                            for (int i15 = 0; i15 < sparseArray.size(); i15++) {
                                jf6 jf6Var5 = (jf6) sparseArray.valueAt(i15);
                                pp3 pp3Var6 = jf6Var5.d;
                                if (pp3Var6 != null) {
                                    pp3Var6.a();
                                    jf6Var5.d = null;
                                }
                                jf6Var5.b();
                            }
                            throw th2;
                        }
                    }
                }
                for (int i16 = 0; i16 < sparseArray.size(); i16++) {
                    jf6 jf6Var6 = (jf6) sparseArray.valueAt(i16);
                    pp3 pp3Var7 = jf6Var6.d;
                    if (pp3Var7 != null) {
                        pp3Var7.a();
                        jf6Var6.d = null;
                    }
                    jf6Var6.b();
                }
                return;
            case 10:
                ((nmb) this.b).L(ProfileActivity.b3(((fg6) this.c).c));
                return;
            case 11:
                sd8 sd8Var = (sd8) this.b;
                bm.g(((ag6) this.c).w);
                if (bm.F3()) {
                    Toast.makeText(sd8Var.getContext(), hi6.M0(2131743750, null), 0).show();
                    return;
                }
                return;
            case 12:
                sd8 sd8Var2 = (sd8) this.b;
                fg6 fg6Var = (fg6) this.c;
                long j6 = fg6Var.c;
                ef8 ef8Var = sd8Var2.j0;
                if (j6 != dlc.h(ef8Var.d2).e() && ((pg6Var = sd8Var2.i0.B0) == null || j6 != si3.n(pg6Var.l()))) {
                    if (ef8Var.o3 != null) {
                        for (int i17 = 0; i17 < ef8Var.o3.peers.size(); i17++) {
                            if (j6 != si3.n(ef8Var.o3.peers.get(i17).peer)) {
                            }
                        }
                    }
                    Context context = sd8Var2.getContext();
                    long j7 = fg6Var.c;
                    zp0 zp0Var = new zp0(sd8Var2, fg6Var, b);
                    r83 r83Var = new r83(b3);
                    vy0 vy0Var = new vy0(1, (yxb) r83Var, context, false);
                    vy0Var.G();
                    LinearLayout i18 = ps9.i(context, 1);
                    TextView textView = new TextView(context);
                    textView.setTextSize(1, 20.0f);
                    ezb.X(textView, cyb.d5, r83Var);
                    textView.setTypeface(bm.o());
                    textView.setText(hi6.M0(2131751455, null));
                    i18.addView(textView, h3f.k(22.0f, 12.0f, 22.0f, 0.0f, -1, -2));
                    vl5 vl5Var = new vl5(context, r83Var);
                    vl5Var.setText(hi6.M0(2131751552, null));
                    i18.addView(vl5Var, h3f.k(0.0f, 0.0f, 0.0f, 4.0f, -1, -2));
                    dj2 dj2Var = new dj2(context, 4, 21, true, r83Var);
                    yi2 checkBoxRound = dj2Var.getCheckBoxRound();
                    int i19 = cyb.P6;
                    int i20 = cyb.a7;
                    int i21 = cyb.e7;
                    checkBoxRound.b(i19, i20, i21);
                    dj2Var.e(hi6.M0(2131751461, null), null, false, true, false);
                    dj2Var.setOnClickListener(new le(dj2Var, b3));
                    int i22 = cyb.c6;
                    wv9 c0 = cyb.c0(cyb.u0(i22, r83Var), 2, -1);
                    azb M = ezb.M(i22);
                    dj2Var.setBackground(c0);
                    ezb.j(dj2Var, c0, null, M, r83Var);
                    i18.addView(dj2Var, h3f.o(-1, -2));
                    dj2 dj2Var2 = new dj2(context, 4, 21, true, r83Var);
                    dj2Var2.getCheckBoxRound().b(i19, i20, i21);
                    dj2Var2.e(hi6.a0(null, null, 2131751546, si3.k(dlc.t0, j7)), null, false, true, false);
                    dj2Var2.setOnClickListener(new le(dj2Var2, (byte) 3));
                    wv9 c02 = cyb.c0(cyb.u0(i22, r83Var), 2, -1);
                    azb M2 = ezb.M(i22);
                    dj2Var2.setBackground(c02);
                    ezb.j(dj2Var2, c02, null, M2, r83Var);
                    i18.addView(dj2Var2, h3f.o(-1, -2));
                    dj2 dj2Var3 = new dj2(context, 4, 21, true, r83Var);
                    dj2Var3.getCheckBoxRound().b(i19, i20, i21);
                    dj2Var3.e(hi6.a0(null, null, 2131751527, si3.k(dlc.t0, j7)), null, false, false, false);
                    dj2Var3.setOnClickListener(new le(dj2Var3, (byte) 4));
                    wv9 c03 = cyb.c0(cyb.u0(i22, r83Var), 2, -1);
                    azb M3 = ezb.M(i22);
                    dj2Var3.setBackground(c03);
                    ezb.j(dj2Var3, c03, null, M3, r83Var);
                    i18.addView(dj2Var3, h3f.o(-1, -2));
                    mvb mvbVar = new mvb(context, r83Var);
                    mvbVar.setBackgroundColor(-16777216);
                    mvbVar.setFixedSize(12);
                    i18.addView(mvbVar, h3f.o(-1, -2));
                    FrameLayout frameLayout = new FrameLayout(context);
                    o61 o61Var = new o61(r83Var, context, true);
                    o61Var.i(hi6.M0(2131751472, null), false, true);
                    o61Var.setOnClickListener(new hi(dj2Var, dj2Var2, dj2Var3, zp0Var, vy0Var, (byte) 9));
                    frameLayout.addView(o61Var, h3f.d(-1, 48.0f, rv7.D1, 16.0f, 16.0f, 16.0f, 16.0f));
                    i18.addView(frameLayout, h3f.o(-1, -2));
                    vy0Var.N = i18;
                    vy0Var.show();
                    return;
                }
                TL_phone.deleteGroupCallMessages deletegroupcallmessages = new TL_phone.deleteGroupCallMessages();
                deletegroupcallmessages.call = sd8Var2.P;
                deletegroupcallmessages.messages.add(Integer.valueOf(fg6Var.a));
                ConnectionsManager.getInstance(sd8Var2.O).sendRequest(deletegroupcallmessages, null);
                sd8Var2.b(fg6Var.a);
                return;
            case 13:
                pg6 pg6Var2 = (pg6) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                int size = arrayList2.size();
                int i23 = 0;
                while (i23 < size) {
                    Object obj = arrayList2.get(i23);
                    i23++;
                    TL_update.TL_updateGroupCallMessage tL_updateGroupCallMessage = (TL_update.TL_updateGroupCallMessage) obj;
                    rv7.f(pg6Var2.e).k(rv7.I2, Long.valueOf(tL_updateGroupCallMessage.call.id), tL_updateGroupCallMessage, Boolean.TRUE);
                }
                return;
            case 14:
                nj6 nj6Var = (nj6) this.b;
                GLSurfaceView gLSurfaceView = (GLSurfaceView) this.c;
                if (gLSurfaceView.getWidth() == 0 || gLSurfaceView.getHeight() == 0) {
                    return;
                }
                ByteBuffer allocateDirect = ByteBuffer.allocateDirect((gLSurfaceView.getHeight() * gLSurfaceView.getWidth()) << 2);
                GLES20.glReadPixels(0, 0, gLSurfaceView.getWidth(), gLSurfaceView.getHeight(), 6408, 5121, allocateDirect);
                Bitmap createBitmap = Bitmap.createBitmap(gLSurfaceView.getWidth(), gLSurfaceView.getHeight(), Bitmap.Config.ARGB_8888);
                createBitmap.copyPixelsFromBuffer(allocateDirect);
                Matrix matrix = new Matrix();
                matrix.preScale(1.0f, -1.0f);
                Bitmap createBitmap2 = Bitmap.createBitmap(createBitmap, 0, 0, createBitmap.getWidth(), createBitmap.getHeight(), matrix, false);
                createBitmap.recycle();
                bm.f3(new rz5(nj6Var, createBitmap2, gLSurfaceView, (byte) 18));
                return;
            case 15:
                nj6 nj6Var2 = (nj6) this.b;
                ak6 ak6Var = (ak6) this.c;
                nj6Var2.c.setImageResource(R.drawable.msg_location_alert2);
                nj6Var2.i0(ak6Var.f);
                nj6Var2.y = false;
                return;
            case 16:
                ((EditText) this.b).removeTextChangedListener((b00) this.c);
                return;
            case 17:
                xl6 xl6Var = (xl6) this.b;
                Runnable runnable2 = (Runnable) this.c;
                vl6 vl6Var = xl6Var.a;
                int i24 = 0;
                while (true) {
                    zm2[] zm2VarArr = vl6Var.f;
                    if (i24 >= zm2VarArr.length) {
                        runnable2.run();
                        vl6Var.e = false;
                        return;
                    } else {
                        zm2VarArr[i24].E(0.0f);
                        i24++;
                    }
                }
            case 18:
                fm6 fm6Var = (fm6) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                ko6 ko6Var = fm6Var.E;
                ko6Var.z1(false, false);
                bm.w1(fm6Var.a);
                ko6Var.D1((TLRPC.TL_auth_authorization) tLObject3, false);
                return;
            case 19:
                fm6 fm6Var2 = (fm6) this.b;
                String str5 = (String) this.c;
                TLRPC.PasswordKdfAlgo passwordKdfAlgo = fm6Var2.n.current_algo;
                boolean z2 = passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow;
                byte[] c3 = z2 ? b1a.c(bm.j1(str5), (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo) : null;
                dm6 dm6Var = new dm6(fm6Var2, b3);
                if (z2) {
                    TL_account.Password password = fm6Var2.n;
                    TLRPC.TL_inputCheckPasswordSRP d3 = b1a.d(c3, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
                    if (d3 == null) {
                        TLRPC.TL_error tL_error = new TLRPC.TL_error();
                        tL_error.text = "PASSWORD_HASH_INVALID";
                        dm6Var.run(null, tL_error);
                        return;
                    } else {
                        TLRPC.TL_auth_checkPassword tL_auth_checkPassword = new TLRPC.TL_auth_checkPassword();
                        tL_auth_checkPassword.password = d3;
                        i2 = ((e) fm6Var2.E).currentAccount;
                        ConnectionsManager.getInstance(i2).sendRequest(tL_auth_checkPassword, dm6Var, 10);
                        return;
                    }
                }
                return;
            case 20:
                xm6 xm6Var = (xm6) this.b;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) this.c;
                xm6Var.Q.z1(false, false);
                bm.w1(xm6Var.Q.fragmentView.findFocus());
                xm6Var.Q.D1((TLRPC.TL_auth_authorization) auth_authorization, true);
                TLRPC.FileLocation fileLocation = xm6Var.P;
                if (fileLocation != null) {
                    Utilities.f.b(new z76(xm6Var, fileLocation, (byte) 21));
                    return;
                }
                return;
            case 21:
                xm6 xm6Var2 = (xm6) this.b;
                TLRPC.FileLocation fileLocation2 = (TLRPC.FileLocation) this.c;
                i3 = ((e) xm6Var2.Q).currentAccount;
                lj7 s1 = lj7.s1(i3);
                if (fileLocation2 != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(wf4.A(4));
                    sb.append("/");
                    sb.append(fileLocation2.volume_id);
                    sb.append("_");
                    s1.I2 = ps9.k(sb, fileLocation2.local_id, ".jpg");
                    s1.getFileLoader().j0(false, 16777216, s1.I2, true);
                    return;
                }
                return;
            case 22:
                ym6 ym6Var = (ym6) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                ko6 ko6Var2 = ym6Var.H;
                ko6Var2.z1(false, true);
                if (tL_error2 != null) {
                    if (tL_error2.text.equals("2FA_RECENT_CONFIRM")) {
                        ko6Var2.A1(hi6.M0(2131745710, null), hi6.M0(2131745754, "ResetAccountCancelledAlert"));
                        return;
                    } else {
                        ko6Var2.A1(hi6.M0(2131745710, null), tL_error2.text);
                        return;
                    }
                }
                if (ym6Var.r == null || ym6Var.s == null || ym6Var.w == null) {
                    ko6Var2.L1(0, true, null, true);
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putString("phoneFormated", ym6Var.r);
                bundle.putString("phoneHash", ym6Var.s);
                bundle.putString("code", ym6Var.w);
                ko6Var2.L1(5, true, bundle, false);
                return;
            case 23:
                on6 on6Var = (on6) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder((Activity) this.c);
                alertDialog$Builder.a.S = hi6.M0(2131752554, null);
                alertDialog$Builder.a.U = hi6.a0("CancelLinkSuccess", null, 2131752555, j4c.k(new StringBuilder("+"), on6Var.b, vf8.g()));
                alertDialog$Builder.j(hi6.M0(2131752000, null), null);
                alertDialog$Builder.a.setOnDismissListener(new jn6(on6Var, b4));
                alertDialog$Builder.o();
                return;
            case 24:
                ((on6) this.b).h0 = ((TLRPC.TL_error) this.c).text;
                return;
            case 25:
                ((on6) this.b).v0.D1((TLRPC.TL_auth_authorization) ((TLObject) this.c), false);
                return;
            case 26:
                on6 on6Var2 = (on6) this.b;
                Runnable runnable3 = (Runnable) this.c;
                lm2 lm2Var = on6Var2.f;
                int i25 = 0;
                while (true) {
                    zm2[] zm2VarArr2 = lm2Var.f;
                    if (i25 >= zm2VarArr2.length) {
                        runnable3.run();
                        lm2Var.e = false;
                        return;
                    } else {
                        zm2VarArr2[i25].E(0.0f);
                        i25++;
                    }
                }
            case 27:
                ((bi3) this.b).a((String) this.c);
                return;
            case 28:
                jo6 jo6Var = (jo6) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                ko6 ko6Var3 = jo6Var.h0;
                SharedPreferences e1 = lj7.e1();
                if (!e1.getBoolean("firstloginshow", true) && !ko6Var3.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE")) {
                    ko6Var3.f0++;
                    try {
                        ko6Var3.getParentActivity().requestPermissions((String[]) arrayList3.toArray(new String[0]), 7);
                        return;
                    } catch (Exception e) {
                        bg4.g(e, true);
                        ko6Var3.G1();
                        return;
                    }
                }
                e1.edit().putBoolean("firstloginshow", false).commit();
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(ko6Var3.getParentActivity());
                int i26 = cyb.F5;
                alertDialog$Builder2.l(R.raw.incoming_calls, 46, cyb.v0(null, i26, false), null);
                alertDialog$Builder2.m(i26, null);
                alertDialog$Builder2.j(hi6.M0(2131751730, "Continue"), null);
                String M0 = hi6.M0(2131754263, "AllowFillNumber");
                de deVar2 = alertDialog$Builder2.a;
                deVar2.U = M0;
                ko6Var3.n = ko6Var3.showDialog(deVar2, true, null);
                ko6Var3.d0 = true;
                return;
            default:
                jo6 jo6Var2 = (jo6) this.b;
                CancellationTokenSource cancellationTokenSource = (CancellationTokenSource) this.c;
                if (jo6Var2.o()) {
                    de deVar3 = new de(3, null, jo6Var2.getContext());
                    deVar3.setOnCancelListener(new lt0(cancellationTokenSource, b2));
                    deVar3.show();
                    jo6Var2.c0 = deVar3;
                    return;
                }
                return;
        }
    }
}
