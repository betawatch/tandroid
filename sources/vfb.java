// default package

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vfb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xfb b;
    public final /* synthetic */ cm7 c;

    public /* synthetic */ vfb(xfb xfbVar, cm7 cm7Var, byte b) {
        this.a = b;
        this.b = xfbVar;
        this.c = cm7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        xfb xfbVar;
        long j;
        long j2;
        TLRPC.Peer peer;
        byte b = this.a;
        boolean z = true;
        cm7 cm7Var = this.c;
        switch (b) {
            case 0:
                xfb xfbVar2 = this.b;
                long j3 = xfbVar2.d;
                ArrayList arrayList = new ArrayList();
                HashSet hashSet = new HashSet();
                HashSet hashSet2 = new HashSet();
                HashSet hashSet3 = new HashSet();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                SQLiteCursor sQLiteCursor = null;
                try {
                    sQLiteCursor = cm7Var.y(xfbVar2.f, xfbVar2.e, j3);
                    while (sQLiteCursor.next()) {
                        NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(0);
                        if (byteBufferValue != null) {
                            TL_stories.StoryItem TLdeserialize = TL_stories.StoryItem.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(z), z);
                            TLdeserialize.dialogId = j3;
                            TLdeserialize.messageId = TLdeserialize.id;
                            db7 db7Var = new db7(xfbVar2.c, TLdeserialize);
                            ArrayList<TLRPC.PrivacyRule> arrayList5 = TLdeserialize.privacy;
                            xfbVar = xfbVar2;
                            try {
                                int size = arrayList5.size();
                                j = j3;
                                int i = 0;
                                while (i < size) {
                                    TLRPC.PrivacyRule privacyRule = arrayList5.get(i);
                                    i++;
                                    TLRPC.PrivacyRule privacyRule2 = privacyRule;
                                    int i2 = size;
                                    if (privacyRule2 instanceof TLRPC.TL_privacyValueDisallowUsers) {
                                        hashSet2.addAll(((TLRPC.TL_privacyValueDisallowUsers) privacyRule2).users);
                                    } else if (privacyRule2 instanceof TLRPC.TL_privacyValueAllowUsers) {
                                        hashSet2.addAll(((TLRPC.TL_privacyValueAllowUsers) privacyRule2).users);
                                    }
                                    size = i2;
                                }
                                TL_stories.StoryFwdHeader storyFwdHeader = TLdeserialize.fwd_from;
                                if (storyFwdHeader == null || (peer = storyFwdHeader.from) == null) {
                                    j2 = 0;
                                } else {
                                    j2 = 0;
                                    long n = si3.n(peer);
                                    if (n >= 0) {
                                        hashSet2.add(Long.valueOf(n));
                                    } else {
                                        hashSet3.add(Long.valueOf(-n));
                                    }
                                }
                                for (int i3 = 0; i3 < TLdeserialize.media_areas.size(); i3++) {
                                    if (TLdeserialize.media_areas.get(i3) instanceof TL_stories.TL_mediaAreaChannelPost) {
                                        hashSet3.add(Long.valueOf(((TL_stories.TL_mediaAreaChannelPost) TLdeserialize.media_areas.get(i3)).channel_id));
                                    }
                                }
                                TLRPC.Peer peer2 = TLdeserialize.from_id;
                                if (peer2 != null) {
                                    long n2 = si3.n(peer2);
                                    if (n2 >= j2) {
                                        hashSet2.add(Long.valueOf(n2));
                                    } else {
                                        hashSet3.add(Long.valueOf(-n2));
                                    }
                                }
                                db7Var.r0(false);
                                arrayList2.add(db7Var);
                                byteBufferValue.reuse();
                                if (sQLiteCursor.intValue(1) == 1) {
                                    hashSet.add(Integer.valueOf(TLdeserialize.id));
                                }
                                int intValue = sQLiteCursor.intValue(2);
                                if (intValue > 0) {
                                    arrayList.add(Utilities.j(intValue, arrayList.size() - 1, 0), Integer.valueOf(TLdeserialize.id));
                                }
                            } catch (Throwable th) {
                                th = th;
                                try {
                                    cm7Var.p(th, true);
                                    break;
                                } finally {
                                    if (sQLiteCursor != null) {
                                        sQLiteCursor.dispose();
                                    }
                                }
                            }
                        } else {
                            xfbVar = xfbVar2;
                            j = j3;
                        }
                        xfbVar2 = xfbVar;
                        j3 = j;
                        z = true;
                    }
                    xfbVar = xfbVar2;
                    sQLiteCursor.dispose();
                    if (!hashSet2.isEmpty()) {
                        cm7Var.n0(arrayList3, hashSet2);
                    }
                    if (!hashSet3.isEmpty()) {
                        cm7Var.R(TextUtils.join(",", hashSet3), arrayList4);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    xfbVar = xfbVar2;
                }
                bm.f3(new s6a((Object) xfbVar, (Object) arrayList2, (Object) arrayList, (Object) arrayList3, (Object) arrayList4, (Object) hashSet, (byte) 13));
                return;
            default:
                xfb xfbVar3 = this.b;
                try {
                    SQLiteDatabase sQLiteDatabase = cm7Var.b;
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM profile_stories WHERE dialog_id = " + xfbVar3.d + " AND type = " + ((int) xfbVar3.e)).stepThis().dispose();
                } catch (Throwable th3) {
                    cm7Var.p(th3, true);
                }
                bm.f3(new ufb(xfbVar3, (byte) 2));
                return;
        }
    }
}
