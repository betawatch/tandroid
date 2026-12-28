// default package

import android.accounts.Account;
import android.content.ContentResolver;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.provider.ContactsContract;
import java.util.ArrayList;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class ww2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hx2 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ ww2(hx2 hx2Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = hx2Var;
        this.c = arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x01a3, code lost:
    
        if (r12 != null) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x01a5, code lost:
    
        r12.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x01a8, code lost:
    
        tg4.b("performWriteContactsToPhoneBookInternal " + (java.lang.System.currentTimeMillis() - r17));
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x01bf, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x018e, code lost:
    
        if (r12 != null) goto L83;
     */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01c3  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Cursor cursor;
        long j;
        int i = 0;
        switch (this.a) {
            case 0:
                hx2 hx2Var = this.b;
                ArrayList arrayList = this.c;
                long currentTimeMillis = System.currentTimeMillis();
                try {
                    try {
                        Account account = hx2Var.a;
                        if (!hx2.w() || account == null) {
                            return;
                        }
                        if (!(a.b.checkSelfPermission("android.permission.WRITE_CONTACTS") == 0)) {
                            return;
                        }
                        SharedPreferences sharedPreferences = gj7.w1(hx2Var.currentAccount).d4;
                        boolean z = sharedPreferences.getBoolean("contacts_updated_v7", false);
                        boolean z2 = !z;
                        if (!z) {
                            sharedPreferences.edit().putBoolean("contacts_updated_v7", true).commit();
                        }
                        ContentResolver contentResolver = a.b.getContentResolver();
                        Cursor query = contentResolver.query(ContactsContract.RawContacts.CONTENT_URI, new String[]{"_id", "sync2", "account_name"}, "account_type=?", new String[]{account.type}, "deleted ASC");
                        try {
                            try {
                                xo6 xo6Var = new xo6();
                                if (query == null) {
                                    j = currentTimeMillis;
                                    cursor = query;
                                    break;
                                } else {
                                    xo6 xo6Var2 = new xo6();
                                    ArrayList arrayList2 = new ArrayList();
                                    while (query.moveToNext()) {
                                        long j2 = query.getLong(i);
                                        j = currentTimeMillis;
                                        try {
                                            long j3 = query.getLong(1);
                                            if (j3 != 0) {
                                                if (account.name.equals(query.getString(2))) {
                                                    if (!z || xo6Var2.h(j3) >= 0) {
                                                        arrayList2.add(Long.valueOf(j2));
                                                    } else {
                                                        xo6Var2.k(j3, Long.valueOf(j2));
                                                    }
                                                }
                                                xo6Var.k(j3, Long.valueOf(j2));
                                            }
                                            currentTimeMillis = j;
                                            i = 0;
                                        } catch (Exception e) {
                                            e = e;
                                            cursor = query;
                                            try {
                                                tg4.g(e, true);
                                                break;
                                            } catch (Throwable th) {
                                                th = th;
                                                if (cursor != null) {
                                                    cursor.close();
                                                }
                                                throw th;
                                            }
                                        }
                                    }
                                    j = currentTimeMillis;
                                    query.close();
                                    try {
                                        tg4.b("performWriteContactsToPhoneBookInternal contacts array " + arrayList.size() + " " + z2 + " bookContactsSize=" + xo6Var.m() + " toDelete=" + arrayList2.size() + " currentAccount=" + hx2Var.currentAccount);
                                        if (!arrayList2.isEmpty()) {
                                            hx2Var.k(contentResolver, account, arrayList2, xo6Var2, xo6Var);
                                        }
                                        ArrayList arrayList3 = null;
                                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                            rxb rxbVar = (rxb) arrayList.get(i2);
                                            if (!z || xo6Var.h(rxbVar.user_id) < 0) {
                                                if (arrayList3 == null) {
                                                    arrayList3 = new ArrayList();
                                                }
                                                hx2Var.b(arrayList3, hx2Var.getMessagesController().b2(Long.valueOf(rxbVar.user_id)));
                                                if (arrayList3.size() > 450) {
                                                    contentResolver.applyBatch("com.android.contacts", arrayList3);
                                                    arrayList3.clear();
                                                }
                                            }
                                        }
                                        if (arrayList3 != null && !arrayList3.isEmpty()) {
                                            contentResolver.applyBatch("com.android.contacts", arrayList3);
                                            arrayList3.clear();
                                        }
                                        cursor = null;
                                        break;
                                    } catch (Exception e2) {
                                        e = e2;
                                        cursor = null;
                                        tg4.g(e, true);
                                    }
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                cursor = query;
                                if (cursor != null) {
                                }
                                throw th;
                            }
                        } catch (Exception e3) {
                            e = e3;
                            j = currentTimeMillis;
                        }
                    } catch (Exception e4) {
                        e = e4;
                        j = currentTimeMillis;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    cursor = null;
                }
                break;
            case 1:
                hx2 hx2Var2 = this.b;
                ArrayList arrayList4 = this.c;
                int size = arrayList4.size();
                while (i < size) {
                    Object obj = arrayList4.get(i);
                    i++;
                    hx2Var2.j(((qzc) obj).id);
                }
                return;
            default:
                this.b.i(this.c, false);
                return;
        }
    }
}
