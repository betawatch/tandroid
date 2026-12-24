// default package

import android.accounts.Account;
import android.content.ContentResolver;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.provider.ContactsContract;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class yz2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j03 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ yz2(j03 j03Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = j03Var;
        this.c = arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x01a3, code lost:
    
        if (r12 != null) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x01a5, code lost:
    
        r12.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x01a8, code lost:
    
        tk4.b("performWriteContactsToPhoneBookInternal " + (java.lang.System.currentTimeMillis() - r17));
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
                j03 j03Var = this.b;
                ArrayList arrayList = this.c;
                long currentTimeMillis = System.currentTimeMillis();
                try {
                    try {
                        Account account = j03Var.a;
                        if (!j03.w() || account == null) {
                            return;
                        }
                        if (!(a.b.checkSelfPermission("android.permission.WRITE_CONTACTS") == 0)) {
                            return;
                        }
                        SharedPreferences sharedPreferences = pq7.v1(j03Var.currentAccount).d4;
                        boolean z = sharedPreferences.getBoolean("contacts_updated_v7", false);
                        boolean z2 = !z;
                        if (!z) {
                            sharedPreferences.edit().putBoolean("contacts_updated_v7", true).commit();
                        }
                        ContentResolver contentResolver = a.b.getContentResolver();
                        Cursor query = contentResolver.query(ContactsContract.RawContacts.CONTENT_URI, new String[]{"_id", "sync2", "account_name"}, "account_type=?", new String[]{account.type}, "deleted ASC");
                        try {
                            try {
                                mv6 mv6Var = new mv6();
                                if (query == null) {
                                    j = currentTimeMillis;
                                    cursor = query;
                                    break;
                                } else {
                                    mv6 mv6Var2 = new mv6();
                                    ArrayList arrayList2 = new ArrayList();
                                    while (query.moveToNext()) {
                                        long j2 = query.getLong(i);
                                        j = currentTimeMillis;
                                        try {
                                            long j3 = query.getLong(1);
                                            if (j3 != 0) {
                                                if (account.name.equals(query.getString(2))) {
                                                    if (!z || mv6Var2.h(j3) >= 0) {
                                                        arrayList2.add(Long.valueOf(j2));
                                                    } else {
                                                        mv6Var2.k(j3, Long.valueOf(j2));
                                                    }
                                                }
                                                mv6Var.k(j3, Long.valueOf(j2));
                                            }
                                            currentTimeMillis = j;
                                            i = 0;
                                        } catch (Exception e) {
                                            e = e;
                                            cursor = query;
                                            try {
                                                tk4.g(e, true);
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
                                        tk4.b("performWriteContactsToPhoneBookInternal contacts array " + arrayList.size() + " " + z2 + " bookContactsSize=" + mv6Var.m() + " toDelete=" + arrayList2.size() + " currentAccount=" + j03Var.currentAccount);
                                        if (!arrayList2.isEmpty()) {
                                            j03Var.k(contentResolver, account, arrayList2, mv6Var2, mv6Var);
                                        }
                                        ArrayList arrayList3 = null;
                                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                            TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) arrayList.get(i2);
                                            if (!z || mv6Var.h(tL_contact.user_id) < 0) {
                                                if (arrayList3 == null) {
                                                    arrayList3 = new ArrayList();
                                                }
                                                j03Var.b(arrayList3, j03Var.getMessagesController().a2(Long.valueOf(tL_contact.user_id)));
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
                                        tk4.g(e, true);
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
                j03 j03Var2 = this.b;
                ArrayList arrayList4 = this.c;
                int size = arrayList4.size();
                while (i < size) {
                    Object obj = arrayList4.get(i);
                    i++;
                    j03Var2.j(((TLRPC.User) obj).id);
                }
                return;
            default:
                this.b.i(this.c, false);
                return;
        }
    }
}
