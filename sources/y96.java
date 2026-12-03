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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y96 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ y96(Object obj, Object obj2, byte b) {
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
        yd6 yd6Var;
        int i2;
        int i3;
        ie7 ie7Var;
        byte b = 16;
        byte b2 = 5;
        byte b3 = 12;
        byte b4 = 10;
        byte b5 = 2;
        String str = null;
        byte b6 = 0;
        switch (this.a) {
            case 0:
                da6 da6Var = (da6) this.b;
                TLObject tLObject = (TLObject) this.c;
                da6Var.c();
                if (tLObject != null) {
                    da6Var.a.k0((TL_account.Password) tLObject);
                    return;
                }
                return;
            case 1:
                ((FiltersSetupActivity) this.c).c0(((da6) this.b).a.N());
                return;
            case 2:
                ja6 ja6Var = (ja6) this.b;
                if (ja6Var.P0 == ((pa6) this.c)) {
                    ja6Var.performLongClick();
                    ja6Var.P0 = null;
                    ja6Var.N0.e(true);
                    return;
                }
                return;
            case 3:
                ((la6) this.b).m((we6) this.c, false);
                return;
            case 4:
                uc6 uc6Var = (uc6) this.b;
                oo3 oo3Var = (oo3) this.c;
                uc6Var.getClass();
                DictationAsr.W();
                SparseArray sparseArray = new SparseArray();
                int i4 = 0;
                while (uc6Var.d) {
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
                                        tc6 tc6Var = (tc6) sparseArray.get(i5);
                                        if (tc6Var == null) {
                                            tc6Var = new tc6(uc6Var, i5);
                                            i = i6;
                                            long j2 = uc6Var.f;
                                            uc6Var.f = j2 + 1;
                                            tc6Var.f = j2;
                                            if (i5 == 0 && uc6Var.c) {
                                                ExecutorService executorService = DictationLid.a;
                                                tc6Var.k = ah7.e1().getString("tinylid_lang", str);
                                            }
                                            sparseArray.put(i5, tc6Var);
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
                                            tc6Var.e = currentTimeMillis;
                                        }
                                        if (tc6Var.d == null) {
                                            if (z && i4 < 4) {
                                                String str2 = tc6Var.k;
                                                oo3 g0 = str2 != null ? DictationAsr.g0(str2, oo3Var, false) : null;
                                                if (g0 == null || !DictationAsr.D((mo3) g0.b)) {
                                                    g0 = oo3Var;
                                                }
                                                so3 c = so3.c(g0, tc6Var);
                                                tc6Var.d = c;
                                                if (c != null) {
                                                    i4++;
                                                    tc6Var.h = 0;
                                                    tc6Var.g = 0;
                                                    tc6Var.e();
                                                    tc6Var.c(0, tc6Var.c, tc6Var.b);
                                                    so3 so3Var = tc6Var.d;
                                                    byte[] bArr = tc6Var.b;
                                                    int i10 = tc6Var.c;
                                                    j = 0;
                                                    long j3 = so3Var.c;
                                                    if (j3 != 0) {
                                                        nativeSessionPush2 = DictationAsr.nativeSessionPush(j3, bArr, 0, i10);
                                                        so3Var.b(nativeSessionPush2);
                                                    }
                                                    tc6Var.c = 0;
                                                    if (tc6Var.d == null) {
                                                        tc6Var.d(position, i, readIncomingAudio);
                                                        order = byteBuffer;
                                                        str = null;
                                                    }
                                                }
                                            }
                                            j = 0;
                                            if (tc6Var.d == null) {
                                            }
                                        } else {
                                            j = 0;
                                        }
                                        tc6Var.c(position, i, readIncomingAudio);
                                        so3 so3Var2 = tc6Var.d;
                                        long j4 = so3Var2.c;
                                        if (j4 != j) {
                                            nativeSessionPush = DictationAsr.nativeSessionPush(j4, readIncomingAudio, position, i);
                                            so3Var2.b(nativeSessionPush);
                                        }
                                        tc6Var.a();
                                        order = byteBuffer;
                                        str = null;
                                    }
                                }
                            }
                        }
                        while (true) {
                            Runnable runnable = (Runnable) uc6Var.b.poll();
                            if (runnable != null) {
                                runnable.run();
                            } else {
                                int i11 = i4;
                                for (int i12 = 0; i12 < sparseArray.size(); i12++) {
                                    tc6 tc6Var2 = (tc6) sparseArray.valueAt(i12);
                                    long j5 = currentTimeMillis - tc6Var2.e;
                                    so3 so3Var3 = tc6Var2.d;
                                    if (so3Var3 != null) {
                                        if (j5 > 6000) {
                                            so3Var3.a();
                                            tc6Var2.d = null;
                                            i11--;
                                            tc6Var2.b();
                                            tc6Var2.e();
                                        } else if (j5 > 1600 && tc6Var2.i && !tc6Var2.j.isEmpty()) {
                                            tc6Var2.b();
                                            tc6Var2.g = tc6Var2.h;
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
                            tc6 tc6Var3 = (tc6) sparseArray.valueAt(i13);
                            so3 so3Var4 = tc6Var3.d;
                            if (so3Var4 != null) {
                                so3Var4.a();
                                tc6Var3.d = null;
                            }
                            tc6Var3.b();
                        }
                        return;
                    } catch (Throwable th) {
                        try {
                            ve4.e("Dictation: live captions", th);
                            for (int i14 = 0; i14 < sparseArray.size(); i14++) {
                                tc6 tc6Var4 = (tc6) sparseArray.valueAt(i14);
                                so3 so3Var5 = tc6Var4.d;
                                if (so3Var5 != null) {
                                    so3Var5.a();
                                    tc6Var4.d = null;
                                }
                                tc6Var4.b();
                            }
                            return;
                        } catch (Throwable th2) {
                            for (int i15 = 0; i15 < sparseArray.size(); i15++) {
                                tc6 tc6Var5 = (tc6) sparseArray.valueAt(i15);
                                so3 so3Var6 = tc6Var5.d;
                                if (so3Var6 != null) {
                                    so3Var6.a();
                                    tc6Var5.d = null;
                                }
                                tc6Var5.b();
                            }
                            throw th2;
                        }
                    }
                }
                for (int i16 = 0; i16 < sparseArray.size(); i16++) {
                    tc6 tc6Var6 = (tc6) sparseArray.valueAt(i16);
                    so3 so3Var7 = tc6Var6.d;
                    if (so3Var7 != null) {
                        so3Var7.a();
                        tc6Var6.d = null;
                    }
                    tc6Var6.b();
                }
                return;
            case 5:
                ((hib) this.b).L(ProfileActivity.Q2(((od6) this.c).c));
                return;
            case 6:
                ba8 ba8Var = (ba8) this.b;
                pl.g(((jd6) this.c).w);
                if (pl.E3()) {
                    Toast.makeText(ba8Var.getContext(), qf6.M0(2131743831, null), 0).show();
                    return;
                }
                return;
            case 7:
                ba8 ba8Var2 = (ba8) this.b;
                od6 od6Var = (od6) this.c;
                long j6 = od6Var.c;
                ob8 ob8Var = ba8Var2.j0;
                if (j6 != ygc.h(ob8Var.w2).e() && ((yd6Var = ba8Var2.i0.B0) == null || j6 != vh3.n(yd6Var.l()))) {
                    if (ob8Var.H3 != null) {
                        for (int i17 = 0; i17 < ob8Var.H3.peers.size(); i17++) {
                            if (j6 != vh3.n(ob8Var.H3.peers.get(i17).peer)) {
                            }
                        }
                    }
                    Context context = ba8Var2.getContext();
                    long j7 = od6Var.c;
                    op0 op0Var = new op0(ba8Var2, od6Var, b2);
                    w73 w73Var = new w73(b5);
                    ly0 ly0Var = new ly0(1, (stb) w73Var, context, false);
                    ly0Var.F();
                    LinearLayout i18 = ep9.i(context, 1);
                    TextView textView = new TextView(context);
                    textView.setTextSize(1, 20.0f);
                    uub.X(textView, wtb.j5, w73Var);
                    textView.setTypeface(pl.o());
                    textView.setText(qf6.M0(2131751453, null));
                    i18.addView(textView, sye.k(22.0f, 12.0f, 22.0f, 0.0f, -1, -2));
                    hj5 hj5Var = new hj5(context, w73Var);
                    hj5Var.setText(qf6.M0(2131751550, null));
                    i18.addView(hj5Var, sye.k(0.0f, 0.0f, 0.0f, 4.0f, -1, -2));
                    ji2 ji2Var = new ji2(context, 4, 21, true, w73Var);
                    ei2 checkBoxRound = ji2Var.getCheckBoxRound();
                    int i19 = wtb.V6;
                    int i20 = wtb.g7;
                    int i21 = wtb.k7;
                    checkBoxRound.b(i19, i20, i21);
                    ji2Var.e(qf6.M0(2131751459, null), null, false, true, false);
                    ji2Var.setOnClickListener(new yd(ji2Var, b5));
                    int i22 = wtb.i6;
                    fg0 f0 = wtb.f0(wtb.v0(i22, w73Var), 2, -1);
                    qub M = uub.M(i22);
                    ji2Var.setBackground(f0);
                    uub.j(ji2Var, f0, null, M, w73Var);
                    i18.addView(ji2Var, sye.o(-1, -2));
                    ji2 ji2Var2 = new ji2(context, 4, 21, true, w73Var);
                    ji2Var2.getCheckBoxRound().b(i19, i20, i21);
                    ji2Var2.e(qf6.a0(null, null, 2131751544, vh3.k(ygc.t0, j7)), null, false, true, false);
                    ji2Var2.setOnClickListener(new yd(ji2Var2, (byte) 3));
                    fg0 f02 = wtb.f0(wtb.v0(i22, w73Var), 2, -1);
                    qub M2 = uub.M(i22);
                    ji2Var2.setBackground(f02);
                    uub.j(ji2Var2, f02, null, M2, w73Var);
                    i18.addView(ji2Var2, sye.o(-1, -2));
                    ji2 ji2Var3 = new ji2(context, 4, 21, true, w73Var);
                    ji2Var3.getCheckBoxRound().b(i19, i20, i21);
                    ji2Var3.e(qf6.a0(null, null, 2131751525, vh3.k(ygc.t0, j7)), null, false, false, false);
                    ji2Var3.setOnClickListener(new yd(ji2Var3, (byte) 4));
                    fg0 f03 = wtb.f0(wtb.v0(i22, w73Var), 2, -1);
                    qub M3 = uub.M(i22);
                    ji2Var3.setBackground(f03);
                    uub.j(ji2Var3, f03, null, M3, w73Var);
                    i18.addView(ji2Var3, sye.o(-1, -2));
                    grb grbVar = new grb(context, w73Var);
                    grbVar.setBackgroundColor(-16777216);
                    grbVar.setFixedSize(12);
                    i18.addView(grbVar, sye.o(-1, -2));
                    FrameLayout frameLayout = new FrameLayout(context);
                    b61 b61Var = new b61(w73Var, context, true);
                    b61Var.i(qf6.M0(2131751470, null), false, true);
                    b61Var.setOnClickListener(new vh(ji2Var, ji2Var2, ji2Var3, op0Var, ly0Var, (byte) 8));
                    frameLayout.addView(b61Var, sye.d(-1, 48.0f, es7.D1, 16.0f, 16.0f, 16.0f, 16.0f));
                    i18.addView(frameLayout, sye.o(-1, -2));
                    ly0Var.N = i18;
                    ly0Var.show();
                    return;
                }
                TL_phone.deleteGroupCallMessages deletegroupcallmessages = new TL_phone.deleteGroupCallMessages();
                deletegroupcallmessages.call = ba8Var2.P;
                deletegroupcallmessages.messages.add(Integer.valueOf(od6Var.a));
                ConnectionsManager.getInstance(ba8Var2.O).sendRequest(deletegroupcallmessages, null);
                ba8Var2.b(od6Var.a);
                return;
            case 8:
                yd6 yd6Var2 = (yd6) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                int size = arrayList.size();
                int i23 = 0;
                while (i23 < size) {
                    Object obj = arrayList.get(i23);
                    i23++;
                    TL_update.TL_updateGroupCallMessage tL_updateGroupCallMessage = (TL_update.TL_updateGroupCallMessage) obj;
                    es7.f(yd6Var2.e).k(es7.G2, Long.valueOf(tL_updateGroupCallMessage.call.id), tL_updateGroupCallMessage, Boolean.TRUE);
                }
                return;
            case 9:
                wg6 wg6Var = (wg6) this.b;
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
                pl.e3(new qw5(wg6Var, createBitmap2, gLSurfaceView, b));
                return;
            case 10:
                wg6 wg6Var2 = (wg6) this.b;
                jh6 jh6Var = (jh6) this.c;
                wg6Var2.c.setImageResource(R.drawable.msg_location_alert2);
                wg6Var2.h0(jh6Var.f);
                wg6Var2.y = false;
                return;
            case 11:
                ((EditText) this.b).removeTextChangedListener((qz) this.c);
                return;
            case 12:
                gj6 gj6Var = (gj6) this.b;
                Runnable runnable2 = (Runnable) this.c;
                ej6 ej6Var = gj6Var.a;
                int i24 = 0;
                while (true) {
                    fm2[] fm2VarArr = ej6Var.f;
                    if (i24 >= fm2VarArr.length) {
                        runnable2.run();
                        ej6Var.e = false;
                        return;
                    } else {
                        fm2VarArr[i24].E(0.0f);
                        i24++;
                    }
                }
            case 13:
                oj6 oj6Var = (oj6) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                tl6 tl6Var = oj6Var.E;
                tl6Var.y1(false, false);
                pl.v1(oj6Var.a);
                tl6Var.C1((TLRPC.TL_auth_authorization) tLObject2, false);
                return;
            case 14:
                oj6 oj6Var2 = (oj6) this.b;
                String str3 = (String) this.c;
                TLRPC.PasswordKdfAlgo passwordKdfAlgo = oj6Var2.n.current_algo;
                boolean z2 = passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow;
                byte[] c2 = z2 ? ox9.c(pl.i1(str3), (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo) : null;
                mj6 mj6Var = new mj6(oj6Var2, b5);
                if (z2) {
                    TL_account.Password password = oj6Var2.n;
                    TLRPC.TL_inputCheckPasswordSRP d3 = ox9.d(c2, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
                    if (d3 == null) {
                        TLRPC.TL_error tL_error = new TLRPC.TL_error();
                        tL_error.text = "PASSWORD_HASH_INVALID";
                        mj6Var.run(null, tL_error);
                        return;
                    } else {
                        TLRPC.TL_auth_checkPassword tL_auth_checkPassword = new TLRPC.TL_auth_checkPassword();
                        tL_auth_checkPassword.password = d3;
                        i2 = ((e) oj6Var2.E).currentAccount;
                        ConnectionsManager.getInstance(i2).sendRequest(tL_auth_checkPassword, mj6Var, 10);
                        return;
                    }
                }
                return;
            case 15:
                fk6 fk6Var = (fk6) this.b;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) this.c;
                fk6Var.Q.y1(false, false);
                pl.v1(fk6Var.Q.fragmentView.findFocus());
                fk6Var.Q.C1((TLRPC.TL_auth_authorization) auth_authorization, true);
                TLRPC.FileLocation fileLocation = fk6Var.P;
                if (fileLocation != null) {
                    Utilities.f.b(new y96(fk6Var, fileLocation, b));
                    return;
                }
                return;
            case 16:
                fk6 fk6Var2 = (fk6) this.b;
                TLRPC.FileLocation fileLocation2 = (TLRPC.FileLocation) this.c;
                i3 = ((e) fk6Var2.Q).currentAccount;
                ah7 s1 = ah7.s1(i3);
                if (fileLocation2 != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(qe4.A(4));
                    sb.append("/");
                    sb.append(fileLocation2.volume_id);
                    sb.append("_");
                    s1.I2 = ep9.k(sb, fileLocation2.local_id, ".jpg");
                    s1.getFileLoader().j0(false, 16777216, s1.I2, true);
                    return;
                }
                return;
            case 17:
                gk6 gk6Var = (gk6) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                tl6 tl6Var2 = gk6Var.H;
                tl6Var2.y1(false, true);
                if (tL_error2 != null) {
                    if (tL_error2.text.equals("2FA_RECENT_CONFIRM")) {
                        tl6Var2.z1(qf6.M0(2131745783, null), qf6.M0(2131745827, "ResetAccountCancelledAlert"));
                        return;
                    } else {
                        tl6Var2.z1(qf6.M0(2131745783, null), tL_error2.text);
                        return;
                    }
                }
                if (gk6Var.r == null || gk6Var.s == null || gk6Var.w == null) {
                    tl6Var2.J1(0, true, null, true);
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putString("phoneFormated", gk6Var.r);
                bundle.putString("phoneHash", gk6Var.s);
                bundle.putString("code", gk6Var.w);
                tl6Var2.J1(5, true, bundle, false);
                return;
            case 18:
                wk6 wk6Var = (wk6) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder((Activity) this.c);
                alertDialog$Builder.a.S = qf6.M0(2131752552, null);
                alertDialog$Builder.a.U = qf6.a0("CancelLinkSuccess", null, 2131752553, zzb.k(new StringBuilder("+"), wk6Var.b, fc8.g()));
                alertDialog$Builder.j(qf6.M0(2131751998, null), null);
                alertDialog$Builder.a.setOnDismissListener(new rk6(wk6Var, b6));
                alertDialog$Builder.o();
                return;
            case 19:
                ((wk6) this.b).h0 = ((TLRPC.TL_error) this.c).text;
                return;
            case 20:
                ((wk6) this.b).v0.C1((TLRPC.TL_auth_authorization) ((TLObject) this.c), false);
                return;
            case 21:
                wk6 wk6Var2 = (wk6) this.b;
                Runnable runnable3 = (Runnable) this.c;
                rl2 rl2Var = wk6Var2.f;
                int i25 = 0;
                while (true) {
                    fm2[] fm2VarArr2 = rl2Var.f;
                    if (i25 >= fm2VarArr2.length) {
                        runnable3.run();
                        rl2Var.e = false;
                        return;
                    } else {
                        fm2VarArr2[i25].E(0.0f);
                        i25++;
                    }
                }
            case 22:
                ((xl3) this.b).a((String) this.c);
                return;
            case 23:
                sl6 sl6Var = (sl6) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                tl6 tl6Var3 = sl6Var.h0;
                SharedPreferences e1 = ah7.e1();
                if (!e1.getBoolean("firstloginshow", true) && !tl6Var3.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE")) {
                    tl6Var3.getParentActivity().requestPermissions((String[]) arrayList2.toArray(new String[0]), 7);
                    return;
                }
                e1.edit().putBoolean("firstloginshow", false).commit();
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(tl6Var3.getParentActivity());
                int i26 = wtb.L5;
                alertDialog$Builder2.l(R.raw.incoming_calls, 46, wtb.w0(null, i26, false), null);
                alertDialog$Builder2.m(i26, null);
                alertDialog$Builder2.j(qf6.M0(2131751728, "Continue"), null);
                String M0 = qf6.M0(2131754263, "AllowFillNumber");
                qd qdVar = alertDialog$Builder2.a;
                qdVar.U = M0;
                tl6Var3.n = tl6Var3.showDialog(qdVar, true, null);
                tl6Var3.d0 = true;
                return;
            case 24:
                sl6 sl6Var2 = (sl6) this.b;
                CancellationTokenSource cancellationTokenSource = (CancellationTokenSource) this.c;
                if (sl6Var2.o()) {
                    qd qdVar2 = new qd(3, null, sl6Var2.getContext());
                    qdVar2.setOnCancelListener(new bt0(cancellationTokenSource, b3));
                    qdVar2.show();
                    sl6Var2.c0 = qdVar2;
                    return;
                }
                return;
            case 25:
                ((wl6) this.b).a0((qd) this.c);
                return;
            case 26:
                do6 do6Var = (do6) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                do6Var.d0 = false;
                if (tL_error3 == null) {
                    vn6 l0 = do6Var.l0();
                    do6Var.k0.clear();
                    do6Var.n0(l0);
                    return;
                }
                return;
            case 27:
                un6 un6Var = (un6) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                do6 do6Var2 = un6Var.a;
                vn6 l02 = do6Var2.l0();
                do6Var2.j0.add(0, (TLRPC.TL_chatInviteExported) tLObject3);
                TLRPC.ChatFull chatFull = do6Var2.d;
                if (chatFull != null) {
                    chatFull.invitesCount++;
                    do6Var2.getMessagesStorage().y1(do6Var2.d.invitesCount, do6Var2.n);
                }
                do6Var2.n0(l02);
                return;
            case 28:
                eq6 eq6Var = (eq6) this.b;
                if (!((boolean[]) this.c)[0] && (ie7Var = eq6Var.R) != null) {
                    ie7Var.run();
                }
                eq6Var.R = null;
                return;
            default:
                MediaController mediaController = (MediaController) this.b;
                File file = (File) this.c;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                try {
                    int i27 = mediaController.l0 + 1;
                    mediaController.l0 = i27;
                    mlc mlcVar = mediaController.k0;
                    if (mlcVar != null) {
                        mlcVar.l0();
                    }
                    mlc mlcVar2 = new mlc(false, false);
                    mediaController.k0 = mlcVar2;
                    mlcVar2.K = new md(mediaController, i27, b4);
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
