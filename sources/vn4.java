// default package

import android.content.Context;
import android.os.CancellationSignal;
import android.text.TextUtils;
import android.util.Base64;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vn4 implements w7f {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ vn4(int i, c cVar, String str, byte[] bArr, byte[] bArr2, fce fceVar, fd5 fd5Var) {
        this.b = i;
        this.c = cVar;
        this.d = str;
        this.e = bArr;
        this.f = bArr2;
        this.g = fceVar;
        this.h = fd5Var;
    }

    @Override // w7f
    public final void a(Object obj, Object obj2) {
        String str;
        ayc aycVar;
        String str2;
        int i;
        switch (this.a) {
            case 0:
                CancellationToken cancellationToken = (CancellationToken) this.c;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.d;
                Runnable[] runnableArr = (Runnable[]) this.e;
                d43 d43Var = (d43) this.f;
                Context context = (Context) this.g;
                vm6 vm6Var = (vm6) this.h;
                int i2 = this.b;
                n5d n5dVar = (n5d) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (!cancellationToken.isCancellationRequested()) {
                    if (n5dVar == null || tL_error != null) {
                        taskCompletionSource.trySetException(new ConnectionsManager.RequestException(tL_error));
                        break;
                    } else {
                        try {
                            str = hx0.x(new JSONArray().put(hx0.y("protocol", "openid4vp-v1-unsigned", "data", hx0.z("response_type", "vp_token", "response_mode", "dc_api", "nonce", n5dVar.nonce, "dcql_query", hx0.x(new JSONArray().put(new JSONObject(n5dVar.digital_credential_payload)), "credentials")))), "requests").toString();
                        } catch (Exception unused) {
                            str = null;
                        }
                        if (str == null) {
                            taskCompletionSource.trySetException(new Exception("Failed to create Firebase PNV payload"));
                            break;
                        } else {
                            u05 u05Var = new u05(str);
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(u05Var);
                            s05 s05Var = new s05(mn2.k(arrayList), false);
                            CancellationSignal cancellationSignal = new CancellationSignal();
                            runnableArr[0] = new zk4(cancellationSignal, (byte) 6);
                            if (cancellationToken.isCancellationRequested()) {
                                cancellationSignal.cancel();
                                break;
                            } else {
                                d43Var.d(context, s05Var, cancellationSignal, new lc((byte) 0), new wn4(cancellationToken, taskCompletionSource, vm6Var, i2, runnableArr));
                                break;
                            }
                        }
                    }
                }
                break;
            default:
                int i3 = this.b;
                c cVar = (c) this.c;
                String str3 = (String) this.d;
                byte[] bArr = (byte[]) this.e;
                byte[] bArr2 = (byte[]) this.f;
                fce fceVar = (fce) this.g;
                fd5 fd5Var = (fd5) this.h;
                ezc ezcVar = (ezc) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                byte b = 2;
                if (ezcVar != null) {
                    zsc zscVar = ezcVar.update;
                    aycVar = zscVar instanceof ayc ? (ayc) zscVar : null;
                    ArrayList<zsc> arrayList2 = ezcVar.updates;
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size) {
                        zsc zscVar2 = arrayList2.get(i4);
                        i4++;
                        zsc zscVar3 = zscVar2;
                        if (zscVar3 instanceof ayc) {
                            aycVar = (ayc) zscVar3;
                        }
                    }
                    Utilities.d.b(new gg(i3, ezcVar, b));
                } else {
                    aycVar = null;
                }
                if (tL_error2 != null && "WALLET_KEY_MISMATCH".equals(tL_error2.text)) {
                    cVar.O();
                }
                byte b2 = 1;
                if (aycVar != null && !TextUtils.isEmpty(aycVar.msg_hash)) {
                    v2d v2dVar = new v2d();
                    x0d x0dVar = new x0d();
                    x0dVar.address = str3;
                    x0dVar.balance = cVar.C();
                    if (bArr2 != null) {
                        x0dVar.public_key = bArr;
                        x0dVar.state_init = bArr2;
                    }
                    v2dVar.wallet = x0dVar;
                    String str4 = aycVar.msg_hash;
                    byte[] bArr3 = fceVar.data_normal;
                    try {
                        ByteBuffer wrap = ByteBuffer.wrap(bArr3);
                        if (wrap.getInt() == -1242653582) {
                            byte b3 = wrap.get();
                            int i5 = b3 & 7;
                            int i6 = wrap.get() & 255;
                            if (i5 >= 1) {
                                int i7 = 4;
                                if (i5 <= 4 && i6 >= 1) {
                                    char c = '\b';
                                    if (i6 <= 8) {
                                        int d = (int) m2i.d(i5, wrap);
                                        long d2 = m2i.d(i5, wrap);
                                        m2i.d(i5, wrap);
                                        m2i.d(i6, wrap);
                                        if (d2 == 1 && d >= 1 && d <= bArr3.length) {
                                            int d3 = (int) m2i.d(i5, wrap);
                                            if ((b3 & 128) != 0) {
                                                wrap.position((i6 * d) + wrap.position());
                                            }
                                            byte[][] bArr4 = new byte[d][];
                                            int[][] iArr = new int[d][];
                                            int[] iArr2 = new int[d];
                                            int i8 = 0;
                                            while (true) {
                                                if (i8 < d) {
                                                    int i9 = wrap.get() & 255;
                                                    char c2 = c;
                                                    int i10 = wrap.get() & 255;
                                                    if (i9 <= i7) {
                                                        iArr2[i8] = i10;
                                                        byte[] bArr5 = new byte[(i10 + 1) / 2];
                                                        bArr4[i8] = bArr5;
                                                        wrap.get(bArr5);
                                                        iArr[i8] = new int[i9];
                                                        while (i < i9) {
                                                            int i11 = i;
                                                            iArr[i8][i11] = (int) m2i.d(i5, wrap);
                                                            int i12 = iArr[i8][i11];
                                                            i = (i12 > i8 && i12 < d) ? i11 + 1 : 0;
                                                        }
                                                        i8++;
                                                        i7 = 4;
                                                        c = c2;
                                                    }
                                                } else {
                                                    int[] iArr3 = new int[d];
                                                    byte[][] bArr6 = new byte[d][];
                                                    int i13 = d - 1;
                                                    while (i13 >= 0) {
                                                        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                                                        messageDigest.update((byte) iArr[i13].length);
                                                        messageDigest.update((byte) iArr2[i13]);
                                                        messageDigest.update(bArr4[i13]);
                                                        int[] iArr4 = iArr[i13];
                                                        int length = iArr4.length;
                                                        int i14 = 0;
                                                        while (i14 < length) {
                                                            int i15 = iArr4[i14];
                                                            iArr3[i13] = Math.max(iArr3[i13], iArr3[i15] + 1);
                                                            messageDigest.update((byte) (iArr3[i15] >> 8));
                                                            messageDigest.update((byte) iArr3[i15]);
                                                            i14++;
                                                            b2 = b2;
                                                        }
                                                        byte b4 = b2;
                                                        for (int i16 : iArr[i13]) {
                                                            messageDigest.update(bArr6[i16]);
                                                        }
                                                        bArr6[i13] = messageDigest.digest();
                                                        i13--;
                                                        b2 = b4;
                                                    }
                                                    byte b5 = b2;
                                                    int b6 = m2i.b(bArr4[d3], iArr[d3]);
                                                    if (b6 >= 0) {
                                                        byte[] bArr7 = new byte[35];
                                                        m2i.c(0, bArr7);
                                                        for (int i17 = 0; i17 < 267; i17++) {
                                                            int i18 = i17 + 4;
                                                            if (m2i.a(i18, bArr4[d3])) {
                                                                m2i.c(i18, bArr7);
                                                            }
                                                        }
                                                        m2i.c(yv7.y4, bArr7);
                                                        m2i.c(yv7.z4, bArr7);
                                                        MessageDigest messageDigest2 = MessageDigest.getInstance("SHA-256");
                                                        messageDigest2.update(b5);
                                                        messageDigest2.update((byte) 69);
                                                        messageDigest2.update(bArr7);
                                                        messageDigest2.update((byte) (iArr3[b6] >> 8));
                                                        messageDigest2.update((byte) iArr3[b6]);
                                                        messageDigest2.update(bArr6[b6]);
                                                        str2 = Utilities.f(messageDigest2.digest()).toLowerCase(Locale.ROOT);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } catch (RuntimeException | NoSuchAlgorithmException unused2) {
                    }
                    str2 = null;
                    if (str2 != null) {
                        str4 = Base64.encodeToString(Utilities.w(str2), 2);
                    }
                    v2dVar.msg_hash = str4;
                    fd5Var.d = false;
                    if (!fd5Var.f) {
                        fd5Var.f = true;
                        fd5Var.b.d(v2dVar);
                    }
                    if (!fd5Var.e) {
                        fd5Var.a.dismiss();
                        break;
                    }
                } else {
                    u41.c0(sc5.z(tL_error2, "widget sendTransfer"));
                    ao0 ao0Var = (tL_error2 == null || tL_error2.code != 400) ? new ao0((byte) 14) : new ao0((byte) 13);
                    fd5Var.d = false;
                    if (!fd5Var.f) {
                        fd5Var.f = true;
                        ao0Var.a(fd5Var.b);
                    }
                    if (!fd5Var.e) {
                        fd5Var.a.dismiss();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ vn4(CancellationToken cancellationToken, TaskCompletionSource taskCompletionSource, Runnable[] runnableArr, d43 d43Var, Context context, vm6 vm6Var, int i) {
        this.c = cancellationToken;
        this.d = taskCompletionSource;
        this.e = runnableArr;
        this.f = d43Var;
        this.g = context;
        this.h = vm6Var;
        this.b = i;
    }
}
