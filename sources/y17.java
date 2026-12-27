// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class y17 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c57 b;

    public /* synthetic */ y17(c57 c57Var, byte b) {
        this.a = b;
        this.b = c57Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final c57 c57Var = this.b;
        switch (b) {
            case 0:
                an.h3(new Runnable() { // from class: e37
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        c57 c57Var2 = c57Var;
                        TLObject tLObject2 = tLObject;
                        switch (b3) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    c57 c57Var3 = c57Var;
                                    c57Var3.getUserConfig().h0 = tL_messages_stickerSet.set.short_name;
                                    c57Var3.getUserConfig().l0 = System.currentTimeMillis();
                                    c57Var3.getUserConfig().u(false);
                                    c57Var3.v1(c57Var3.getUserConfig().h0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (c57Var3.currentAccount == aee.w0) {
                                            c57Var3.o1(mz5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    c57Var2.getMessagesStorage().a.b(new b27(c57Var2, (byte) 13));
                                    c57Var2.j0[0].clear();
                                    q28.f(c57Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    break;
                                }
                                break;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    c57 c57Var4 = c57Var;
                                    c57Var4.getUserConfig().f0 = tL_messages_stickerSet2.set.short_name;
                                    c57Var4.getUserConfig().j0 = System.currentTimeMillis();
                                    c57Var4.getUserConfig().u(false);
                                    c57Var4.v1(c57Var4.getUserConfig().f0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    c57Var4.getNotificationCenter().k(q28.Z2, new Object[0]);
                                    break;
                                }
                                break;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof qjc) {
                                    c57Var2.A1(0, currentTimeMillis, null, false);
                                    break;
                                } else if (tLObject2 instanceof pjc) {
                                    pjc pjcVar = (pjc) tLObject2;
                                    c57Var2.A1(pjcVar.hash, currentTimeMillis, pjcVar.reactions, false);
                                    break;
                                }
                                break;
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    c57 c57Var5 = c57Var;
                                    c57Var5.getUserConfig().g0 = tL_messages_stickerSet3.set.short_name;
                                    c57Var5.getUserConfig().k0 = System.currentTimeMillis();
                                    c57Var5.getUserConfig().u(false);
                                    c57Var5.v1(c57Var5.getUserConfig().g0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    c57Var5.getNotificationCenter().k(q28.a3, new Object[0]);
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    c57 c57Var6 = c57Var;
                                    c57Var6.getUserConfig().i0 = tL_messages_stickerSet4.set.short_name;
                                    c57Var6.getUserConfig().m0 = System.currentTimeMillis();
                                    c57Var6.getUserConfig().u(false);
                                    c57Var6.v1(c57Var6.getUserConfig().i0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 1:
                if (tL_error == null) {
                    c57Var.getMessagesController().f4((TLRPC.Updates) tLObject, false);
                    an.h3(new b27(c57Var, (byte) 12));
                    break;
                } else {
                    an.h3(new b27(c57Var, (byte) 11));
                    break;
                }
            case 2:
                final byte b3 = 1;
                an.h3(new Runnable() { // from class: e37
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        c57 c57Var2 = c57Var;
                        TLObject tLObject2 = tLObject;
                        switch (b32) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    c57 c57Var3 = c57Var;
                                    c57Var3.getUserConfig().h0 = tL_messages_stickerSet.set.short_name;
                                    c57Var3.getUserConfig().l0 = System.currentTimeMillis();
                                    c57Var3.getUserConfig().u(false);
                                    c57Var3.v1(c57Var3.getUserConfig().h0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (c57Var3.currentAccount == aee.w0) {
                                            c57Var3.o1(mz5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    c57Var2.getMessagesStorage().a.b(new b27(c57Var2, (byte) 13));
                                    c57Var2.j0[0].clear();
                                    q28.f(c57Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    break;
                                }
                                break;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    c57 c57Var4 = c57Var;
                                    c57Var4.getUserConfig().f0 = tL_messages_stickerSet2.set.short_name;
                                    c57Var4.getUserConfig().j0 = System.currentTimeMillis();
                                    c57Var4.getUserConfig().u(false);
                                    c57Var4.v1(c57Var4.getUserConfig().f0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    c57Var4.getNotificationCenter().k(q28.Z2, new Object[0]);
                                    break;
                                }
                                break;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof qjc) {
                                    c57Var2.A1(0, currentTimeMillis, null, false);
                                    break;
                                } else if (tLObject2 instanceof pjc) {
                                    pjc pjcVar = (pjc) tLObject2;
                                    c57Var2.A1(pjcVar.hash, currentTimeMillis, pjcVar.reactions, false);
                                    break;
                                }
                                break;
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    c57 c57Var5 = c57Var;
                                    c57Var5.getUserConfig().g0 = tL_messages_stickerSet3.set.short_name;
                                    c57Var5.getUserConfig().k0 = System.currentTimeMillis();
                                    c57Var5.getUserConfig().u(false);
                                    c57Var5.v1(c57Var5.getUserConfig().g0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    c57Var5.getNotificationCenter().k(q28.a3, new Object[0]);
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    c57 c57Var6 = c57Var;
                                    c57Var6.getUserConfig().i0 = tL_messages_stickerSet4.set.short_name;
                                    c57Var6.getUserConfig().m0 = System.currentTimeMillis();
                                    c57Var6.getUserConfig().u(false);
                                    c57Var6.v1(c57Var6.getUserConfig().i0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 3:
                an.h3(new t47((Object) c57Var, (Object) tL_error, (Object) tLObject, b2));
                break;
            case 4:
                final byte b4 = 3;
                an.h3(new Runnable() { // from class: e37
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b4;
                        c57 c57Var2 = c57Var;
                        TLObject tLObject2 = tLObject;
                        switch (b32) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    c57 c57Var3 = c57Var;
                                    c57Var3.getUserConfig().h0 = tL_messages_stickerSet.set.short_name;
                                    c57Var3.getUserConfig().l0 = System.currentTimeMillis();
                                    c57Var3.getUserConfig().u(false);
                                    c57Var3.v1(c57Var3.getUserConfig().h0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (c57Var3.currentAccount == aee.w0) {
                                            c57Var3.o1(mz5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    c57Var2.getMessagesStorage().a.b(new b27(c57Var2, (byte) 13));
                                    c57Var2.j0[0].clear();
                                    q28.f(c57Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    break;
                                }
                                break;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    c57 c57Var4 = c57Var;
                                    c57Var4.getUserConfig().f0 = tL_messages_stickerSet2.set.short_name;
                                    c57Var4.getUserConfig().j0 = System.currentTimeMillis();
                                    c57Var4.getUserConfig().u(false);
                                    c57Var4.v1(c57Var4.getUserConfig().f0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    c57Var4.getNotificationCenter().k(q28.Z2, new Object[0]);
                                    break;
                                }
                                break;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof qjc) {
                                    c57Var2.A1(0, currentTimeMillis, null, false);
                                    break;
                                } else if (tLObject2 instanceof pjc) {
                                    pjc pjcVar = (pjc) tLObject2;
                                    c57Var2.A1(pjcVar.hash, currentTimeMillis, pjcVar.reactions, false);
                                    break;
                                }
                                break;
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    c57 c57Var5 = c57Var;
                                    c57Var5.getUserConfig().g0 = tL_messages_stickerSet3.set.short_name;
                                    c57Var5.getUserConfig().k0 = System.currentTimeMillis();
                                    c57Var5.getUserConfig().u(false);
                                    c57Var5.v1(c57Var5.getUserConfig().g0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    c57Var5.getNotificationCenter().k(q28.a3, new Object[0]);
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    c57 c57Var6 = c57Var;
                                    c57Var6.getUserConfig().i0 = tL_messages_stickerSet4.set.short_name;
                                    c57Var6.getUserConfig().m0 = System.currentTimeMillis();
                                    c57Var6.getUserConfig().u(false);
                                    c57Var6.v1(c57Var6.getUserConfig().i0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 5:
                final byte b5 = 2;
                an.h3(new Runnable() { // from class: e37
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b5;
                        c57 c57Var2 = c57Var;
                        TLObject tLObject2 = tLObject;
                        switch (b32) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    c57 c57Var3 = c57Var;
                                    c57Var3.getUserConfig().h0 = tL_messages_stickerSet.set.short_name;
                                    c57Var3.getUserConfig().l0 = System.currentTimeMillis();
                                    c57Var3.getUserConfig().u(false);
                                    c57Var3.v1(c57Var3.getUserConfig().h0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (c57Var3.currentAccount == aee.w0) {
                                            c57Var3.o1(mz5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    c57Var2.getMessagesStorage().a.b(new b27(c57Var2, (byte) 13));
                                    c57Var2.j0[0].clear();
                                    q28.f(c57Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    break;
                                }
                                break;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    c57 c57Var4 = c57Var;
                                    c57Var4.getUserConfig().f0 = tL_messages_stickerSet2.set.short_name;
                                    c57Var4.getUserConfig().j0 = System.currentTimeMillis();
                                    c57Var4.getUserConfig().u(false);
                                    c57Var4.v1(c57Var4.getUserConfig().f0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    c57Var4.getNotificationCenter().k(q28.Z2, new Object[0]);
                                    break;
                                }
                                break;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof qjc) {
                                    c57Var2.A1(0, currentTimeMillis, null, false);
                                    break;
                                } else if (tLObject2 instanceof pjc) {
                                    pjc pjcVar = (pjc) tLObject2;
                                    c57Var2.A1(pjcVar.hash, currentTimeMillis, pjcVar.reactions, false);
                                    break;
                                }
                                break;
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    c57 c57Var5 = c57Var;
                                    c57Var5.getUserConfig().g0 = tL_messages_stickerSet3.set.short_name;
                                    c57Var5.getUserConfig().k0 = System.currentTimeMillis();
                                    c57Var5.getUserConfig().u(false);
                                    c57Var5.v1(c57Var5.getUserConfig().g0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    c57Var5.getNotificationCenter().k(q28.a3, new Object[0]);
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    c57 c57Var6 = c57Var;
                                    c57Var6.getUserConfig().i0 = tL_messages_stickerSet4.set.short_name;
                                    c57Var6.getUserConfig().m0 = System.currentTimeMillis();
                                    c57Var6.getUserConfig().u(false);
                                    c57Var6.v1(c57Var6.getUserConfig().i0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 6:
                final byte b6 = 5;
                an.h3(new Runnable() { // from class: e37
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b6;
                        c57 c57Var2 = c57Var;
                        TLObject tLObject2 = tLObject;
                        switch (b32) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    c57 c57Var3 = c57Var;
                                    c57Var3.getUserConfig().h0 = tL_messages_stickerSet.set.short_name;
                                    c57Var3.getUserConfig().l0 = System.currentTimeMillis();
                                    c57Var3.getUserConfig().u(false);
                                    c57Var3.v1(c57Var3.getUserConfig().h0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (c57Var3.currentAccount == aee.w0) {
                                            c57Var3.o1(mz5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    c57Var2.getMessagesStorage().a.b(new b27(c57Var2, (byte) 13));
                                    c57Var2.j0[0].clear();
                                    q28.f(c57Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    break;
                                }
                                break;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    c57 c57Var4 = c57Var;
                                    c57Var4.getUserConfig().f0 = tL_messages_stickerSet2.set.short_name;
                                    c57Var4.getUserConfig().j0 = System.currentTimeMillis();
                                    c57Var4.getUserConfig().u(false);
                                    c57Var4.v1(c57Var4.getUserConfig().f0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    c57Var4.getNotificationCenter().k(q28.Z2, new Object[0]);
                                    break;
                                }
                                break;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof qjc) {
                                    c57Var2.A1(0, currentTimeMillis, null, false);
                                    break;
                                } else if (tLObject2 instanceof pjc) {
                                    pjc pjcVar = (pjc) tLObject2;
                                    c57Var2.A1(pjcVar.hash, currentTimeMillis, pjcVar.reactions, false);
                                    break;
                                }
                                break;
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    c57 c57Var5 = c57Var;
                                    c57Var5.getUserConfig().g0 = tL_messages_stickerSet3.set.short_name;
                                    c57Var5.getUserConfig().k0 = System.currentTimeMillis();
                                    c57Var5.getUserConfig().u(false);
                                    c57Var5.v1(c57Var5.getUserConfig().g0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    c57Var5.getNotificationCenter().k(q28.a3, new Object[0]);
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    c57 c57Var6 = c57Var;
                                    c57Var6.getUserConfig().i0 = tL_messages_stickerSet4.set.short_name;
                                    c57Var6.getUserConfig().m0 = System.currentTimeMillis();
                                    c57Var6.getUserConfig().u(false);
                                    c57Var6.v1(c57Var6.getUserConfig().i0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 7:
                if (tLObject != null) {
                    an.h3(new x17(c57Var, (TLRPC.TL_messages_stickerSet) tLObject, b2));
                    break;
                }
                break;
            case 8:
                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                if (tLObject instanceof TLRPC.TL_help_premiumPromo) {
                    c57Var.z1((TLRPC.TL_help_premiumPromo) tLObject, currentTimeMillis, false);
                    break;
                }
                break;
            default:
                final byte b7 = 4;
                an.h3(new Runnable() { // from class: e37
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b7;
                        c57 c57Var2 = c57Var;
                        TLObject tLObject2 = tLObject;
                        switch (b32) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    c57 c57Var3 = c57Var;
                                    c57Var3.getUserConfig().h0 = tL_messages_stickerSet.set.short_name;
                                    c57Var3.getUserConfig().l0 = System.currentTimeMillis();
                                    c57Var3.getUserConfig().u(false);
                                    c57Var3.v1(c57Var3.getUserConfig().h0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (c57Var3.currentAccount == aee.w0) {
                                            c57Var3.o1(mz5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    c57Var2.getMessagesStorage().a.b(new b27(c57Var2, (byte) 13));
                                    c57Var2.j0[0].clear();
                                    q28.f(c57Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    break;
                                }
                                break;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    c57 c57Var4 = c57Var;
                                    c57Var4.getUserConfig().f0 = tL_messages_stickerSet2.set.short_name;
                                    c57Var4.getUserConfig().j0 = System.currentTimeMillis();
                                    c57Var4.getUserConfig().u(false);
                                    c57Var4.v1(c57Var4.getUserConfig().f0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    c57Var4.getNotificationCenter().k(q28.Z2, new Object[0]);
                                    break;
                                }
                                break;
                            case 3:
                                int currentTimeMillis2 = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof qjc) {
                                    c57Var2.A1(0, currentTimeMillis2, null, false);
                                    break;
                                } else if (tLObject2 instanceof pjc) {
                                    pjc pjcVar = (pjc) tLObject2;
                                    c57Var2.A1(pjcVar.hash, currentTimeMillis2, pjcVar.reactions, false);
                                    break;
                                }
                                break;
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    c57 c57Var5 = c57Var;
                                    c57Var5.getUserConfig().g0 = tL_messages_stickerSet3.set.short_name;
                                    c57Var5.getUserConfig().k0 = System.currentTimeMillis();
                                    c57Var5.getUserConfig().u(false);
                                    c57Var5.v1(c57Var5.getUserConfig().g0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    c57Var5.getNotificationCenter().k(q28.a3, new Object[0]);
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    c57 c57Var6 = c57Var;
                                    c57Var6.getUserConfig().i0 = tL_messages_stickerSet4.set.short_name;
                                    c57Var6.getUserConfig().m0 = System.currentTimeMillis();
                                    c57Var6.getUserConfig().u(false);
                                    c57Var6.v1(c57Var6.getUserConfig().i0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
        }
    }
}
