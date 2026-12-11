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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class zb8 implements NativeLifecycleLock.NativeCallable, xk7, ul3, yh9, g62, ud, pz9, jfc, pkb, at5, lvc, qk7, o11, OnSuccessListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ zb8(IOnDoneCallback iOnDoneCallback, Object obj, String str, byte b) {
        this.a = b;
        this.b = iOnDoneCallback;
        this.d = obj;
        this.c = str;
    }

    @Override // ul3
    public final boolean F() {
        byte b = this.a;
        return false;
    }

    @Override // xk7
    public final void a(String str) {
        ud8 ud8Var = (ud8) this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
        e83 e83Var = (e83) this.d;
        zd8 zd8Var = ud8Var.x;
        zd8Var.getStoriesController().q(zd8Var.b1, str, new xs7((Object) ud8Var, (Object) storyItem, (Object) e83Var, (byte) 4));
    }

    @Override // at5
    public final void a0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Bitmap bitmap;
        jzb jzbVar = (jzb) this.b;
        lg2 lg2Var = (lg2) this.c;
        TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) this.d;
        ys5 p = imageReceiver.p();
        if (!z || p == null || (bitmap = p.c) == null) {
            return;
        }
        Drawable drawable = lg2Var.b;
        if (drawable instanceof xm7) {
            xm7 xm7Var = (xm7) drawable;
            TLRPC.WallPaperSettings wallPaperSettings = wallPaper.settings;
            xm7Var.u((wallPaperSettings == null || wallPaperSettings.intensity >= 0) ? 100 : -100, jzb.f(bitmap));
            xm7Var.v(jzbVar.M);
            jzbVar.invalidate();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x007d A[SYNTHETIC] */
    @Override // pz9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object apply(Object obj) {
        long insert;
        Cursor cursor;
        rz9 rz9Var;
        xj6 xj6Var;
        byte b = this.a;
        int i = 6;
        int i2 = 5;
        int i3 = 4;
        int i4 = 3;
        xj6 xj6Var2 = xj6.d;
        int i5 = 2;
        int i6 = 1;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        int i7 = 0;
        switch (b) {
            case 8:
                rz9 rz9Var2 = (rz9) obj4;
                za0 za0Var = (za0) obj3;
                t54 t54Var = za0Var.c;
                String str = za0Var.a;
                bc0 bc0Var = (bc0) obj2;
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                long simpleQueryForLong = rz9Var2.a().compileStatement("PRAGMA page_size").simpleQueryForLong() * rz9Var2.a().compileStatement("PRAGMA page_count").simpleQueryForLong();
                ab0 ab0Var = rz9Var2.d;
                if (simpleQueryForLong >= ab0Var.a) {
                    rz9Var2.e(1L, xj6Var2, str);
                    return -1L;
                }
                Long b2 = rz9.b(sQLiteDatabase, bc0Var);
                if (b2 != null) {
                    insert = b2.longValue();
                } else {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("backend_name", bc0Var.a);
                    contentValues.put("priority", Integer.valueOf(ku8.a(bc0Var.c)));
                    contentValues.put("next_request_ms", (Integer) 0);
                    byte[] bArr = bc0Var.b;
                    if (bArr != null) {
                        contentValues.put("extras", Base64.encodeToString(bArr, 0));
                    }
                    insert = sQLiteDatabase.insert("transport_contexts", null, contentValues);
                }
                int i8 = ab0Var.e;
                byte[] bArr2 = t54Var.b;
                boolean z = bArr2.length <= i8;
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("context_id", Long.valueOf(insert));
                contentValues2.put("transport_name", str);
                contentValues2.put("timestamp_ms", Long.valueOf(za0Var.d));
                contentValues2.put("uptime_ms", Long.valueOf(za0Var.e));
                contentValues2.put("payload_encoding", t54Var.a.a);
                contentValues2.put("code", za0Var.b);
                contentValues2.put("num_attempts", (Integer) 0);
                contentValues2.put("inline", Boolean.valueOf(z));
                contentValues2.put("payload", z ? bArr2 : new byte[0]);
                contentValues2.put("product_id", za0Var.g);
                contentValues2.put("pseudonymous_id", za0Var.h);
                contentValues2.put("experiment_ids_clear_blob", za0Var.i);
                contentValues2.put("experiment_ids_encrypted_blob", za0Var.j);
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
                for (Map.Entry entry : DesugarCollections.unmodifiableMap(za0Var.f).entrySet()) {
                    ContentValues contentValues4 = new ContentValues();
                    contentValues4.put("event_id", Long.valueOf(insert2));
                    contentValues4.put("name", (String) entry.getKey());
                    contentValues4.put("value", (String) entry.getValue());
                    sQLiteDatabase.insert("event_metadata", null, contentValues4);
                }
                return Long.valueOf(insert2);
            case 9:
                rz9 rz9Var3 = (rz9) obj4;
                ArrayList arrayList = (ArrayList) obj3;
                bc0 bc0Var2 = (bc0) obj2;
                Cursor cursor2 = (Cursor) obj;
                while (cursor2.moveToNext()) {
                    long j = cursor2.getLong(0);
                    int i10 = cursor2.getInt(7) != 0 ? i6 : 0;
                    ya0 ya0Var = new ya0();
                    ya0Var.h = new HashMap();
                    String string = cursor2.getString(i6);
                    if (string == null) {
                        t8d.i("Null transportName");
                        return null;
                    }
                    ya0Var.a = string;
                    ya0Var.f = Long.valueOf(cursor2.getLong(i5));
                    ya0Var.g = Long.valueOf(cursor2.getLong(3));
                    if (i10 != 0) {
                        String string2 = cursor2.getString(4);
                        ya0Var.e = new t54(string2 == null ? rz9.f : new x54(string2), cursor2.getBlob(5));
                        rz9Var = rz9Var3;
                    } else {
                        String string3 = cursor2.getString(4);
                        x54 x54Var = string3 == null ? rz9.f : new x54(string3);
                        Cursor query = rz9Var3.a().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j)}, null, null, "sequence_num");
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
                                rz9 rz9Var4 = rz9Var3;
                                cursor = query;
                                try {
                                    System.arraycopy(bArr4, 0, bArr3, i13, bArr4.length);
                                    i13 += bArr4.length;
                                    i12++;
                                    query = cursor;
                                    rz9Var3 = rz9Var4;
                                } catch (Throwable th) {
                                    th = th;
                                    cursor.close();
                                    throw th;
                                }
                            }
                            rz9Var = rz9Var3;
                            query.close();
                            ya0Var.e = new t54(x54Var, bArr3);
                        } catch (Throwable th2) {
                            th = th2;
                            cursor = query;
                        }
                    }
                    if (!cursor2.isNull(6)) {
                        ya0Var.c = Integer.valueOf(cursor2.getInt(6));
                    }
                    if (!cursor2.isNull(8)) {
                        ya0Var.d = Integer.valueOf(cursor2.getInt(8));
                    }
                    if (!cursor2.isNull(9)) {
                        ya0Var.b = cursor2.getString(9);
                    }
                    if (!cursor2.isNull(10)) {
                        ya0Var.i = cursor2.getBlob(10);
                    }
                    if (!cursor2.isNull(11)) {
                        ya0Var.j = cursor2.getBlob(11);
                    }
                    arrayList.add(new ob0(j, bc0Var2, ya0Var.b()));
                    rz9Var3 = rz9Var;
                    i5 = 2;
                    i6 = 1;
                }
                return null;
            default:
                rz9 rz9Var5 = (rz9) obj4;
                HashMap hashMap = (HashMap) obj3;
                k7d k7dVar = (k7d) obj2;
                ArrayList arrayList3 = (ArrayList) k7dVar.b;
                Cursor cursor3 = (Cursor) obj;
                rz9Var5.getClass();
                while (cursor3.moveToNext()) {
                    String string4 = cursor3.getString(i7);
                    int i14 = cursor3.getInt(1);
                    xj6 xj6Var3 = xj6.b;
                    if (i14 != 0) {
                        if (i14 == 1) {
                            xj6Var3 = xj6.c;
                        } else if (i14 == 2) {
                            xj6Var = xj6Var2;
                            long j2 = cursor3.getLong(2);
                            if (hashMap.containsKey(string4)) {
                                hashMap.put(string4, new ArrayList());
                            }
                            ((List) hashMap.get(string4)).add(new yj6(j2, xj6Var));
                            i = 6;
                            i2 = 5;
                            i3 = 4;
                            i4 = 3;
                            i7 = 0;
                        } else if (i14 == i4) {
                            xj6Var3 = xj6.e;
                        } else if (i14 == i3) {
                            xj6Var3 = xj6.f;
                        } else if (i14 == i2) {
                            xj6Var3 = xj6.h;
                        } else if (i14 == i) {
                            xj6Var3 = xj6.n;
                        } else {
                            v1f.a(Integer.valueOf(i14), "SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN");
                        }
                    }
                    xj6Var = xj6Var3;
                    long j22 = cursor3.getLong(2);
                    if (hashMap.containsKey(string4)) {
                    }
                    ((List) hashMap.get(string4)).add(new yj6(j22, xj6Var));
                    i = 6;
                    i2 = 5;
                    i3 = 4;
                    i4 = 3;
                    i7 = 0;
                }
                for (Map.Entry entry2 : hashMap.entrySet()) {
                    int i15 = ak6.c;
                    arrayList3.add(new ak6((String) entry2.getKey(), DesugarCollections.unmodifiableList((List) entry2.getValue())));
                }
                long d = rz9Var5.b.d();
                SQLiteDatabase a = rz9Var5.a();
                a.beginTransaction();
                try {
                    Cursor rawQuery = a.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]);
                    try {
                        rawQuery.moveToNext();
                        e0c e0cVar = new e0c(rawQuery.getLong(0), d);
                        rawQuery.close();
                        a.setTransactionSuccessful();
                        a.endTransaction();
                        k7dVar.a = e0cVar;
                        k7dVar.c = new f55(new ldb(rz9Var5.a().compileStatement("PRAGMA page_size").simpleQueryForLong() * rz9Var5.a().compileStatement("PRAGMA page_count").simpleQueryForLong(), ab0.f.a));
                        k7dVar.d = (String) rz9Var5.e.get();
                        return new gl2((e0c) k7dVar.a, DesugarCollections.unmodifiableList(arrayList3), (f55) k7dVar.c, (String) k7dVar.d);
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

    @Override // g62
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        ko9 ko9Var = (ko9) this.b;
        wl0 wl0Var = (wl0) this.c;
        b32 b32Var = (b32) this.d;
        if (messageMedia == null || messageMedia.geo == null) {
            return;
        }
        oo9 oo9Var = ko9Var.Q.S3;
        if (oo9Var != null) {
            oo9Var.d();
        }
        TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) wl0Var.b;
        pageblockmap.geo = messageMedia.geo;
        pageblockmap.zoom = 15;
        if (pageblockmap.w <= 0 || pageblockmap.h <= 0) {
            pageblockmap.w = 600;
            pageblockmap.h = 400;
        }
        oo9 oo9Var2 = ko9Var.Q.S3;
        if (oo9Var2 != null) {
            oo9Var2.h();
        }
        b32Var.W(true);
        ko9Var.Q.post(new qn9(ko9Var, wl0Var, (byte) 0));
    }

    @Override // lvc
    public final void c(mvc mvcVar) {
        vsc vscVar = (vsc) this.b;
        VoIPService voIPService = (VoIPService) this.c;
        nvc nvcVar = (nvc) this.d;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            am.r(vscVar.S0);
            vscVar.R0 = false;
            if (vscVar.w0.isTouchExplorationEnabled()) {
                mvcVar.announceForAccessibility(voIPService.isFrontFaceCamera() ? jh6.M0(2131754726, null) : jh6.M0(2131754725, null));
            }
            nvcVar.d(2, !voIPService.isFrontFaceCamera(), false);
            sharedInstance.switchCamera();
        }
    }

    @Override // yh9
    public final void call() {
        q41 q41Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.b;
        switch (b) {
            case 4:
                String str = (String) obj;
                if (obj2 == null) {
                    q41Var = null;
                } else {
                    try {
                        q41Var = new q41(obj2);
                    } catch (d51 e) {
                        e.f(iOnDoneCallback, str, e);
                        return;
                    }
                }
                iOnDoneCallback.onSuccess(q41Var);
                break;
            default:
                String str2 = (String) obj;
                try {
                    iOnDoneCallback.onFailure(new q41(new FailureResponse((Exception) obj2)));
                    break;
                } catch (d51 e2) {
                    Log.e("CarApp.Dispatch", "Serialization failure in ".concat(str2), e2);
                }
        }
    }

    @Override // qk7
    public final void f(boolean z) {
        TLRPC.Chat chat = (TLRPC.Chat) this.b;
        org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) this.c;
        gtc.l(chat, null, true, null, eVar.getParentActivity(), eVar, (k5) this.d);
    }

    @Override // jfc
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((s9a) this.b).T0((TLRPC.User) this.c, tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.d);
    }

    @Override // pkb
    public final void l(Canvas canvas, RectF rectF, float f) {
        hra hraVar = (hra) this.b;
        fe9 fe9Var = (fe9) this.c;
        int[] iArr = (int[]) this.d;
        hraVar.c(canvas, rectF, f);
        hraVar.f(canvas, rectF, f);
        if (hraVar.h) {
            hraVar.b(canvas, rectF, f);
        } else {
            hraVar.e(canvas, rectF, f);
        }
        if (fe9Var != null && fe9Var.b0 && fe9Var.getVisibility() == 0) {
            canvas.saveLayerAlpha(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), (int) (f * 255.0f), 31);
            canvas.translate(iArr[0], iArr[1]);
            fe9Var.draw(canvas);
            canvas.restore();
        }
    }

    @Override // o11
    public final void onRejoinRequested() {
        ((VoIPService) this.b).lambda$onBroadcastStateChanged$18((te2) this.c, (NativeInstance) this.d);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        ao2 ao2Var = (ao2) this.b;
        l61 l61Var = (l61) this.c;
        int[] iArr = (int[]) this.d;
        lf4.b("wear-auth: /answer delivered to " + ((String) ao2Var.e));
        int i = 0;
        l61Var.setLoading(false);
        int i2 = iArr[0];
        ArrayList arrayList = (ArrayList) ao2Var.d;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        Context context = LaunchActivity.I1;
        if (context == null) {
            context = a.b;
        }
        if (context != null) {
            org.telegram.ui.ActionBar.e S = LaunchActivity.S();
            ewb resourceProvider = S != null ? S.getResourceProvider() : null;
            vy0 vy0Var = i5d.c;
            if (vy0Var != null) {
                vy0Var.dismiss();
                i5d.c = null;
            }
            vy0 h = gp9.h(1, resourceProvider, context, false);
            h5d h5dVar = new h5d(context);
            h.N = h5dVar;
            LinearLayout j = gp9.j(context, 1);
            h5dVar.addView(j, b1f.e(-1, -1, ru7.D1));
            TextView b = e9f.b(context, 20.0f, jwb.j5, true, resourceProvider);
            gp9.q(b, 17, null, 2131742424);
            j.addView(b, b1f.s(-1, -2, 49, 32.0f, 24.0f, 32.0f, 9.66f));
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(0);
            while (i < arrayList.size()) {
                wx3 f = ay3.f((String) arrayList.get(i));
                ImageView imageView = new ImageView(context);
                imageView.setImageDrawable(f);
                ru7.i(imageView);
                int M = am.M(80.0f);
                int i3 = jwb.Di;
                ShapeDrawable K = jwb.K(M, jwb.r1(0.15f, jwb.w0(i3, resourceProvider)));
                dxb K2 = hxb.K(0.15f, i3);
                imageView.setBackground(K);
                hxb.j(imageView, K, K2, null, resourceProvider);
                linearLayout.addView(imageView, b1f.k(i == 0 ? 0.0f : 5.0f, 0.0f, 0.0f, 0.0f, 80, 80));
                i++;
            }
            j.addView(linearLayout, b1f.t(-2, -2, 49, 32, 12, 32, 12));
            l61 i4 = gwb.i(24, resourceProvider, context, true);
            i4.setText(jh6.M0(2131742423, null));
            j.addView(i4, b1f.t(-1, 48, 7, 12, 12, 12, 8));
            int i5 = jwb.a7;
            h.p0(i5);
            h.H(i5);
            i5d.c = h;
            h.show();
            i4.setOnClickListener(new te((Object) i4, i2, (Object) h, (byte) 23));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ud
    public final void p(ce ceVar, int i) {
        int i2;
        byte b = this.a;
        Object[] objArr = 0;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 7:
                kq9 kq9Var = (kq9) obj;
                String trim = ((EditTextBoldCursor) obj3).getText().toString().trim();
                String trim2 = ((EditTextBoldCursor) obj2).getText().toString().trim();
                if (!TextUtils.isEmpty(trim) && !TextUtils.isEmpty(trim2)) {
                    switch (kq9Var.a) {
                        case 0:
                            zp9 zp9Var = kq9Var.b;
                            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = new TL_keyboard.TL_inlineButtonTypeUrl();
                            tL_inlineButtonTypeUrl.url = trim2;
                            zp9Var.a(trim, tL_inlineButtonTypeUrl);
                            break;
                        default:
                            zp9 zp9Var2 = kq9Var.b;
                            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = new TL_keyboard.TL_inlineButtonTypeCopy();
                            tL_inlineButtonTypeCopy.copy_text = trim2;
                            zp9Var2.a(trim, tL_inlineButtonTypeCopy);
                            break;
                    }
                }
                break;
            case 12:
                nia niaVar = (nia) obj2;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) obj;
                TL_account.resetAuthorization resetauthorization = new TL_account.resetAuthorization();
                resetauthorization.hash = tL_authorization.hash;
                i2 = ((org.telegram.ui.ActionBar.e) niaVar.a).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(resetauthorization, new dr7(niaVar, tL_authorization, (byte) 22));
                ((wga) obj3).d.dismiss();
                break;
            case 13:
                era eraVar = (era) obj3;
                ArrayList arrayList = (ArrayList) obj;
                ((zdb) obj2).F(arrayList);
                m41.b0(eraVar.y1).Q(R.raw.ic_delete, 36, jh6.G(arrayList.size(), "BotPreviewsDeleted", new Object[0])).j();
                eraVar.F(false);
                break;
            case 16:
                ((eib) obj3).B0((cib) obj2, (Runnable) obj, true);
                break;
            case 17:
                f0 f0Var = (f0) obj3;
                if (jwb.j0(((g0) obj2).d, (hwb) obj, true)) {
                    jwb.t1(false, false);
                    jwb.K1(jwb.I, f0Var.e.f == 1, -1, null);
                    break;
                }
                break;
            case 22:
                t1d t1dVar = (t1d) obj3;
                c cVar = (c) obj;
                if (!((Boolean) obj2).booleanValue()) {
                    cVar.c.C();
                }
                t88.a(cVar.a, new ub((byte) 7), null, null, null, new zp0(cVar, new yn9(t1dVar, (t1dVar.getParentLayout() == null || t1dVar.getParentLayout().getFragmentStack().size() <= 1) ? null : (org.telegram.ui.ActionBar.e) t1dVar.getParentLayout().getFragmentStack().get(t1dVar.getParentLayout().getFragmentStack().size() - 2), (byte) 24), (byte) 4), false, true, new m54((wk4) null, (j75) null));
                break;
            case 23:
                c cVar2 = (c) obj2;
                u11 h = ceVar.h(i, true, true);
                h.d();
                q1d q1dVar = new q1d((t1d) obj3, h, objArr == true ? 1 : 0);
                c.S("disable backup: getting phrase...");
                cVar2.F(false, true, false, new p((Object) cVar2, (Object) q1dVar, obj, (byte) 18));
                break;
            default:
                p2d p2dVar = (p2d) obj3;
                s52 s52Var = (s52) obj2;
                ri2 ri2Var = (ri2) obj;
                p2dVar.getClass();
                if (s52Var.getText().toString().getBytes(StandardCharsets.UTF_8).length <= 960) {
                    String trim3 = s52Var.getText().toString().trim();
                    p2dVar.h0 = TextUtils.isEmpty(trim3) ? null : trim3;
                    p2dVar.i0 = !ri2Var.b();
                    boolean isEmpty = TextUtils.isEmpty(p2dVar.h0);
                    TextView textView = p2dVar.Q;
                    if (isEmpty) {
                        textView.setVisibility(8);
                    } else {
                        textView.setText(p2dVar.h0);
                        p2dVar.Q.setVisibility(0);
                    }
                    p2dVar.F0();
                    ceVar.dismiss();
                    p2dVar.t0();
                    break;
                } else {
                    int i3 = -p2dVar.p0;
                    p2dVar.p0 = i3;
                    am.D3(i3, s52Var, null);
                    break;
                }
        }
    }

    @Override // ul3
    public final boolean t(am3 am3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, z7c z7cVar) {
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
                hw1 hw1Var = (hw1) obj;
                PhotoViewer photoViewer = ((si8) obj3).b;
                if (arrayList.size() > 1 || ((yk7) arrayList.get(0)).a == djc.h(photoViewer.U).e() || charSequence != null) {
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        long j2 = ((yk7) arrayList.get(i4)).a;
                        if (charSequence != null) {
                            j = j2;
                            ifa.B(photoViewer.U).q0(gfa.b(charSequence.toString(), j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                        } else {
                            j = j2;
                        }
                        ifa.B(photoViewer.U).p0(arrayList2, j, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                    }
                    am3Var.finishFragment();
                    if (hw1Var != null) {
                        hw1Var.j6();
                        UndoView undoView = hw1Var.N3;
                        if (undoView != null) {
                            if (arrayList.size() == 1) {
                                undoView.m(((yk7) arrayList.get(0)).a, Integer.valueOf(arrayList2.size()), 53);
                                break;
                            } else {
                                undoView.k(0L, 53, Integer.valueOf(arrayList2.size()), Integer.valueOf(arrayList.size()), null, null);
                                break;
                            }
                        }
                    }
                } else {
                    yk7 yk7Var = (yk7) arrayList.get(0);
                    long j3 = yk7Var.a;
                    Bundle k = ku2.k("scrollToTopOnResume", true);
                    if (fi3.B(j3)) {
                        k.putInt("enc_id", (int) (j3 & 4294967295L));
                    } else if (fi3.D(j3)) {
                        k.putLong("user_id", j3);
                    } else {
                        k.putLong("chat_id", -j3);
                    }
                    hw1 hw1Var2 = new hw1(k);
                    if (yk7Var.b != 0) {
                        zr4.a(hw1Var2, yk7Var);
                    }
                    if (((LaunchActivity) photoViewer.E).u0(hw1Var2, true, false)) {
                        hw1Var2.ec(arrayList2);
                        break;
                    } else {
                        am3Var.finishFragment();
                        break;
                    }
                }
                break;
            case 3:
                zy8 zy8Var = (zy8) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                am3 am3Var2 = (am3) obj;
                long j4 = ((yk7) arrayList.get(0)).a;
                ProfileActivity profileActivity = zy8Var.b;
                i3 = ((org.telegram.ui.ActionBar.e) profileActivity).currentAccount;
                TLRPC.Chat M0 = li7.s1(i3).M0(Long.valueOf(-j4));
                if (M0 == null || (!M0.creator && ((tL_chatAdminRights = M0.admin_rights) == null || !tL_chatAdminRights.add_admins))) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                    String M02 = jh6.M0(2131754456, null);
                    ce ceVar = alertDialog$Builder.a;
                    ceVar.S = M02;
                    ceVar.U = am.V2(jh6.a0("AddMembersAlertNamesText", null, 2131754392, rjc.r(user), M0 == null ? "" : M0.title));
                    alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                    alertDialog$Builder.j(jh6.M0(2131754456, null), new hp1((Object) zy8Var, j4, (org.telegram.ui.ActionBar.e) am3Var, (Object) user, (byte) 8));
                    profileActivity.showDialog(ceVar);
                    break;
                } else {
                    profileActivity.getMessagesController().I(M0, user, new yt0((Object) zy8Var, j4, (Object) am3Var2, (byte) 7));
                    break;
                }
                break;
            default:
                d3b d3bVar = (d3b) obj3;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                am3 am3Var3 = (am3) obj;
                if (arrayList.isEmpty()) {
                    break;
                } else {
                    long j5 = ((yk7) arrayList.get(0)).a;
                    Long l = (Long) yg2.e(d3bVar.a).r.get(tL_starGiftUnique.slug);
                    long longValue = l != null ? l.longValue() : 0L;
                    if (longValue != 0 && longValue != j5) {
                        ck.k0(d3bVar.getContext(), d3bVar.H0, d3bVar.a, tL_starGiftUnique, longValue, new x89((Object) d3bVar, j5, (TLObject) tL_starGiftUnique, (Object) am3Var3, (byte) 5));
                        break;
                    } else {
                        yg2.e(d3bVar.a).q(j5, new mxb(null, tL_starGiftUnique.slug), null, true);
                        am3Var3.presentFragment(hw1.ha(j5), true);
                        break;
                    }
                }
                break;
        }
        return true;
    }

    @Override // ul3
    public final boolean u(am3 am3Var) {
        byte b = this.a;
        return false;
    }

    public /* synthetic */ zb8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // at5
    public final void K(ImageReceiver imageReceiver) {
    }

    @Override // at5
    public final void y0(int i, Drawable drawable) {
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeCallable
    public final Object call() {
        RtpSender lambda$createSender$20;
        lambda$createSender$20 = ((PeerConnection) this.b).lambda$createSender$20((String) this.c, (String) this.d);
        return lambda$createSender$20;
    }
}
