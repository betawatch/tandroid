// default package

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.car.app.FailureResponse;
import androidx.car.app.IOnDoneCallback;
import androidx.car.app.utils.e;
import com.google.android.gms.tasks.OnSuccessListener;
import j$.util.DesugarCollections;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.f0;
import org.telegram.ui.g0;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnection;
import org.webrtc.RtpSender;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wa8 implements NativeLifecycleLock.NativeCallable, yj7, ll3, tg9, a62, nd, sy9, qec, pjb, qr5, uuc, rj7, e11, OnSuccessListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ wa8(IOnDoneCallback iOnDoneCallback, Object obj, String str, byte b) {
        this.a = b;
        this.b = iOnDoneCallback;
        this.d = obj;
        this.c = str;
    }

    @Override // ll3
    public final boolean F() {
        byte b = this.a;
        return false;
    }

    @Override // yj7
    public final void a(String str) {
        rc8 rc8Var = (rc8) this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
        w73 w73Var = (w73) this.d;
        wc8 wc8Var = rc8Var.x;
        wc8Var.getStoriesController().q(wc8Var.v1, str, new xr7((Object) rc8Var, (Object) storyItem, (Object) w73Var, (byte) 4));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x007d A[SYNTHETIC] */
    @Override // sy9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object apply(Object obj) {
        long insert;
        Cursor cursor;
        uy9 uy9Var;
        oi6 oi6Var;
        byte b = this.a;
        int i = 6;
        int i2 = 5;
        int i3 = 4;
        int i4 = 3;
        oi6 oi6Var2 = oi6.d;
        int i5 = 2;
        int i6 = 1;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        int i7 = 0;
        switch (b) {
            case 8:
                uy9 uy9Var2 = (uy9) obj4;
                pa0 pa0Var = (pa0) obj3;
                n54 n54Var = pa0Var.c;
                String str = pa0Var.a;
                rb0 rb0Var = (rb0) obj2;
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                long simpleQueryForLong = uy9Var2.a().compileStatement("PRAGMA page_size").simpleQueryForLong() * uy9Var2.a().compileStatement("PRAGMA page_count").simpleQueryForLong();
                qa0 qa0Var = uy9Var2.d;
                if (simpleQueryForLong >= qa0Var.a) {
                    uy9Var2.e(1L, oi6Var2, str);
                    return -1L;
                }
                Long b2 = uy9.b(sQLiteDatabase, rb0Var);
                if (b2 != null) {
                    insert = b2.longValue();
                } else {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("backend_name", rb0Var.a);
                    contentValues.put("priority", Integer.valueOf(ht8.a(rb0Var.c)));
                    contentValues.put("next_request_ms", (Integer) 0);
                    byte[] bArr = rb0Var.b;
                    if (bArr != null) {
                        contentValues.put("extras", Base64.encodeToString(bArr, 0));
                    }
                    insert = sQLiteDatabase.insert("transport_contexts", null, contentValues);
                }
                int i8 = qa0Var.e;
                byte[] bArr2 = n54Var.b;
                boolean z = bArr2.length <= i8;
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("context_id", Long.valueOf(insert));
                contentValues2.put("transport_name", str);
                contentValues2.put("timestamp_ms", Long.valueOf(pa0Var.d));
                contentValues2.put("uptime_ms", Long.valueOf(pa0Var.e));
                contentValues2.put("payload_encoding", n54Var.a.a);
                contentValues2.put("code", pa0Var.b);
                contentValues2.put("num_attempts", (Integer) 0);
                contentValues2.put("inline", Boolean.valueOf(z));
                contentValues2.put("payload", z ? bArr2 : new byte[0]);
                contentValues2.put("product_id", pa0Var.g);
                contentValues2.put("pseudonymous_id", pa0Var.h);
                contentValues2.put("experiment_ids_clear_blob", pa0Var.i);
                contentValues2.put("experiment_ids_encrypted_blob", pa0Var.j);
                long insert2 = sQLiteDatabase.insert("events", null, contentValues2);
                if (!z) {
                    int ceil = (int) Math.ceil(bArr2.length / i8);
                    for (int i9 = 1; i9 <= ceil; i9++) {
                        byte[] copyOfRange = Arrays.copyOfRange(bArr2, (i9 - 1) * i8, Math.min(i9 * i8, bArr2.length));
                        ContentValues contentValues3 = new ContentValues();
                        contentValues3.put("event_id", Long.valueOf(insert2));
                        contentValues3.put("sequence_num", Integer.valueOf(i9));
                        contentValues3.put("bytes", copyOfRange);
                        sQLiteDatabase.insert("event_payloads", null, contentValues3);
                    }
                }
                for (Map.Entry entry : DesugarCollections.unmodifiableMap(pa0Var.f).entrySet()) {
                    ContentValues contentValues4 = new ContentValues();
                    contentValues4.put("event_id", Long.valueOf(insert2));
                    contentValues4.put("name", (String) entry.getKey());
                    contentValues4.put("value", (String) entry.getValue());
                    sQLiteDatabase.insert("event_metadata", null, contentValues4);
                }
                return Long.valueOf(insert2);
            case 9:
                uy9 uy9Var3 = (uy9) obj4;
                ArrayList arrayList = (ArrayList) obj3;
                rb0 rb0Var2 = (rb0) obj2;
                Cursor cursor2 = (Cursor) obj;
                while (cursor2.moveToNext()) {
                    long j = cursor2.getLong(0);
                    int i10 = cursor2.getInt(7) != 0 ? i6 : 0;
                    oa0 oa0Var = new oa0();
                    oa0Var.h = new HashMap();
                    String string = cursor2.getString(i6);
                    if (string == null) {
                        b8d.i("Null transportName");
                        return null;
                    }
                    oa0Var.a = string;
                    oa0Var.f = Long.valueOf(cursor2.getLong(i5));
                    oa0Var.g = Long.valueOf(cursor2.getLong(3));
                    if (i10 != 0) {
                        String string2 = cursor2.getString(4);
                        oa0Var.e = new n54(string2 == null ? uy9.f : new r54(string2), cursor2.getBlob(5));
                        uy9Var = uy9Var3;
                    } else {
                        String string3 = cursor2.getString(4);
                        r54 r54Var = string3 == null ? uy9.f : new r54(string3);
                        Cursor query = uy9Var3.a().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j)}, null, null, "sequence_num");
                        try {
                            ArrayList arrayList2 = new ArrayList();
                            int i11 = 0;
                            while (query.moveToNext()) {
                                byte[] blob = query.getBlob(0);
                                arrayList2.add(blob);
                                i11 += blob.length;
                            }
                            byte[] bArr3 = new byte[i11];
                            int i12 = 0;
                            int i13 = 0;
                            while (i12 < arrayList2.size()) {
                                byte[] bArr4 = (byte[]) arrayList2.get(i12);
                                uy9 uy9Var4 = uy9Var3;
                                cursor = query;
                                try {
                                    System.arraycopy(bArr4, 0, bArr3, i13, bArr4.length);
                                    i13 += bArr4.length;
                                    i12++;
                                    query = cursor;
                                    uy9Var3 = uy9Var4;
                                } catch (Throwable th) {
                                    th = th;
                                    cursor.close();
                                    throw th;
                                }
                            }
                            uy9Var = uy9Var3;
                            query.close();
                            oa0Var.e = new n54(r54Var, bArr3);
                        } catch (Throwable th2) {
                            th = th2;
                            cursor = query;
                        }
                    }
                    if (!cursor2.isNull(6)) {
                        oa0Var.c = Integer.valueOf(cursor2.getInt(6));
                    }
                    if (!cursor2.isNull(8)) {
                        oa0Var.d = Integer.valueOf(cursor2.getInt(8));
                    }
                    if (!cursor2.isNull(9)) {
                        oa0Var.b = cursor2.getString(9);
                    }
                    if (!cursor2.isNull(10)) {
                        oa0Var.i = cursor2.getBlob(10);
                    }
                    if (!cursor2.isNull(11)) {
                        oa0Var.j = cursor2.getBlob(11);
                    }
                    arrayList.add(new eb0(j, rb0Var2, oa0Var.b()));
                    uy9Var3 = uy9Var;
                    i5 = 2;
                    i6 = 1;
                }
                return null;
            default:
                uy9 uy9Var5 = (uy9) obj4;
                HashMap hashMap = (HashMap) obj3;
                s6d s6dVar = (s6d) obj2;
                ArrayList arrayList3 = (ArrayList) s6dVar.c;
                Cursor cursor3 = (Cursor) obj;
                uy9Var5.getClass();
                while (cursor3.moveToNext()) {
                    String string4 = cursor3.getString(i7);
                    int i14 = cursor3.getInt(1);
                    oi6 oi6Var3 = oi6.b;
                    if (i14 != 0) {
                        if (i14 == 1) {
                            oi6Var3 = oi6.c;
                        } else if (i14 == 2) {
                            oi6Var = oi6Var2;
                            long j2 = cursor3.getLong(2);
                            if (hashMap.containsKey(string4)) {
                                hashMap.put(string4, new ArrayList());
                            }
                            ((List) hashMap.get(string4)).add(new pi6(j2, oi6Var));
                            i = 6;
                            i2 = 5;
                            i3 = 4;
                            i4 = 3;
                            i7 = 0;
                        } else if (i14 == i4) {
                            oi6Var3 = oi6.e;
                        } else if (i14 == i3) {
                            oi6Var3 = oi6.f;
                        } else if (i14 == i2) {
                            oi6Var3 = oi6.h;
                        } else if (i14 == i) {
                            oi6Var3 = oi6.n;
                        } else {
                            b1f.a(Integer.valueOf(i14), "SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN");
                        }
                    }
                    oi6Var = oi6Var3;
                    long j22 = cursor3.getLong(2);
                    if (hashMap.containsKey(string4)) {
                    }
                    ((List) hashMap.get(string4)).add(new pi6(j22, oi6Var));
                    i = 6;
                    i2 = 5;
                    i3 = 4;
                    i4 = 3;
                    i7 = 0;
                }
                for (Map.Entry entry2 : hashMap.entrySet()) {
                    int i15 = ri6.c;
                    arrayList3.add(new ri6((String) entry2.getKey(), DesugarCollections.unmodifiableList((List) entry2.getValue())));
                }
                long e = uy9Var5.b.e();
                SQLiteDatabase a = uy9Var5.a();
                a.beginTransaction();
                try {
                    Cursor rawQuery = a.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]);
                    try {
                        rawQuery.moveToNext();
                        izb izbVar = new izb(rawQuery.getLong(0), e);
                        rawQuery.close();
                        a.setTransactionSuccessful();
                        a.endTransaction();
                        s6dVar.b = izbVar;
                        s6dVar.d = new u35(new mcb(uy9Var5.a().compileStatement("PRAGMA page_size").simpleQueryForLong() * uy9Var5.a().compileStatement("PRAGMA page_count").simpleQueryForLong(), qa0.f.a));
                        s6dVar.e = (String) uy9Var5.e.get();
                        return new xk2((izb) s6dVar.b, DesugarCollections.unmodifiableList(arrayList3), (u35) s6dVar.d, (String) s6dVar.e);
                    } catch (Throwable th3) {
                        rawQuery.close();
                        throw th3;
                    }
                } catch (Throwable th4) {
                    a.endTransaction();
                    throw th4;
                }
        }
    }

    @Override // a62
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        nn9 nn9Var = (nn9) this.b;
        kl0 kl0Var = (kl0) this.c;
        w22 w22Var = (w22) this.d;
        if (messageMedia == null || messageMedia.geo == null) {
            return;
        }
        rn9 rn9Var = nn9Var.Q.R3;
        if (rn9Var != null) {
            rn9Var.d();
        }
        TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) kl0Var.b;
        pageblockmap.geo = messageMedia.geo;
        pageblockmap.zoom = 15;
        if (pageblockmap.w <= 0 || pageblockmap.h <= 0) {
            pageblockmap.w = 600;
            pageblockmap.h = 400;
        }
        rn9 rn9Var2 = nn9Var.Q.R3;
        if (rn9Var2 != null) {
            rn9Var2.h();
        }
        w22Var.W(true);
        nn9Var.Q.post(new um9(nn9Var, kl0Var, (byte) 0));
    }

    @Override // qr5
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Bitmap bitmap;
        nyb nybVar = (nyb) this.b;
        dg2 dg2Var = (dg2) this.c;
        TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) this.d;
        or5 p = imageReceiver.p();
        if (!z || p == null || (bitmap = p.c) == null) {
            return;
        }
        Drawable drawable = dg2Var.b;
        if (drawable instanceof yl7) {
            yl7 yl7Var = (yl7) drawable;
            TLRPC.WallPaperSettings wallPaperSettings = wallPaper.settings;
            yl7Var.u((wallPaperSettings == null || wallPaperSettings.intensity >= 0) ? 100 : -100, nyb.f(bitmap));
            yl7Var.v(nybVar.M);
            nybVar.invalidate();
        }
    }

    @Override // uuc
    public final void c(vuc vucVar) {
        esc escVar = (esc) this.b;
        VoIPService voIPService = (VoIPService) this.c;
        wuc wucVar = (wuc) this.d;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            pl.r(escVar.S0);
            escVar.R0 = false;
            if (escVar.w0.isTouchExplorationEnabled()) {
                vucVar.announceForAccessibility(voIPService.isFrontFaceCamera() ? ag6.M0(2131754726, null) : ag6.M0(2131754725, null));
            }
            wucVar.d(2, !voIPService.isFrontFaceCamera(), false);
            sharedInstance.switchCamera();
        }
    }

    @Override // tg9
    public final void call() {
        g41 g41Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.b;
        switch (b) {
            case 4:
                String str = (String) obj;
                if (obj2 == null) {
                    g41Var = null;
                } else {
                    try {
                        g41Var = new g41(obj2);
                    } catch (t41 e) {
                        e.f(iOnDoneCallback, str, e);
                        return;
                    }
                }
                iOnDoneCallback.onSuccess(g41Var);
                break;
            default:
                String str2 = (String) obj;
                try {
                    iOnDoneCallback.onFailure(new g41(new FailureResponse((Exception) obj2)));
                    break;
                } catch (t41 e2) {
                    Log.e("CarApp.Dispatch", "Serialization failure in ".concat(str2), e2);
                }
        }
    }

    @Override // pjb
    public final void d(Canvas canvas, RectF rectF, float f) {
        fqa fqaVar = (fqa) this.b;
        ad9 ad9Var = (ad9) this.c;
        int[] iArr = (int[]) this.d;
        fqaVar.c(canvas, rectF, f);
        fqaVar.f(canvas, rectF, f);
        if (fqaVar.h) {
            fqaVar.b(canvas, rectF, f);
        } else {
            fqaVar.e(canvas, rectF, f);
        }
        if (ad9Var != null && ad9Var.b0 && ad9Var.getVisibility() == 0) {
            canvas.saveLayerAlpha(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), (int) (f * 255.0f), 31);
            canvas.translate(iArr[0], iArr[1]);
            ad9Var.draw(canvas);
            canvas.restore();
        }
    }

    @Override // rj7
    public final void g(boolean z) {
        TLRPC.Chat chat = (TLRPC.Chat) this.b;
        org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) this.c;
        psc.l(chat, null, true, null, eVar.getParentActivity(), eVar, (k5) this.d);
    }

    @Override // qec
    public final void j(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((u8a) this.b).T0((TLRPC.User) this.c, tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nd
    public final void n(qd qdVar, int i) {
        int i2;
        byte b = this.a;
        byte b2 = 23;
        Object[] objArr = 0;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 7:
                lp9 lp9Var = (lp9) obj;
                String trim = ((EditTextBoldCursor) obj3).getText().toString().trim();
                String trim2 = ((EditTextBoldCursor) obj2).getText().toString().trim();
                if (!TextUtils.isEmpty(trim) && !TextUtils.isEmpty(trim2)) {
                    switch (lp9Var.a) {
                        case 0:
                            ap9 ap9Var = lp9Var.b;
                            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = new TL_keyboard.TL_inlineButtonTypeUrl();
                            tL_inlineButtonTypeUrl.url = trim2;
                            ap9Var.a(trim, tL_inlineButtonTypeUrl);
                            break;
                        default:
                            ap9 ap9Var2 = lp9Var.b;
                            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = new TL_keyboard.TL_inlineButtonTypeCopy();
                            tL_inlineButtonTypeCopy.copy_text = trim2;
                            ap9Var2.a(trim, tL_inlineButtonTypeCopy);
                            break;
                    }
                }
                break;
            case 12:
                oha ohaVar = (oha) obj2;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) obj;
                TL_account.resetAuthorization resetauthorization = new TL_account.resetAuthorization();
                resetauthorization.hash = tL_authorization.hash;
                i2 = ((org.telegram.ui.ActionBar.e) ohaVar.a).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(resetauthorization, new cq7(ohaVar, tL_authorization, b2));
                ((yfa) obj3).d.dismiss();
                break;
            case 13:
                bqa bqaVar = (bqa) obj3;
                ArrayList arrayList = (ArrayList) obj;
                ((zcb) obj2).F(arrayList);
                c41.b0(bqaVar.y1).Q(R.raw.ic_delete, 36, ag6.G(arrayList.size(), "BotPreviewsDeleted", new Object[0])).j();
                bqaVar.F(false);
                break;
            case 16:
                ((fhb) obj3).B0((dhb) obj2, (Runnable) obj, true);
                break;
            case 17:
                f0 f0Var = (f0) obj3;
                if (lvb.j0(((g0) obj2).d, (jvb) obj, true)) {
                    lvb.r1(false, false);
                    lvb.I1(lvb.I, f0Var.e.f == 1, -1, null);
                    break;
                }
                break;
            case 22:
                c1d c1dVar = (c1d) obj3;
                c cVar = (c) obj;
                if (!((Boolean) obj2).booleanValue()) {
                    cVar.c.C();
                }
                r78.a(cVar.a, new sb((byte) 7), null, null, null, new op0(cVar, new xx9(c1dVar, (c1dVar.getParentLayout() == null || c1dVar.getParentLayout().getFragmentStack().size() <= 1) ? null : (org.telegram.ui.ActionBar.e) c1dVar.getParentLayout().getFragmentStack().get(c1dVar.getParentLayout().getFragmentStack().size() - 2), b2), (byte) 4), false, true, new g54((qk4) null, (z55) null));
                break;
            case 23:
                c cVar2 = (c) obj2;
                k11 g = qdVar.g(i, true, true);
                g.d();
                z0d z0dVar = new z0d((c1d) obj3, g, objArr == true ? 1 : 0);
                c.S("disable backup: getting phrase...");
                cVar2.F(false, true, false, new p((Object) cVar2, (Object) z0dVar, obj, (byte) 18));
                break;
            default:
                x1d x1dVar = (x1d) obj3;
                n52 n52Var = (n52) obj2;
                ii2 ii2Var = (ii2) obj;
                x1dVar.getClass();
                if (n52Var.getText().toString().getBytes(StandardCharsets.UTF_8).length <= 960) {
                    String trim3 = n52Var.getText().toString().trim();
                    x1dVar.h0 = TextUtils.isEmpty(trim3) ? null : trim3;
                    x1dVar.i0 = !ii2Var.b();
                    boolean isEmpty = TextUtils.isEmpty(x1dVar.h0);
                    TextView textView = x1dVar.Q;
                    if (isEmpty) {
                        textView.setVisibility(8);
                    } else {
                        textView.setText(x1dVar.h0);
                        x1dVar.Q.setVisibility(0);
                    }
                    x1dVar.E0();
                    qdVar.dismiss();
                    x1dVar.s0();
                    break;
                } else {
                    int i3 = -x1dVar.p0;
                    x1dVar.p0 = i3;
                    pl.C3(i3, n52Var, null);
                    break;
                }
        }
    }

    @Override // e11
    public final void onRejoinRequested() {
        ((VoIPService) this.b).lambda$onBroadcastStateChanged$18((le2) this.c, (NativeInstance) this.d);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        rn2 rn2Var = (rn2) this.b;
        b61 b61Var = (b61) this.c;
        int[] iArr = (int[]) this.d;
        ef4.b("wear-auth: /answer delivered to " + ((String) rn2Var.e));
        int i = 0;
        b61Var.setLoading(false);
        int i2 = iArr[0];
        ArrayList arrayList = (ArrayList) rn2Var.d;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = a.b;
        }
        if (context != null) {
            org.telegram.ui.ActionBar.e S = LaunchActivity.S();
            hvb resourceProvider = S != null ? S.getResourceProvider() : null;
            ly0 ly0Var = q4d.c;
            if (ly0Var != null) {
                ly0Var.dismiss();
                q4d.c = null;
            }
            ly0 h = io9.h(1, resourceProvider, context, false);
            p4d p4dVar = new p4d(context);
            h.N = p4dVar;
            LinearLayout i3 = io9.i(context, 1);
            p4dVar.addView(i3, j0f.e(-1, -1, rt7.D1));
            TextView b = n8f.b(context, 20.0f, lvb.j5, true, resourceProvider);
            io9.p(b, 17, null, 2131742446);
            i3.addView(b, j0f.s(-1, -2, 49, 32.0f, 24.0f, 32.0f, 9.66f));
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(0);
            while (i < arrayList.size()) {
                qx3 f = ux3.f((String) arrayList.get(i));
                ImageView imageView = new ImageView(context);
                imageView.setImageDrawable(f);
                rt7.i(imageView);
                int M = pl.M(80.0f);
                int i4 = lvb.Fi;
                ShapeDrawable K = lvb.K(M, lvb.p1(0.15f, lvb.v0(i4, resourceProvider)));
                fwb K2 = jwb.K(0.15f, i4);
                imageView.setBackground(K);
                jwb.j(imageView, K, K2, null, resourceProvider);
                linearLayout.addView(imageView, j0f.k(i == 0 ? 0.0f : 5.0f, 0.0f, 0.0f, 0.0f, 80, 80));
                i++;
            }
            i3.addView(linearLayout, j0f.t(-2, -2, 49, 32, 12, 32, 12));
            b61 i5 = wub.i(24, resourceProvider, context, true);
            i5.setText(ag6.M0(2131742445, null));
            i3.addView(i5, j0f.t(-1, 48, 7, 12, 12, 12, 8));
            int i6 = lvb.a7;
            h.p0(i6);
            h.H(i6);
            q4d.c = h;
            h.show();
            i5.setOnClickListener(new ie((Object) i5, i2, (Object) h, (byte) 23));
        }
    }

    @Override // ll3
    public final boolean r(rl3 rl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, f7c f7cVar) {
        long j;
        int i3;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 2:
                ArrayList arrayList2 = (ArrayList) obj2;
                bw1 bw1Var = (bw1) obj;
                PhotoViewer photoViewer = ((ph8) obj3).b;
                if (arrayList.size() > 1 || ((zj7) arrayList.get(0)).a == nic.h(photoViewer.U).e() || charSequence != null) {
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        long j2 = ((zj7) arrayList.get(i4)).a;
                        if (charSequence != null) {
                            j = j2;
                            kea.B(photoViewer.U).q0(iea.b(charSequence.toString(), j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                        } else {
                            j = j2;
                        }
                        kea.B(photoViewer.U).p0(arrayList2, j, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                    }
                    rl3Var.finishFragment();
                    if (bw1Var != null) {
                        bw1Var.i6();
                        UndoView undoView = bw1Var.N3;
                        if (undoView != null) {
                            if (arrayList.size() == 1) {
                                undoView.m(((zj7) arrayList.get(0)).a, Integer.valueOf(arrayList2.size()), 53);
                                break;
                            } else {
                                undoView.k(0L, 53, Integer.valueOf(arrayList2.size()), Integer.valueOf(arrayList.size()), null, null);
                                break;
                            }
                        }
                    }
                } else {
                    zj7 zj7Var = (zj7) arrayList.get(0);
                    long j3 = zj7Var.a;
                    Bundle l = zt2.l("scrollToTopOnResume", true);
                    if (uh3.B(j3)) {
                        l.putInt("enc_id", (int) (j3 & 4294967295L));
                    } else if (uh3.D(j3)) {
                        l.putLong("user_id", j3);
                    } else {
                        l.putLong("chat_id", -j3);
                    }
                    bw1 bw1Var2 = new bw1(l);
                    if (zj7Var.b != 0) {
                        tr4.a(bw1Var2, zj7Var);
                    }
                    if (((LaunchActivity) photoViewer.E).u0(bw1Var2, true, false)) {
                        bw1Var2.cc(arrayList2);
                        break;
                    } else {
                        rl3Var.finishFragment();
                        break;
                    }
                }
                break;
            case 3:
                sx8 sx8Var = (sx8) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                rl3 rl3Var2 = (rl3) obj;
                long j4 = ((zj7) arrayList.get(0)).a;
                ProfileActivity profileActivity = sx8Var.b;
                i3 = ((org.telegram.ui.ActionBar.e) profileActivity).currentAccount;
                TLRPC.Chat M0 = kh7.s1(i3).M0(Long.valueOf(-j4));
                if (M0 == null || (!M0.creator && ((tL_chatAdminRights = M0.admin_rights) == null || !tL_chatAdminRights.add_admins))) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                    String M02 = ag6.M0(2131754456, null);
                    qd qdVar = alertDialog$Builder.a;
                    qdVar.S = M02;
                    qdVar.U = pl.U2(ag6.a0("AddMembersAlertNamesText", null, 2131754392, bjc.r(user), M0 == null ? "" : M0.title));
                    alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                    alertDialog$Builder.j(ag6.M0(2131754456, null), new zo1((Object) sx8Var, j4, (org.telegram.ui.ActionBar.e) rl3Var, (Object) user, (byte) 8));
                    profileActivity.showDialog(qdVar);
                    break;
                } else {
                    profileActivity.getMessagesController().I(M0, user, new ot0((Object) sx8Var, j4, (Object) rl3Var2, (byte) 7));
                    break;
                }
                break;
            default:
                d2b d2bVar = (d2b) obj3;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                rl3 rl3Var3 = (rl3) obj;
                if (arrayList.isEmpty()) {
                    break;
                } else {
                    long j5 = ((zj7) arrayList.get(0)).a;
                    Long l2 = (Long) qg2.e(d2bVar.a).r.get(tL_starGiftUnique.slug);
                    long longValue = l2 != null ? l2.longValue() : 0L;
                    if (longValue != 0 && longValue != j5) {
                        rj.k0(d2bVar.getContext(), d2bVar.H0, d2bVar.a, tL_starGiftUnique, longValue, new s79((Object) d2bVar, j5, (TLObject) tL_starGiftUnique, (Object) rl3Var3, (byte) 4));
                        break;
                    } else {
                        qg2.e(d2bVar.a).q(j5, new owb(null, tL_starGiftUnique.slug), null, true);
                        rl3Var3.presentFragment(bw1.ga(j5), true);
                        break;
                    }
                }
                break;
        }
        return true;
    }

    @Override // ll3
    public final boolean t(rl3 rl3Var) {
        byte b = this.a;
        return false;
    }

    public /* synthetic */ wa8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // qr5
    public final void L(ImageReceiver imageReceiver) {
    }

    @Override // qr5
    public final void z0(int i, Drawable drawable) {
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeCallable
    public final Object call() {
        RtpSender lambda$createSender$20;
        lambda$createSender$20 = ((PeerConnection) this.b).lambda$createSender$20((String) this.c, (String) this.d);
        return lambda$createSender$20;
    }
}
