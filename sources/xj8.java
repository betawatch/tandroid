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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class xj8 implements NativeLifecycleLock.NativeCallable, qr7, vo3, cq9, i72, wd, n8a, cqc, fub, uy5, a8d, jr7, e21, OnSuccessListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ xj8(IOnDoneCallback iOnDoneCallback, Object obj, String str, byte b) {
        this.a = b;
        this.b = iOnDoneCallback;
        this.d = obj;
        this.c = str;
    }

    @Override // vo3
    public final boolean I() {
        byte b = this.a;
        return false;
    }

    @Override // qr7
    public final void a(String str) {
        sl8 sl8Var = (sl8) this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
        y93 y93Var = (y93) this.d;
        xl8 xl8Var = sl8Var.x;
        xl8Var.getStoriesController().q(xl8Var.f1, str, new a08((Object) sl8Var, (Object) storyItem, (Object) y93Var, (byte) 4));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x007d A[SYNTHETIC] */
    @Override // n8a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object apply(Object obj) {
        long insert;
        Cursor cursor;
        p8a p8aVar;
        dq6 dq6Var;
        byte b = this.a;
        int i = 6;
        int i2 = 5;
        int i3 = 4;
        int i4 = 3;
        dq6 dq6Var2 = dq6.d;
        int i5 = 2;
        int i6 = 1;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        int i7 = 0;
        switch (b) {
            case 8:
                p8a p8aVar2 = (p8a) obj4;
                lb0 lb0Var = (lb0) obj3;
                d94 d94Var = lb0Var.c;
                String str = lb0Var.a;
                nc0 nc0Var = (nc0) obj2;
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                long simpleQueryForLong = p8aVar2.a().compileStatement("PRAGMA page_size").simpleQueryForLong() * p8aVar2.a().compileStatement("PRAGMA page_count").simpleQueryForLong();
                mb0 mb0Var = p8aVar2.d;
                if (simpleQueryForLong >= mb0Var.a) {
                    p8aVar2.e(1L, dq6Var2, str);
                    return -1L;
                }
                Long b2 = p8a.b(sQLiteDatabase, nc0Var);
                if (b2 != null) {
                    insert = b2.longValue();
                } else {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("backend_name", nc0Var.a);
                    contentValues.put("priority", Integer.valueOf(j29.a(nc0Var.c)));
                    contentValues.put("next_request_ms", (Integer) 0);
                    byte[] bArr = nc0Var.b;
                    if (bArr != null) {
                        contentValues.put("extras", Base64.encodeToString(bArr, 0));
                    }
                    insert = sQLiteDatabase.insert("transport_contexts", null, contentValues);
                }
                int i8 = mb0Var.e;
                byte[] bArr2 = d94Var.b;
                boolean z = bArr2.length <= i8;
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("context_id", Long.valueOf(insert));
                contentValues2.put("transport_name", str);
                contentValues2.put("timestamp_ms", Long.valueOf(lb0Var.d));
                contentValues2.put("uptime_ms", Long.valueOf(lb0Var.e));
                contentValues2.put("payload_encoding", d94Var.a.a);
                contentValues2.put("code", lb0Var.b);
                contentValues2.put("num_attempts", (Integer) 0);
                contentValues2.put("inline", Boolean.valueOf(z));
                contentValues2.put("payload", z ? bArr2 : new byte[0]);
                contentValues2.put("product_id", lb0Var.g);
                contentValues2.put("pseudonymous_id", lb0Var.h);
                contentValues2.put("experiment_ids_clear_blob", lb0Var.i);
                contentValues2.put("experiment_ids_encrypted_blob", lb0Var.j);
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
                for (Map.Entry entry : DesugarCollections.unmodifiableMap(lb0Var.f).entrySet()) {
                    ContentValues contentValues4 = new ContentValues();
                    contentValues4.put("event_id", Long.valueOf(insert2));
                    contentValues4.put("name", (String) entry.getKey());
                    contentValues4.put("value", (String) entry.getValue());
                    sQLiteDatabase.insert("event_metadata", null, contentValues4);
                }
                return Long.valueOf(insert2);
            case 9:
                p8a p8aVar3 = (p8a) obj4;
                ArrayList arrayList = (ArrayList) obj3;
                nc0 nc0Var2 = (nc0) obj2;
                Cursor cursor2 = (Cursor) obj;
                while (cursor2.moveToNext()) {
                    long j = cursor2.getLong(0);
                    int i10 = cursor2.getInt(7) != 0 ? i6 : 0;
                    kb0 kb0Var = new kb0();
                    kb0Var.h = new HashMap();
                    String string = cursor2.getString(i6);
                    if (string == null) {
                        ild.c("Null transportName");
                        return null;
                    }
                    kb0Var.a = string;
                    kb0Var.f = Long.valueOf(cursor2.getLong(i5));
                    kb0Var.g = Long.valueOf(cursor2.getLong(3));
                    if (i10 != 0) {
                        String string2 = cursor2.getString(4);
                        kb0Var.e = new d94(string2 == null ? p8a.f : new k94(string2), cursor2.getBlob(5));
                        p8aVar = p8aVar3;
                    } else {
                        String string3 = cursor2.getString(4);
                        k94 k94Var = string3 == null ? p8a.f : new k94(string3);
                        Cursor query = p8aVar3.a().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j)}, null, null, "sequence_num");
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
                                p8a p8aVar4 = p8aVar3;
                                cursor = query;
                                try {
                                    System.arraycopy(bArr4, 0, bArr3, i13, bArr4.length);
                                    i13 += bArr4.length;
                                    i12++;
                                    query = cursor;
                                    p8aVar3 = p8aVar4;
                                } catch (Throwable th) {
                                    th = th;
                                    cursor.close();
                                    throw th;
                                }
                            }
                            p8aVar = p8aVar3;
                            query.close();
                            kb0Var.e = new d94(k94Var, bArr3);
                        } catch (Throwable th2) {
                            th = th2;
                            cursor = query;
                        }
                    }
                    if (!cursor2.isNull(6)) {
                        kb0Var.c = Integer.valueOf(cursor2.getInt(6));
                    }
                    if (!cursor2.isNull(8)) {
                        kb0Var.d = Integer.valueOf(cursor2.getInt(8));
                    }
                    if (!cursor2.isNull(9)) {
                        kb0Var.b = cursor2.getString(9);
                    }
                    if (!cursor2.isNull(10)) {
                        kb0Var.i = cursor2.getBlob(10);
                    }
                    if (!cursor2.isNull(11)) {
                        kb0Var.j = cursor2.getBlob(11);
                    }
                    arrayList.add(new ac0(j, nc0Var2, kb0Var.b()));
                    p8aVar3 = p8aVar;
                    i5 = 2;
                    i6 = 1;
                }
                return null;
            default:
                p8a p8aVar5 = (p8a) obj4;
                HashMap hashMap = (HashMap) obj3;
                zjd zjdVar = (zjd) obj2;
                ArrayList arrayList3 = (ArrayList) zjdVar.c;
                Cursor cursor3 = (Cursor) obj;
                p8aVar5.getClass();
                while (cursor3.moveToNext()) {
                    String string4 = cursor3.getString(i7);
                    int i14 = cursor3.getInt(1);
                    dq6 dq6Var3 = dq6.b;
                    if (i14 != 0) {
                        if (i14 == 1) {
                            dq6Var3 = dq6.c;
                        } else if (i14 == 2) {
                            dq6Var = dq6Var2;
                            long j2 = cursor3.getLong(2);
                            if (hashMap.containsKey(string4)) {
                                hashMap.put(string4, new ArrayList());
                            }
                            ((List) hashMap.get(string4)).add(new eq6(j2, dq6Var));
                            i = 6;
                            i2 = 5;
                            i3 = 4;
                            i4 = 3;
                            i7 = 0;
                        } else if (i14 == i4) {
                            dq6Var3 = dq6.e;
                        } else if (i14 == i3) {
                            dq6Var3 = dq6.f;
                        } else if (i14 == i2) {
                            dq6Var3 = dq6.h;
                        } else if (i14 == i) {
                            dq6Var3 = dq6.n;
                        } else {
                            qef.a(Integer.valueOf(i14), "SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN");
                        }
                    }
                    dq6Var = dq6Var3;
                    long j22 = cursor3.getLong(2);
                    if (hashMap.containsKey(string4)) {
                    }
                    ((List) hashMap.get(string4)).add(new eq6(j22, dq6Var));
                    i = 6;
                    i2 = 5;
                    i3 = 4;
                    i4 = 3;
                    i7 = 0;
                }
                for (Map.Entry entry2 : hashMap.entrySet()) {
                    int i15 = gq6.c;
                    arrayList3.add(new gq6((String) entry2.getKey(), DesugarCollections.unmodifiableList((List) entry2.getValue())));
                }
                long u = p8aVar5.b.u();
                SQLiteDatabase a = p8aVar5.a();
                a.beginTransaction();
                try {
                    Cursor rawQuery = a.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]);
                    try {
                        rawQuery.moveToNext();
                        oac oacVar = new oac(rawQuery.getLong(0), u);
                        rawQuery.close();
                        a.setTransactionSuccessful();
                        a.endTransaction();
                        zjdVar.b = oacVar;
                        zjdVar.d = new ma5(new wmb(p8aVar5.a().compileStatement("PRAGMA page_size").simpleQueryForLong() * p8aVar5.a().compileStatement("PRAGMA page_count").simpleQueryForLong(), mb0.f.a));
                        zjdVar.e = (String) p8aVar5.e.get();
                        return new vm2((oac) zjdVar.b, DesugarCollections.unmodifiableList(arrayList3), (ma5) zjdVar.d, (String) zjdVar.e);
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

    @Override // i72
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        tw9 tw9Var = (tw9) this.b;
        mm0 mm0Var = (mm0) this.c;
        d42 d42Var = (d42) this.d;
        if (messageMedia == null || messageMedia.geo == null) {
            return;
        }
        xw9 xw9Var = tw9Var.T.V3;
        if (xw9Var != null) {
            xw9Var.d();
        }
        TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) mm0Var.b;
        pageblockmap.geo = messageMedia.geo;
        pageblockmap.zoom = 15;
        if (pageblockmap.w <= 0 || pageblockmap.h <= 0) {
            pageblockmap.w = 600;
            pageblockmap.h = 400;
        }
        xw9 xw9Var2 = tw9Var.T.V3;
        if (xw9Var2 != null) {
            xw9Var2.h();
        }
        d42Var.V(true);
        tw9Var.T.post(new zv9(tw9Var, mm0Var, (byte) 0));
    }

    @Override // a8d
    public final void c(b8d b8dVar) {
        i5d i5dVar = (i5d) this.b;
        VoIPService voIPService = (VoIPService) this.c;
        c8d c8dVar = (c8d) this.d;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            cm.r(i5dVar.V0);
            i5dVar.U0 = false;
            if (i5dVar.z0.isTouchExplorationEnabled()) {
                b8dVar.announceForAccessibility(voIPService.isFrontFaceCamera() ? on6.M0(2131754726, null) : on6.M0(2131754725, null));
            }
            c8dVar.d(2, !voIPService.isFrontFaceCamera(), false);
            sharedInstance.switchCamera();
        }
    }

    @Override // cq9
    public final void call() {
        h51 h51Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.b;
        switch (b) {
            case 4:
                String str = (String) obj;
                if (obj2 == null) {
                    h51Var = null;
                } else {
                    try {
                        h51Var = new h51(obj2);
                    } catch (u51 e) {
                        e.f(iOnDoneCallback, str, e);
                        return;
                    }
                }
                iOnDoneCallback.onSuccess(h51Var);
                break;
            default:
                String str2 = (String) obj;
                try {
                    iOnDoneCallback.onFailure(new h51(new FailureResponse((Exception) obj2)));
                    break;
                } catch (u51 e2) {
                    Log.e("CarApp.Dispatch", "Serialization failure in ".concat(str2), e2);
                }
        }
    }

    @Override // cqc
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((wia) this.b).T0((TLRPC.User) this.c, tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.d);
    }

    @Override // jr7
    public final void m(boolean z) {
        TLRPC.Chat chat = (TLRPC.Chat) this.b;
        org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) this.c;
        u5d.l(chat, null, true, null, eVar.getParentActivity(), eVar, (k5) this.d);
    }

    @Override // fub
    public final void o(Canvas canvas, RectF rectF, float f) {
        p0b p0bVar = (p0b) this.b;
        im9 im9Var = (im9) this.c;
        int[] iArr = (int[]) this.d;
        p0bVar.d(canvas, rectF, f);
        p0bVar.g(canvas, rectF, f);
        if (p0bVar.h) {
            p0bVar.c(canvas, rectF, f);
        } else {
            p0bVar.f(canvas, rectF, f);
        }
        if (im9Var != null && im9Var.e0 && im9Var.getVisibility() == 0) {
            canvas.saveLayerAlpha(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), (int) (f * 255.0f), 31);
            canvas.translate(iArr[0], iArr[1]);
            im9Var.draw(canvas);
            canvas.restore();
        }
    }

    @Override // e21
    public final void onRejoinRequested() {
        ((VoIPService) this.b).lambda$onBroadcastStateChanged$18((bg2) this.c, (NativeInstance) this.d);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        pp2 pp2Var = (pp2) this.b;
        f71 f71Var = (f71) this.c;
        int[] iArr = (int[]) this.d;
        pj4.b("wear-auth: /answer delivered to " + ((String) pp2Var.e));
        int i = 0;
        f71Var.setLoading(false);
        int i2 = iArr[0];
        ArrayList arrayList = (ArrayList) pp2Var.d;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        Context context = LaunchActivity.L1;
        if (context == null) {
            context = a.b;
        }
        if (context != null) {
            org.telegram.ui.ActionBar.e S = LaunchActivity.S();
            f6c resourceProvider = S != null ? S.getResourceProvider() : null;
            jz0 jz0Var = xhd.c;
            if (jz0Var != null) {
                jz0Var.dismiss();
                xhd.c = null;
            }
            jz0 i3 = le9.i(1, resourceProvider, context, false);
            whd whdVar = new whd(context);
            i3.Q = whdVar;
            LinearLayout k = le9.k(context, 1);
            whdVar.addView(k, zdf.e(-1, -1, v18.D1));
            TextView b = ymf.b(context, 20.0f, j6c.d5, true, resourceProvider);
            le9.q(b, 17, null, 2131742366);
            k.addView(b, zdf.s(-1, -2, 49, 32.0f, 24.0f, 32.0f, 9.66f));
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(0);
            while (i < arrayList.size()) {
                i14 f = m14.f((String) arrayList.get(i));
                ImageView imageView = new ImageView(context);
                imageView.setImageDrawable(f);
                v18.i(imageView);
                int M = cm.M(80.0f);
                int i4 = j6c.xi;
                ShapeDrawable H = j6c.H(M, j6c.p1(0.15f, j6c.u0(i4, resourceProvider)));
                i7c K = m7c.K(0.15f, i4);
                imageView.setBackground(H);
                m7c.j(imageView, H, K, null, resourceProvider);
                linearLayout.addView(imageView, zdf.k(i == 0 ? 0.0f : 5.0f, 0.0f, 0.0f, 0.0f, 80, 80));
                i++;
            }
            k.addView(linearLayout, zdf.t(-2, -2, 49, 32, 12, 32, 12));
            f71 f2 = cyb.f(24, resourceProvider, context, true);
            f2.setText(on6.M0(2131742365, null));
            k.addView(f2, zdf.t(-1, 48, 7, 12, 12, 12, 8));
            int i5 = j6c.U6;
            i3.o0(i5);
            i3.G(i5);
            xhd.c = i3;
            i3.show();
            f2.setOnClickListener(new ve((Object) f2, i2, (Object) i3, (byte) 23));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // wd
    public final void p(ee eeVar, int i) {
        int i2;
        byte b = this.a;
        Object[] objArr = 0;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 7:
                sy9 sy9Var = (sy9) obj;
                String trim = ((EditTextBoldCursor) obj3).getText().toString().trim();
                String trim2 = ((EditTextBoldCursor) obj2).getText().toString().trim();
                if (!TextUtils.isEmpty(trim) && !TextUtils.isEmpty(trim2)) {
                    switch (sy9Var.a) {
                        case 0:
                            hy9 hy9Var = sy9Var.b;
                            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = new TL_keyboard.TL_inlineButtonTypeUrl();
                            tL_inlineButtonTypeUrl.url = trim2;
                            hy9Var.a(trim, tL_inlineButtonTypeUrl);
                            break;
                        default:
                            hy9 hy9Var2 = sy9Var.b;
                            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = new TL_keyboard.TL_inlineButtonTypeCopy();
                            tL_inlineButtonTypeCopy.copy_text = trim2;
                            hy9Var2.a(trim, tL_inlineButtonTypeCopy);
                            break;
                    }
                }
                break;
            case 12:
                zra zraVar = (zra) obj2;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) obj;
                TL_account.resetAuthorization resetauthorization = new TL_account.resetAuthorization();
                resetauthorization.hash = tL_authorization.hash;
                i2 = ((org.telegram.ui.ActionBar.e) zraVar.a).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(resetauthorization, new ym7(zraVar, tL_authorization, (byte) 23));
                ((jqa) obj3).d.dismiss();
                break;
            case 13:
                m0b m0bVar = (m0b) obj3;
                ArrayList arrayList = (ArrayList) obj;
                ((inb) obj2).F(arrayList);
                d51.b0(m0bVar.i1).Q(R.raw.ic_delete, 36, on6.G(arrayList.size(), "BotPreviewsDeleted", new Object[0])).j();
                m0bVar.E(false);
                break;
            case 16:
                ((urb) obj3).B0((srb) obj2, (Runnable) obj, true);
                break;
            case 17:
                f0 f0Var = (f0) obj3;
                if (j6c.h0(((g0) obj2).d, (h6c) obj, true)) {
                    j6c.r1(false, false);
                    j6c.J1(j6c.I, f0Var.e.f == 1, -1, null);
                    break;
                }
                break;
            case 22:
                jed jedVar = (jed) obj3;
                c cVar = (c) obj;
                if (!((Boolean) obj2).booleanValue()) {
                    cVar.c.C();
                }
                sg8.a(cVar.a, new vb((byte) 7), null, null, null, new pq0(cVar, new tv9(jedVar, (jedVar.getParentLayout() == null || jedVar.getParentLayout().getFragmentStack().size() <= 1) ? null : (org.telegram.ui.ActionBar.e) jedVar.getParentLayout().getFragmentStack().get(jedVar.getParentLayout().getFragmentStack().size() - 2), (byte) 26), (byte) 4), false, true, new w84((cp4) null, (sc5) null));
                break;
            case 23:
                c cVar2 = (c) obj2;
                k21 h = eeVar.h(i, true, true);
                h.d();
                ged gedVar = new ged((jed) obj3, h, objArr == true ? 1 : 0);
                c.S("disable backup: getting phrase...");
                cVar2.F(false, true, false, new o((Object) cVar2, (Object) gedVar, obj, (byte) 18));
                break;
            default:
                ffd ffdVar = (ffd) obj3;
                u62 u62Var = (u62) obj2;
                gk2 gk2Var = (gk2) obj;
                ffdVar.getClass();
                if (u62Var.getText().toString().getBytes(StandardCharsets.UTF_8).length <= 960) {
                    String trim3 = u62Var.getText().toString().trim();
                    ffdVar.k0 = TextUtils.isEmpty(trim3) ? null : trim3;
                    ffdVar.l0 = !gk2Var.b();
                    boolean isEmpty = TextUtils.isEmpty(ffdVar.k0);
                    TextView textView = ffdVar.T;
                    if (isEmpty) {
                        textView.setVisibility(8);
                    } else {
                        textView.setText(ffdVar.k0);
                        ffdVar.T.setVisibility(0);
                    }
                    ffdVar.M0();
                    eeVar.dismiss();
                    ffdVar.A0();
                    break;
                } else {
                    int i3 = -ffdVar.s0;
                    ffdVar.s0 = i3;
                    cm.D3(i3, u62Var, null);
                    break;
                }
        }
    }

    @Override // vo3
    public final boolean t(bp3 bp3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, lic licVar) {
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
                zw1 zw1Var = (zw1) obj;
                PhotoViewer photoViewer = ((pq8) obj3).b;
                if (arrayList.size() > 1 || ((rr7) arrayList.get(0)).a == ztc.h(photoViewer.X).e() || charSequence != null) {
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        long j2 = ((rr7) arrayList.get(i4)).a;
                        if (charSequence != null) {
                            j = j2;
                            noa.B(photoViewer.X).q0(loa.b(charSequence.toString(), j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                        } else {
                            j = j2;
                        }
                        noa.B(photoViewer.X).p0(arrayList2, j, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                    }
                    bp3Var.finishFragment();
                    if (zw1Var != null) {
                        zw1Var.o6();
                        UndoView undoView = zw1Var.Q3;
                        if (undoView != null) {
                            if (arrayList.size() == 1) {
                                undoView.m(((rr7) arrayList.get(0)).a, Integer.valueOf(arrayList2.size()), 53);
                                break;
                            } else {
                                undoView.k(0L, 53, Integer.valueOf(arrayList2.size()), Integer.valueOf(arrayList.size()), null, null);
                                break;
                            }
                        }
                    }
                } else {
                    rr7 rr7Var = (rr7) arrayList.get(0);
                    long j3 = rr7Var.a;
                    Bundle m = xv2.m("scrollToTopOnResume", true);
                    if (gl3.B(j3)) {
                        m.putInt("enc_id", (int) (j3 & 4294967295L));
                    } else if (gl3.D(j3)) {
                        m.putLong("user_id", j3);
                    } else {
                        m.putLong("chat_id", -j3);
                    }
                    zw1 zw1Var2 = new zw1(m);
                    if (rr7Var.b != 0) {
                        lw4.a(zw1Var2, rr7Var);
                    }
                    if (((LaunchActivity) photoViewer.H).u0(zw1Var2, true, false)) {
                        zw1Var2.ic(arrayList2);
                        break;
                    } else {
                        bp3Var.finishFragment();
                        break;
                    }
                }
                break;
            case 3:
                z69 z69Var = (z69) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                bp3 bp3Var2 = (bp3) obj;
                long j4 = ((rr7) arrayList.get(0)).a;
                ProfileActivity profileActivity = z69Var.b;
                i3 = ((org.telegram.ui.ActionBar.e) profileActivity).currentAccount;
                TLRPC.Chat M0 = ep7.s1(i3).M0(Long.valueOf(-j4));
                if (M0 == null || (!M0.creator && ((tL_chatAdminRights = M0.admin_rights) == null || !tL_chatAdminRights.add_admins))) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
                    String M02 = on6.M0(2131754456, null);
                    ee eeVar = alertDialog$Builder.a;
                    eeVar.V = M02;
                    eeVar.X = cm.V2(on6.a0("AddMembersAlertNamesText", null, 2131754392, muc.r(user), M0 == null ? "" : M0.title));
                    alertDialog$Builder.g(on6.M0(2131752564, null), null);
                    alertDialog$Builder.j(on6.M0(2131754456, null), new yp1((Object) z69Var, j4, (org.telegram.ui.ActionBar.e) bp3Var, (Object) user, (byte) 8));
                    profileActivity.showDialog(eeVar);
                    break;
                } else {
                    profileActivity.getMessagesController().I(M0, user, new mu0((Object) z69Var, j4, (Object) bp3Var2, (byte) 7));
                    break;
                }
                break;
            default:
                pcb pcbVar = (pcb) obj3;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                bp3 bp3Var3 = (bp3) obj;
                if (arrayList.isEmpty()) {
                    break;
                } else {
                    long j5 = ((rr7) arrayList.get(0)).a;
                    Long l = (Long) ki2.e(pcbVar.a).r.get(tL_starGiftUnique.slug);
                    long longValue = l != null ? l.longValue() : 0L;
                    if (longValue != 0 && longValue != j5) {
                        ek.k0(pcbVar.getContext(), pcbVar.K0, pcbVar.a, tL_starGiftUnique, longValue, new zg9((Object) pcbVar, j5, (Object) tL_starGiftUnique, (Object) bp3Var3, (byte) 4));
                        break;
                    } else {
                        ki2.e(pcbVar.a).q(j5, new r7c(null, tL_starGiftUnique.slug), null, true);
                        bp3Var3.presentFragment(zw1.ka(j5), true);
                        break;
                    }
                }
                break;
        }
        return true;
    }

    @Override // uy5
    public final void u(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Bitmap bitmap;
        q9c q9cVar = (q9c) this.b;
        xh2 xh2Var = (xh2) this.c;
        TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) this.d;
        sy5 o = imageReceiver.o();
        if (!z || o == null || (bitmap = o.c) == null) {
            return;
        }
        Drawable drawable = xh2Var.b;
        if (drawable instanceof rt7) {
            rt7 rt7Var = (rt7) drawable;
            TLRPC.WallPaperSettings wallPaperSettings = wallPaper.settings;
            rt7Var.v((wallPaperSettings == null || wallPaperSettings.intensity >= 0) ? 100 : -100, q9c.f(bitmap));
            rt7Var.w(q9cVar.P);
            q9cVar.invalidate();
        }
    }

    @Override // vo3
    public final boolean v(bp3 bp3Var) {
        byte b = this.a;
        return false;
    }

    public /* synthetic */ xj8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // uy5
    public final void l(ImageReceiver imageReceiver) {
    }

    @Override // uy5
    public final void E(int i, Drawable drawable) {
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeCallable
    public final Object call() {
        RtpSender lambda$createSender$20;
        lambda$createSender$20 = ((PeerConnection) this.b).lambda$createSender$20((String) this.c, (String) this.d);
        return lambda$createSender$20;
    }
}
