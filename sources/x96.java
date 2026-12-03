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
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import org.telegram.messenger.MediaController;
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
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class x96 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ x96(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:213:0x07e6 A[Catch: all -> 0x0881, InterruptedException -> 0x08c3, TryCatch #4 {InterruptedException -> 0x08c3, all -> 0x0881, blocks: (B:161:0x06c6, B:163:0x06ca, B:165:0x06d4, B:166:0x06de, B:168:0x06e6, B:170:0x06fc, B:172:0x0703, B:175:0x0709, B:178:0x070f, B:180:0x0717, B:182:0x072d, B:184:0x0731, B:185:0x073f, B:186:0x0748, B:193:0x078a, B:194:0x078c, B:199:0x0795, B:201:0x0799, B:203:0x07a2, B:205:0x07ad, B:207:0x07b5, B:209:0x07d4, B:210:0x07dc, B:211:0x07e2, B:213:0x07e6, B:217:0x07ec, B:219:0x07f7, B:220:0x07fe, B:228:0x0755, B:230:0x0773, B:238:0x0806, B:240:0x0810, B:243:0x0816, B:245:0x081c, B:249:0x0830, B:254:0x0845, B:256:0x0849, B:258:0x0851, B:251:0x0858, B:265:0x085b), top: B:160:0x06c6 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        ByteBuffer byteBuffer;
        float sqrt;
        long j;
        String nativeSessionPush;
        String nativeSessionPush2;
        VoIPService sharedInstance;
        xd6 xd6Var;
        int i2;
        int i3;
        de7 de7Var;
        byte b = 16;
        byte b2 = 5;
        byte b3 = 12;
        byte b4 = 10;
        byte b5 = 2;
        String str = null;
        byte b6 = 0;
        switch (this.a) {
            case 0:
                ca6 ca6Var = (ca6) this.b;
                TLObject tLObject = (TLObject) this.c;
                ca6Var.c();
                if (tLObject != null) {
                    ca6Var.a.k0((TL_account.Password) tLObject);
                    return;
                }
                return;
            case 1:
                ((FiltersSetupActivity) this.c).c0(((ca6) this.b).a.N());
                return;
            case 2:
                ia6 ia6Var = (ia6) this.b;
                if (ia6Var.P0 == ((oa6) this.c)) {
                    ia6Var.performLongClick();
                    ia6Var.P0 = null;
                    ia6Var.N0.e(true);
                    return;
                }
                return;
            case 3:
                ((ka6) this.b).m((ve6) this.c, false);
                return;
            case 4:
                tc6 tc6Var = (tc6) this.b;
                no3 no3Var = (no3) this.c;
                tc6Var.getClass();
                DictationAsr.V();
                SparseArray sparseArray = new SparseArray();
                int i4 = 0;
                while (tc6Var.d) {
                    try {
                        byte[] readIncomingAudio = NativeInstance.readIncomingAudio();
                        long currentTimeMillis = System.currentTimeMillis();
                        if (readIncomingAudio != null) {
                            ByteBuffer order = ByteBuffer.wrap(readIncomingAudio).order(ByteOrder.LITTLE_ENDIAN);
                            while (order.remaining() >= 8) {
                                int i5 = order.getInt();
                                int i6 = order.getInt() << 1;
                                int position = order.position();
                                if (i6 <= order.remaining()) {
                                    order.position(position + i6);
                                    if (i5 != 0 || ((sharedInstance = VoIPService.getSharedInstance()) != null && !sharedInstance.isMicMute())) {
                                        sc6 sc6Var = (sc6) sparseArray.get(i5);
                                        if (sc6Var == null) {
                                            sc6Var = new sc6(tc6Var, i5);
                                            i = i6;
                                            long j2 = tc6Var.f;
                                            tc6Var.f = j2 + 1;
                                            sc6Var.f = j2;
                                            if (i5 == 0 && tc6Var.c) {
                                                ExecutorService executorService = DictationLid.a;
                                                sc6Var.k = zg7.e1().getString("tinylid_lang", str);
                                            }
                                            sparseArray.put(i5, sc6Var);
                                        } else {
                                            i = i6;
                                        }
                                        int i7 = i / 2;
                                        if (i7 == 0) {
                                            byteBuffer = order;
                                            sqrt = 0.0f;
                                        } else {
                                            double d = 0.0d;
                                            int i8 = 0;
                                            while (i8 < i7) {
                                                int i9 = position + (i8 << 1);
                                                short s = (short) ((readIncomingAudio[i9] & 255) | (readIncomingAudio[i9 + 1] << 8));
                                                ByteBuffer byteBuffer2 = order;
                                                double d2 = s;
                                                d = (d2 * d2) + d;
                                                i8++;
                                                order = byteBuffer2;
                                            }
                                            byteBuffer = order;
                                            sqrt = (float) Math.sqrt(d / i7);
                                        }
                                        boolean z = sqrt >= 400.0f;
                                        if (z) {
                                            sc6Var.e = currentTimeMillis;
                                        }
                                        if (sc6Var.d == null) {
                                            if (z && i4 < 4) {
                                                String str2 = sc6Var.k;
                                                no3 f0 = str2 != null ? DictationAsr.f0(str2, no3Var, false) : null;
                                                if (f0 == null || !DictationAsr.D((lo3) f0.b)) {
                                                    f0 = no3Var;
                                                }
                                                ro3 c = ro3.c(f0, sc6Var);
                                                sc6Var.d = c;
                                                if (c != null) {
                                                    i4++;
                                                    sc6Var.h = 0;
                                                    sc6Var.g = 0;
                                                    sc6Var.e();
                                                    sc6Var.c(0, sc6Var.c, sc6Var.b);
                                                    ro3 ro3Var = sc6Var.d;
                                                    byte[] bArr = sc6Var.b;
                                                    int i10 = sc6Var.c;
                                                    j = 0;
                                                    long j3 = ro3Var.c;
                                                    if (j3 != 0) {
                                                        nativeSessionPush2 = DictationAsr.nativeSessionPush(j3, bArr, 0, i10);
                                                        ro3Var.b(nativeSessionPush2);
                                                    }
                                                    sc6Var.c = 0;
                                                    if (sc6Var.d == null) {
                                                        sc6Var.d(position, i, readIncomingAudio);
                                                        order = byteBuffer;
                                                        str = null;
                                                    }
                                                }
                                            }
                                            j = 0;
                                            if (sc6Var.d == null) {
                                            }
                                        } else {
                                            j = 0;
                                        }
                                        sc6Var.c(position, i, readIncomingAudio);
                                        ro3 ro3Var2 = sc6Var.d;
                                        long j4 = ro3Var2.c;
                                        if (j4 != j) {
                                            nativeSessionPush = DictationAsr.nativeSessionPush(j4, readIncomingAudio, position, i);
                                            ro3Var2.b(nativeSessionPush);
                                        }
                                        sc6Var.a();
                                        order = byteBuffer;
                                        str = null;
                                    }
                                }
                            }
                        }
                        while (true) {
                            Runnable runnable = (Runnable) tc6Var.b.poll();
                            if (runnable != null) {
                                runnable.run();
                            } else {
                                int i11 = i4;
                                for (int i12 = 0; i12 < sparseArray.size(); i12++) {
                                    sc6 sc6Var2 = (sc6) sparseArray.valueAt(i12);
                                    long j5 = currentTimeMillis - sc6Var2.e;
                                    ro3 ro3Var3 = sc6Var2.d;
                                    if (ro3Var3 != null) {
                                        if (j5 > 6000) {
                                            ro3Var3.a();
                                            sc6Var2.d = null;
                                            i11--;
                                            sc6Var2.b();
                                            sc6Var2.e();
                                        } else if (j5 > 1600 && sc6Var2.i && !sc6Var2.j.isEmpty()) {
                                            sc6Var2.b();
                                            sc6Var2.g = sc6Var2.h;
                                        }
                                    }
                                }
                                Thread.sleep(60L);
                                i4 = i11;
                                str = null;
                            }
                        }
                    } catch (InterruptedException unused) {
                        for (int i13 = 0; i13 < sparseArray.size(); i13++) {
                            sc6 sc6Var3 = (sc6) sparseArray.valueAt(i13);
                            ro3 ro3Var4 = sc6Var3.d;
                            if (ro3Var4 != null) {
                                ro3Var4.a();
                                sc6Var3.d = null;
                            }
                            sc6Var3.b();
                        }
                        return;
                    } catch (Throwable th) {
                        try {
                            ve4.e("Dictation: live captions", th);
                            for (int i14 = 0; i14 < sparseArray.size(); i14++) {
                                sc6 sc6Var4 = (sc6) sparseArray.valueAt(i14);
                                ro3 ro3Var5 = sc6Var4.d;
                                if (ro3Var5 != null) {
                                    ro3Var5.a();
                                    sc6Var4.d = null;
                                }
                                sc6Var4.b();
                            }
                            return;
                        } catch (Throwable th2) {
                            for (int i15 = 0; i15 < sparseArray.size(); i15++) {
                                sc6 sc6Var5 = (sc6) sparseArray.valueAt(i15);
                                ro3 ro3Var6 = sc6Var5.d;
                                if (ro3Var6 != null) {
                                    ro3Var6.a();
                                    sc6Var5.d = null;
                                }
                                sc6Var5.b();
                            }
                            throw th2;
                        }
                    }
                }
                for (int i16 = 0; i16 < sparseArray.size(); i16++) {
                    sc6 sc6Var6 = (sc6) sparseArray.valueAt(i16);
                    ro3 ro3Var7 = sc6Var6.d;
                    if (ro3Var7 != null) {
                        ro3Var7.a();
                        sc6Var6.d = null;
                    }
                    sc6Var6.b();
                }
                return;
            case 5:
                ((hib) this.b).L(ProfileActivity.Q2(((nd6) this.c).c));
                return;
            case 6:
                ba8 ba8Var = (ba8) this.b;
                ol.g(((id6) this.c).w);
                if (ol.D3()) {
                    Toast.makeText(ba8Var.getContext(), pf6.M0(2131743833, null), 0).show();
                    return;
                }
                return;
            case 7:
                ba8 ba8Var2 = (ba8) this.b;
                nd6 nd6Var = (nd6) this.c;
                long j6 = nd6Var.c;
                ob8 ob8Var = ba8Var2.j0;
                if (j6 != ygc.h(ob8Var.w2).e() && ((xd6Var = ba8Var2.i0.B0) == null || j6 != uh3.n(xd6Var.l()))) {
                    if (ob8Var.H3 != null) {
                        for (int i17 = 0; i17 < ob8Var.H3.peers.size(); i17++) {
                            if (j6 != uh3.n(ob8Var.H3.peers.get(i17).peer)) {
                            }
                        }
                    }
                    Context context = ba8Var2.getContext();
                    long j7 = nd6Var.c;
                    np0 np0Var = new np0(ba8Var2, nd6Var, b2);
                    v73 v73Var = new v73(b5);
                    ky0 ky0Var = new ky0(1, (stb) v73Var, context, false);
                    ky0Var.F();
                    LinearLayout j8 = dn9.j(context, 1);
                    TextView textView = new TextView(context);
                    textView.setTextSize(1, 20.0f);
                    vub.X(textView, xtb.j5, v73Var);
                    textView.setTypeface(ol.o());
                    textView.setText(pf6.M0(2131751453, null));
                    j8.addView(textView, tye.k(22.0f, 12.0f, 22.0f, 0.0f, -1, -2));
                    gj5 gj5Var = new gj5(context, v73Var);
                    gj5Var.setText(pf6.M0(2131751550, null));
                    j8.addView(gj5Var, tye.k(0.0f, 0.0f, 0.0f, 4.0f, -1, -2));
                    ii2 ii2Var = new ii2(context, 4, 21, true, v73Var);
                    di2 checkBoxRound = ii2Var.getCheckBoxRound();
                    int i18 = xtb.V6;
                    int i19 = xtb.g7;
                    int i20 = xtb.k7;
                    checkBoxRound.b(i18, i19, i20);
                    ii2Var.e(pf6.M0(2131751459, null), null, false, true, false);
                    ii2Var.setOnClickListener(new xd(ii2Var, b5));
                    int i21 = xtb.i6;
                    eg0 f02 = xtb.f0(xtb.v0(i21, v73Var), 2, -1);
                    rub M = vub.M(i21);
                    ii2Var.setBackground(f02);
                    vub.j(ii2Var, f02, null, M, v73Var);
                    j8.addView(ii2Var, tye.o(-1, -2));
                    ii2 ii2Var2 = new ii2(context, 4, 21, true, v73Var);
                    ii2Var2.getCheckBoxRound().b(i18, i19, i20);
                    ii2Var2.e(pf6.a0(null, null, 2131751544, uh3.k(ygc.t0, j7)), null, false, true, false);
                    ii2Var2.setOnClickListener(new xd(ii2Var2, (byte) 3));
                    eg0 f03 = xtb.f0(xtb.v0(i21, v73Var), 2, -1);
                    rub M2 = vub.M(i21);
                    ii2Var2.setBackground(f03);
                    vub.j(ii2Var2, f03, null, M2, v73Var);
                    j8.addView(ii2Var2, tye.o(-1, -2));
                    ii2 ii2Var3 = new ii2(context, 4, 21, true, v73Var);
                    ii2Var3.getCheckBoxRound().b(i18, i19, i20);
                    ii2Var3.e(pf6.a0(null, null, 2131751525, uh3.k(ygc.t0, j7)), null, false, false, false);
                    ii2Var3.setOnClickListener(new xd(ii2Var3, (byte) 4));
                    eg0 f04 = xtb.f0(xtb.v0(i21, v73Var), 2, -1);
                    rub M3 = vub.M(i21);
                    ii2Var3.setBackground(f04);
                    vub.j(ii2Var3, f04, null, M3, v73Var);
                    j8.addView(ii2Var3, tye.o(-1, -2));
                    grb grbVar = new grb(context, v73Var);
                    grbVar.setBackgroundColor(-16777216);
                    grbVar.setFixedSize(12);
                    j8.addView(grbVar, tye.o(-1, -2));
                    FrameLayout frameLayout = new FrameLayout(context);
                    a61 a61Var = new a61(v73Var, context, true);
                    a61Var.i(pf6.M0(2131751470, null), false, true);
                    a61Var.setOnClickListener(new uh(ii2Var, ii2Var2, ii2Var3, np0Var, ky0Var, (byte) 8));
                    frameLayout.addView(a61Var, tye.d(-1, 48.0f, es7.D1, 16.0f, 16.0f, 16.0f, 16.0f));
                    j8.addView(frameLayout, tye.o(-1, -2));
                    ky0Var.N = j8;
                    ky0Var.show();
                    return;
                }
                TL_phone.deleteGroupCallMessages deletegroupcallmessages = new TL_phone.deleteGroupCallMessages();
                deletegroupcallmessages.call = ba8Var2.P;
                deletegroupcallmessages.messages.add(Integer.valueOf(nd6Var.a));
                ConnectionsManager.getInstance(ba8Var2.O).sendRequest(deletegroupcallmessages, null);
                ba8Var2.b(nd6Var.a);
                return;
            case 8:
                xd6 xd6Var2 = (xd6) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                int size = arrayList.size();
                int i22 = 0;
                while (i22 < size) {
                    Object obj = arrayList.get(i22);
                    i22++;
                    TL_update.TL_updateGroupCallMessage tL_updateGroupCallMessage = (TL_update.TL_updateGroupCallMessage) obj;
                    es7.f(xd6Var2.e).k(es7.G2, Long.valueOf(tL_updateGroupCallMessage.call.id), tL_updateGroupCallMessage, Boolean.TRUE);
                }
                return;
            case 9:
                vg6 vg6Var = (vg6) this.b;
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
                ol.d3(new pw5(vg6Var, createBitmap2, gLSurfaceView, b));
                return;
            case 10:
                vg6 vg6Var2 = (vg6) this.b;
                ih6 ih6Var = (ih6) this.c;
                vg6Var2.c.setImageResource(R.drawable.msg_location_alert2);
                vg6Var2.h0(ih6Var.f);
                vg6Var2.y = false;
                return;
            case 11:
                ((EditText) this.b).removeTextChangedListener((pz) this.c);
                return;
            case 12:
                fj6 fj6Var = (fj6) this.b;
                Runnable runnable2 = (Runnable) this.c;
                dj6 dj6Var = fj6Var.a;
                int i23 = 0;
                while (true) {
                    em2[] em2VarArr = dj6Var.f;
                    if (i23 >= em2VarArr.length) {
                        runnable2.run();
                        dj6Var.e = false;
                        return;
                    } else {
                        em2VarArr[i23].E(0.0f);
                        i23++;
                    }
                }
            case 13:
                nj6 nj6Var = (nj6) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                sl6 sl6Var = nj6Var.E;
                sl6Var.y1(false, false);
                ol.u1(nj6Var.a);
                sl6Var.C1((TLRPC.TL_auth_authorization) tLObject2, false);
                return;
            case 14:
                nj6 nj6Var2 = (nj6) this.b;
                String str3 = (String) this.c;
                TLRPC.PasswordKdfAlgo passwordKdfAlgo = nj6Var2.n.current_algo;
                boolean z2 = passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow;
                byte[] c2 = z2 ? ox9.c(ol.h1(str3), (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo) : null;
                lj6 lj6Var = new lj6(nj6Var2, b5);
                if (z2) {
                    TL_account.Password password = nj6Var2.n;
                    TLRPC.TL_inputCheckPasswordSRP d3 = ox9.d(c2, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
                    if (d3 == null) {
                        TLRPC.TL_error tL_error = new TLRPC.TL_error();
                        tL_error.text = "PASSWORD_HASH_INVALID";
                        lj6Var.run(null, tL_error);
                        return;
                    } else {
                        TLRPC.TL_auth_checkPassword tL_auth_checkPassword = new TLRPC.TL_auth_checkPassword();
                        tL_auth_checkPassword.password = d3;
                        i2 = ((e) nj6Var2.E).currentAccount;
                        ConnectionsManager.getInstance(i2).sendRequest(tL_auth_checkPassword, lj6Var, 10);
                        return;
                    }
                }
                return;
            case 15:
                ek6 ek6Var = (ek6) this.b;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) this.c;
                ek6Var.Q.y1(false, false);
                ol.u1(ek6Var.Q.fragmentView.findFocus());
                ek6Var.Q.C1((TLRPC.TL_auth_authorization) auth_authorization, true);
                TLRPC.FileLocation fileLocation = ek6Var.P;
                if (fileLocation != null) {
                    Utilities.f.c(new x96(ek6Var, fileLocation, b));
                    return;
                }
                return;
            case 16:
                ek6 ek6Var2 = (ek6) this.b;
                TLRPC.FileLocation fileLocation2 = (TLRPC.FileLocation) this.c;
                i3 = ((e) ek6Var2.Q).currentAccount;
                zg7 s1 = zg7.s1(i3);
                if (fileLocation2 != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(qe4.A(4));
                    sb.append("/");
                    sb.append(fileLocation2.volume_id);
                    sb.append("_");
                    s1.G2 = dn9.l(sb, fileLocation2.local_id, ".jpg");
                    s1.getFileLoader().j0(false, 16777216, s1.G2, true);
                    return;
                }
                return;
            case 17:
                fk6 fk6Var = (fk6) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                sl6 sl6Var2 = fk6Var.H;
                sl6Var2.y1(false, true);
                if (tL_error2 != null) {
                    if (tL_error2.text.equals("2FA_RECENT_CONFIRM")) {
                        sl6Var2.z1(pf6.M0(2131745785, null), pf6.M0(2131745829, "ResetAccountCancelledAlert"));
                        return;
                    } else {
                        sl6Var2.z1(pf6.M0(2131745785, null), tL_error2.text);
                        return;
                    }
                }
                if (fk6Var.r == null || fk6Var.s == null || fk6Var.w == null) {
                    sl6Var2.J1(0, true, null, true);
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putString("phoneFormated", fk6Var.r);
                bundle.putString("phoneHash", fk6Var.s);
                bundle.putString("code", fk6Var.w);
                sl6Var2.J1(5, true, bundle, false);
                return;
            case 18:
                vk6 vk6Var = (vk6) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder((Activity) this.c);
                alertDialog$Builder.a.S = pf6.M0(2131752552, null);
                alertDialog$Builder.a.U = pf6.a0("CancelLinkSuccess", null, 2131752553, utb.k(new StringBuilder("+"), vk6Var.b, fc8.g()));
                alertDialog$Builder.j(pf6.M0(2131751998, null), null);
                alertDialog$Builder.a.setOnDismissListener(new qk6(vk6Var, b6));
                alertDialog$Builder.o();
                return;
            case 19:
                ((vk6) this.b).h0 = ((TLRPC.TL_error) this.c).text;
                return;
            case 20:
                ((vk6) this.b).v0.C1((TLRPC.TL_auth_authorization) ((TLObject) this.c), false);
                return;
            case 21:
                vk6 vk6Var2 = (vk6) this.b;
                Runnable runnable3 = (Runnable) this.c;
                ql2 ql2Var = vk6Var2.f;
                int i24 = 0;
                while (true) {
                    em2[] em2VarArr2 = ql2Var.f;
                    if (i24 >= em2VarArr2.length) {
                        runnable3.run();
                        ql2Var.e = false;
                        return;
                    } else {
                        em2VarArr2[i24].E(0.0f);
                        i24++;
                    }
                }
            case 22:
                ((wl3) this.b).a((String) this.c);
                return;
            case 23:
                rl6 rl6Var = (rl6) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                sl6 sl6Var3 = rl6Var.h0;
                SharedPreferences e1 = zg7.e1();
                if (!e1.getBoolean("firstloginshow", true) && !sl6Var3.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE")) {
                    sl6Var3.getParentActivity().requestPermissions((String[]) arrayList2.toArray(new String[0]), 7);
                    return;
                }
                e1.edit().putBoolean("firstloginshow", false).commit();
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(sl6Var3.getParentActivity());
                int i25 = xtb.L5;
                alertDialog$Builder2.l(R.raw.incoming_calls, 46, xtb.w0(null, i25, false), null);
                alertDialog$Builder2.m(i25, null);
                alertDialog$Builder2.j(pf6.M0(2131751728, "Continue"), null);
                String M0 = pf6.M0(2131754263, "AllowFillNumber");
                pd pdVar = alertDialog$Builder2.a;
                pdVar.U = M0;
                sl6Var3.n = sl6Var3.showDialog(pdVar, true, null);
                sl6Var3.d0 = true;
                return;
            case 24:
                rl6 rl6Var2 = (rl6) this.b;
                CancellationTokenSource cancellationTokenSource = (CancellationTokenSource) this.c;
                if (rl6Var2.o()) {
                    pd pdVar2 = new pd(3, null, rl6Var2.getContext());
                    pdVar2.setOnCancelListener(new at0(cancellationTokenSource, b3));
                    pdVar2.show();
                    rl6Var2.c0 = pdVar2;
                    return;
                }
                return;
            case 25:
                ((vl6) this.b).a0((pd) this.c);
                return;
            case 26:
                co6 co6Var = (co6) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                co6Var.d0 = false;
                if (tL_error3 == null) {
                    un6 l0 = co6Var.l0();
                    co6Var.k0.clear();
                    co6Var.n0(l0);
                    return;
                }
                return;
            case 27:
                tn6 tn6Var = (tn6) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                co6 co6Var2 = tn6Var.a;
                un6 l02 = co6Var2.l0();
                co6Var2.j0.add(0, (TLRPC.TL_chatInviteExported) tLObject3);
                TLRPC.ChatFull chatFull = co6Var2.d;
                if (chatFull != null) {
                    chatFull.invitesCount++;
                    co6Var2.getMessagesStorage().x1(co6Var2.d.invitesCount, co6Var2.n);
                }
                co6Var2.n0(l02);
                return;
            case 28:
                dq6 dq6Var = (dq6) this.b;
                if (!((boolean[]) this.c)[0] && (de7Var = dq6Var.R) != null) {
                    de7Var.run();
                }
                dq6Var.R = null;
                return;
            default:
                MediaController mediaController = (MediaController) this.b;
                File file = (File) this.c;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                try {
                    int i26 = mediaController.l0 + 1;
                    mediaController.l0 = i26;
                    mlc mlcVar = mediaController.k0;
                    if (mlcVar != null) {
                        mlcVar.l0();
                    }
                    mlc mlcVar2 = new mlc(false, false);
                    mediaController.k0 = mlcVar2;
                    mlcVar2.K = new ld(mediaController, i26, b4);
                    mlcVar2.i0(Uri.fromFile(file), "other");
                    mediaController.k0.w0(3);
                    mediaController.k0.g0();
                    return;
                } catch (Exception e) {
                    ve4.g(e, true);
                    mlc mlcVar3 = mediaController.k0;
                    if (mlcVar3 != null) {
                        mlcVar3.l0();
                        mediaController.k0 = null;
                        return;
                    }
                    return;
                }
        }
    }
}
