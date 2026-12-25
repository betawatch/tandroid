// default package

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.os.Bundle;
import android.os.Vibrator;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_messages_editExportedChatInvite;
import org.telegram.tlgen.TLMethod_messages_exportChatInvite;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.PopupNotificationActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class y46 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ y46(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:256:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x03ca  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x046f  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x049e  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x04a9  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x04c6  */
    @Override // d6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(int i) {
        long j;
        boolean z;
        boolean z2;
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        boolean z3;
        boolean z4;
        xi6 xi6Var;
        String obj;
        boolean z5;
        Bitmap bitmap;
        Runnable runnable;
        byte b = this.a;
        final byte b2 = 0;
        boolean z6 = true;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                if (i == -1) {
                    ((d56) obj2).finishFragment();
                    break;
                }
                break;
            case 1:
                if (i == -1) {
                    ((LanguageSelectActivity) obj2).finishFragment();
                    break;
                }
                break;
            case 2:
                final aj6 aj6Var = (aj6) obj2;
                if (i != -1) {
                    if (i == 1) {
                        long j2 = aj6Var.b;
                        ArrayList arrayList = aj6Var.U;
                        ArrayList arrayList2 = aj6Var.S;
                        if (!aj6Var.Y) {
                            int selectedIndex = aj6Var.d.getSelectedIndex();
                            if (selectedIndex < arrayList2.size() && ((Integer) arrayList2.get(selectedIndex)).intValue() < 0) {
                                cn.D3(aj6Var.x);
                                Vibrator vibrator = (Vibrator) aj6Var.x.getContext().getSystemService("vibrator");
                                if (vibrator != null) {
                                    vibrator.vibrate(200L);
                                    break;
                                }
                            } else {
                                a4c a4cVar = aj6Var.n;
                                if (a4cVar != null && a4cVar.e.h) {
                                    try {
                                        j = Long.parseLong(aj6Var.r.d.getText().toString());
                                    } catch (Exception e) {
                                        rk4.g(e, true);
                                    }
                                    z = aj6Var.a;
                                    if (z) {
                                        ef efVar = aj6Var.X;
                                        if (efVar != null) {
                                            efVar.dismiss();
                                        }
                                        aj6Var.Y = true;
                                        ef efVar2 = new ef(3, null, aj6Var.getParentActivity());
                                        aj6Var.X = efVar2;
                                        efVar2.r(500L);
                                        TLMethod_messages_exportChatInvite tLMethod_messages_exportChatInvite = new TLMethod_messages_exportChatInvite();
                                        tLMethod_messages_exportChatInvite.peer = aj6Var.getMessagesController().n1(-j2);
                                        tLMethod_messages_exportChatInvite.legacy_revoke_permanent = false;
                                        int selectedIndex2 = aj6Var.d.getSelectedIndex();
                                        tLMethod_messages_exportChatInvite.flags |= 1;
                                        if (selectedIndex2 < arrayList2.size()) {
                                            tLMethod_messages_exportChatInvite.expire_date = aj6Var.getConnectionsManager().getCurrentTime() + ((Integer) arrayList2.get(selectedIndex2)).intValue();
                                        } else {
                                            tLMethod_messages_exportChatInvite.expire_date = 0;
                                        }
                                        int selectedIndex3 = aj6Var.c.getSelectedIndex();
                                        tLMethod_messages_exportChatInvite.flags |= 2;
                                        if (selectedIndex3 < arrayList.size()) {
                                            tLMethod_messages_exportChatInvite.usage_limit = ((Integer) arrayList.get(selectedIndex3)).intValue();
                                        } else {
                                            tLMethod_messages_exportChatInvite.usage_limit = 0;
                                        }
                                        xi6 xi6Var2 = aj6Var.f;
                                        boolean z7 = xi6Var2 != null && xi6Var2.e.h;
                                        tLMethod_messages_exportChatInvite.request_needed = z7;
                                        if (z7) {
                                            tLMethod_messages_exportChatInvite.usage_limit = 0;
                                        }
                                        String obj3 = aj6Var.O.getText().toString();
                                        if (!TextUtils.isEmpty(obj3)) {
                                            tLMethod_messages_exportChatInvite.title = obj3;
                                        }
                                        if (j > 0) {
                                            tLMethod_messages_exportChatInvite.flags |= 32;
                                            TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing = new TL_stars.TL_starsSubscriptionPricing();
                                            tLMethod_messages_exportChatInvite.subscription_pricing = tL_starsSubscriptionPricing;
                                            tL_starsSubscriptionPricing.period = aj6Var.getConnectionsManager().isTestBackend() ? v28.W4 : 2592000;
                                            tLMethod_messages_exportChatInvite.subscription_pricing.amount = j;
                                        }
                                        aj6Var.getConnectionsManager().sendRequest(tLMethod_messages_exportChatInvite, new RequestDelegate() { // from class: ri6
                                            @Override // org.telegram.tgnet.RequestDelegate
                                            public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                                                byte b3 = b2;
                                                final aj6 aj6Var2 = aj6Var;
                                                switch (b3) {
                                                    case 0:
                                                        final byte b4 = 0;
                                                        cn.g3(new Runnable() { // from class: si6
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b5 = b4;
                                                                TLObject tLObject2 = tLObject;
                                                                TLRPC.TL_error tL_error2 = tL_error;
                                                                aj6 aj6Var3 = aj6Var2;
                                                                switch (b5) {
                                                                    case 0:
                                                                        aj6Var3.Y = false;
                                                                        ef efVar3 = aj6Var3.X;
                                                                        if (efVar3 != null) {
                                                                            efVar3.dismiss();
                                                                        }
                                                                        if (tL_error2 != null) {
                                                                            el.r0(aj6Var3, null, tL_error2.text, null);
                                                                            break;
                                                                        } else {
                                                                            zi6 zi6Var = aj6Var3.W;
                                                                            if (zi6Var != null) {
                                                                                zi6Var.c(tLObject2);
                                                                            }
                                                                            aj6Var3.finishFragment();
                                                                            break;
                                                                        }
                                                                    default:
                                                                        aj6Var3.Y = false;
                                                                        ef efVar4 = aj6Var3.X;
                                                                        if (efVar4 != null) {
                                                                            efVar4.dismiss();
                                                                        }
                                                                        if (tL_error2 != null) {
                                                                            el.r0(aj6Var3, null, tL_error2.text, null);
                                                                            break;
                                                                        } else {
                                                                            if (tLObject2 instanceof TLRPC.TL_messages_exportedChatInvite) {
                                                                                aj6Var3.e = (TLRPC.TL_chatInviteExported) ((TLRPC.TL_messages_exportedChatInvite) tLObject2).invite;
                                                                            }
                                                                            zi6 zi6Var2 = aj6Var3.W;
                                                                            if (zi6Var2 != null) {
                                                                                zi6Var2.b(aj6Var3.e, tLObject2);
                                                                            }
                                                                            aj6Var3.finishFragment();
                                                                            break;
                                                                        }
                                                                }
                                                            }
                                                        });
                                                        break;
                                                    default:
                                                        final byte b5 = 1;
                                                        cn.g3(new Runnable() { // from class: si6
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b52 = b5;
                                                                TLObject tLObject2 = tLObject;
                                                                TLRPC.TL_error tL_error2 = tL_error;
                                                                aj6 aj6Var3 = aj6Var2;
                                                                switch (b52) {
                                                                    case 0:
                                                                        aj6Var3.Y = false;
                                                                        ef efVar3 = aj6Var3.X;
                                                                        if (efVar3 != null) {
                                                                            efVar3.dismiss();
                                                                        }
                                                                        if (tL_error2 != null) {
                                                                            el.r0(aj6Var3, null, tL_error2.text, null);
                                                                            break;
                                                                        } else {
                                                                            zi6 zi6Var = aj6Var3.W;
                                                                            if (zi6Var != null) {
                                                                                zi6Var.c(tLObject2);
                                                                            }
                                                                            aj6Var3.finishFragment();
                                                                            break;
                                                                        }
                                                                    default:
                                                                        aj6Var3.Y = false;
                                                                        ef efVar4 = aj6Var3.X;
                                                                        if (efVar4 != null) {
                                                                            efVar4.dismiss();
                                                                        }
                                                                        if (tL_error2 != null) {
                                                                            el.r0(aj6Var3, null, tL_error2.text, null);
                                                                            break;
                                                                        } else {
                                                                            if (tLObject2 instanceof TLRPC.TL_messages_exportedChatInvite) {
                                                                                aj6Var3.e = (TLRPC.TL_chatInviteExported) ((TLRPC.TL_messages_exportedChatInvite) tLObject2).invite;
                                                                            }
                                                                            zi6 zi6Var2 = aj6Var3.W;
                                                                            if (zi6Var2 != null) {
                                                                                zi6Var2.b(aj6Var3.e, tLObject2);
                                                                            }
                                                                            aj6Var3.finishFragment();
                                                                            break;
                                                                        }
                                                                }
                                                            }
                                                        });
                                                        break;
                                                }
                                            }
                                        });
                                        break;
                                    } else if (z) {
                                        ef efVar3 = aj6Var.X;
                                        if (efVar3 != null) {
                                            efVar3.dismiss();
                                        }
                                        TLMethod_messages_editExportedChatInvite tLMethod_messages_editExportedChatInvite = new TLMethod_messages_editExportedChatInvite();
                                        tLMethod_messages_editExportedChatInvite.link = aj6Var.e.link;
                                        tLMethod_messages_editExportedChatInvite.revoked = false;
                                        tLMethod_messages_editExportedChatInvite.peer = aj6Var.getMessagesController().n1(-j2);
                                        int selectedIndex4 = aj6Var.d.getSelectedIndex();
                                        int size = arrayList2.size();
                                        int i2 = aj6Var.Z;
                                        if (selectedIndex4 < size) {
                                            if (i2 != ((Integer) arrayList2.get(selectedIndex4)).intValue()) {
                                                tLMethod_messages_editExportedChatInvite.flags |= 1;
                                                tLMethod_messages_editExportedChatInvite.expire_date = aj6Var.getConnectionsManager().getCurrentTime() + ((Integer) arrayList2.get(selectedIndex4)).intValue();
                                                z2 = true;
                                            }
                                            z2 = false;
                                        } else {
                                            if (i2 != 0) {
                                                tLMethod_messages_editExportedChatInvite.flags |= 1;
                                                tLMethod_messages_editExportedChatInvite.expire_date = 0;
                                                z2 = true;
                                            }
                                            z2 = false;
                                        }
                                        int selectedIndex5 = aj6Var.c.getSelectedIndex();
                                        if (selectedIndex5 < arrayList.size()) {
                                            int intValue = ((Integer) arrayList.get(selectedIndex5)).intValue();
                                            tL_chatInviteExported = aj6Var.e;
                                            z3 = z2;
                                            if (tL_chatInviteExported.usage_limit != intValue) {
                                                tLMethod_messages_editExportedChatInvite.flags |= 2;
                                                tLMethod_messages_editExportedChatInvite.usage_limit = intValue;
                                                z3 = true;
                                            }
                                            z4 = tL_chatInviteExported.request_needed;
                                            xi6Var = aj6Var.f;
                                            if (z4 != (xi6Var == null && xi6Var.e.h)) {
                                                int i3 = tLMethod_messages_editExportedChatInvite.flags;
                                                tLMethod_messages_editExportedChatInvite.flags = i3 | 8;
                                                boolean z8 = xi6Var != null && xi6Var.e.h;
                                                tLMethod_messages_editExportedChatInvite.request_needed = z8;
                                                if (z8) {
                                                    tLMethod_messages_editExportedChatInvite.flags = i3 | 10;
                                                    tLMethod_messages_editExportedChatInvite.usage_limit = 0;
                                                }
                                                z3 = true;
                                            }
                                            obj = aj6Var.O.getText().toString();
                                            z5 = z3;
                                            if (!TextUtils.equals(aj6Var.e.title, obj)) {
                                                tLMethod_messages_editExportedChatInvite.title = obj;
                                                tLMethod_messages_editExportedChatInvite.flags |= 16;
                                                z5 = true;
                                            }
                                            if (!z5) {
                                                aj6Var.Y = true;
                                                ef efVar4 = new ef(3, null, aj6Var.getParentActivity());
                                                aj6Var.X = efVar4;
                                                efVar4.r(500L);
                                                ConnectionsManager connectionsManager = aj6Var.getConnectionsManager();
                                                final boolean z9 = z6 ? 1 : 0;
                                                connectionsManager.sendRequest(tLMethod_messages_editExportedChatInvite, new RequestDelegate() { // from class: ri6
                                                    @Override // org.telegram.tgnet.RequestDelegate
                                                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                                                        byte b3 = z9;
                                                        final aj6 aj6Var2 = aj6Var;
                                                        switch (b3) {
                                                            case 0:
                                                                final byte b4 = 0;
                                                                cn.g3(new Runnable() { // from class: si6
                                                                    @Override // java.lang.Runnable
                                                                    public final void run() {
                                                                        byte b52 = b4;
                                                                        TLObject tLObject2 = tLObject;
                                                                        TLRPC.TL_error tL_error2 = tL_error;
                                                                        aj6 aj6Var3 = aj6Var2;
                                                                        switch (b52) {
                                                                            case 0:
                                                                                aj6Var3.Y = false;
                                                                                ef efVar32 = aj6Var3.X;
                                                                                if (efVar32 != null) {
                                                                                    efVar32.dismiss();
                                                                                }
                                                                                if (tL_error2 != null) {
                                                                                    el.r0(aj6Var3, null, tL_error2.text, null);
                                                                                    break;
                                                                                } else {
                                                                                    zi6 zi6Var = aj6Var3.W;
                                                                                    if (zi6Var != null) {
                                                                                        zi6Var.c(tLObject2);
                                                                                    }
                                                                                    aj6Var3.finishFragment();
                                                                                    break;
                                                                                }
                                                                            default:
                                                                                aj6Var3.Y = false;
                                                                                ef efVar42 = aj6Var3.X;
                                                                                if (efVar42 != null) {
                                                                                    efVar42.dismiss();
                                                                                }
                                                                                if (tL_error2 != null) {
                                                                                    el.r0(aj6Var3, null, tL_error2.text, null);
                                                                                    break;
                                                                                } else {
                                                                                    if (tLObject2 instanceof TLRPC.TL_messages_exportedChatInvite) {
                                                                                        aj6Var3.e = (TLRPC.TL_chatInviteExported) ((TLRPC.TL_messages_exportedChatInvite) tLObject2).invite;
                                                                                    }
                                                                                    zi6 zi6Var2 = aj6Var3.W;
                                                                                    if (zi6Var2 != null) {
                                                                                        zi6Var2.b(aj6Var3.e, tLObject2);
                                                                                    }
                                                                                    aj6Var3.finishFragment();
                                                                                    break;
                                                                                }
                                                                        }
                                                                    }
                                                                });
                                                                break;
                                                            default:
                                                                final byte b5 = 1;
                                                                cn.g3(new Runnable() { // from class: si6
                                                                    @Override // java.lang.Runnable
                                                                    public final void run() {
                                                                        byte b52 = b5;
                                                                        TLObject tLObject2 = tLObject;
                                                                        TLRPC.TL_error tL_error2 = tL_error;
                                                                        aj6 aj6Var3 = aj6Var2;
                                                                        switch (b52) {
                                                                            case 0:
                                                                                aj6Var3.Y = false;
                                                                                ef efVar32 = aj6Var3.X;
                                                                                if (efVar32 != null) {
                                                                                    efVar32.dismiss();
                                                                                }
                                                                                if (tL_error2 != null) {
                                                                                    el.r0(aj6Var3, null, tL_error2.text, null);
                                                                                    break;
                                                                                } else {
                                                                                    zi6 zi6Var = aj6Var3.W;
                                                                                    if (zi6Var != null) {
                                                                                        zi6Var.c(tLObject2);
                                                                                    }
                                                                                    aj6Var3.finishFragment();
                                                                                    break;
                                                                                }
                                                                            default:
                                                                                aj6Var3.Y = false;
                                                                                ef efVar42 = aj6Var3.X;
                                                                                if (efVar42 != null) {
                                                                                    efVar42.dismiss();
                                                                                }
                                                                                if (tL_error2 != null) {
                                                                                    el.r0(aj6Var3, null, tL_error2.text, null);
                                                                                    break;
                                                                                } else {
                                                                                    if (tLObject2 instanceof TLRPC.TL_messages_exportedChatInvite) {
                                                                                        aj6Var3.e = (TLRPC.TL_chatInviteExported) ((TLRPC.TL_messages_exportedChatInvite) tLObject2).invite;
                                                                                    }
                                                                                    zi6 zi6Var2 = aj6Var3.W;
                                                                                    if (zi6Var2 != null) {
                                                                                        zi6Var2.b(aj6Var3.e, tLObject2);
                                                                                    }
                                                                                    aj6Var3.finishFragment();
                                                                                    break;
                                                                                }
                                                                        }
                                                                    }
                                                                });
                                                                break;
                                                        }
                                                    }
                                                });
                                                break;
                                            } else {
                                                aj6Var.finishFragment();
                                                break;
                                            }
                                        } else {
                                            tL_chatInviteExported = aj6Var.e;
                                            z3 = z2;
                                            if (tL_chatInviteExported.usage_limit != 0) {
                                                tLMethod_messages_editExportedChatInvite.flags |= 2;
                                                tLMethod_messages_editExportedChatInvite.usage_limit = 0;
                                                z3 = true;
                                            }
                                            z4 = tL_chatInviteExported.request_needed;
                                            xi6Var = aj6Var.f;
                                            if (z4 != (xi6Var == null && xi6Var.e.h)) {
                                            }
                                            obj = aj6Var.O.getText().toString();
                                            z5 = z3;
                                            if (!TextUtils.equals(aj6Var.e.title, obj)) {
                                            }
                                            if (!z5) {
                                            }
                                        }
                                    }
                                }
                                j = 0;
                                z = aj6Var.a;
                                if (z) {
                                }
                            }
                        }
                    }
                } else {
                    aj6Var.finishFragment();
                    cn.x1(aj6Var.J);
                    break;
                }
                break;
            case 3:
                if (i == -1) {
                    ((ul6) obj2).finishFragment();
                    break;
                }
                break;
            case 4:
                aq6 aq6Var = (aq6) obj2;
                if (i != -1) {
                    if (i == 1) {
                        aq6Var.i0();
                        break;
                    }
                } else if (aq6Var.onBackPressed(true)) {
                    aq6Var.finishFragment();
                    break;
                }
                break;
            case 5:
                bv6 bv6Var = (bv6) obj2;
                if (i != 1) {
                    if (i == -1 && bv6Var.onBackPressed(true)) {
                        bv6Var.finishFragment();
                        break;
                    }
                } else {
                    bv6Var.T1();
                    break;
                }
                break;
            case 6:
                if (i == -1) {
                    ((ev6) obj2).finishFragment();
                    break;
                }
                break;
            case 7:
                if (i == -1) {
                    ((nx6) obj2).finishFragment();
                    break;
                }
                break;
            case 8:
                qz6 qz6Var = (qz6) obj2;
                if (i != -1) {
                    if (i == 10) {
                        pz6 pz6Var = qz6Var.V;
                        pz6Var.t1(pz6Var.getClosestTab(), false);
                        break;
                    }
                } else if (!qz6Var.V.E(true)) {
                    qz6Var.finishFragment();
                    break;
                }
                break;
            case 9:
                if (i == -1) {
                    ((lx0) obj2).finishFragment();
                    break;
                }
                break;
            case 10:
                bk7 bk7Var = (bk7) obj2;
                if (i != -1) {
                    if (i == 1) {
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", bk7Var.b);
                        bk7Var.presentFragment(new mkb(bundle));
                        break;
                    }
                } else {
                    bk7Var.finishFragment();
                    break;
                }
                break;
            case 11:
                o08 o08Var = (o08) obj2;
                if (i != 1) {
                    if (i == -1) {
                        o08Var.presentFragment(new n18(new ci3(o08Var)));
                        break;
                    }
                } else {
                    o08Var.W1(!o08Var.X, false);
                    break;
                }
                break;
            case 12:
                if (i == -1) {
                    ((NotificationsCustomSettingsActivity) obj2).finishFragment();
                    break;
                }
                break;
            case 13:
                if (i == -1) {
                    ((NotificationsSettingsActivity) obj2).finishFragment();
                    break;
                }
                break;
            case 14:
                o98 o98Var = (o98) obj2;
                if (i != -1) {
                    if (i == 1) {
                        o98Var.p0();
                        break;
                    }
                } else if (o98Var.onBackPressed(true)) {
                    o98Var.finishFragment();
                    break;
                }
                break;
            case 15:
                if (i == -1) {
                    ((q98) obj2).finishFragment();
                    break;
                }
                break;
            case 16:
                if (i == -1) {
                    ((PasscodeActivity) obj2).finishFragment();
                    break;
                }
                break;
            case 17:
                if (i == -1) {
                    ((PasskeysActivity) obj2).finishFragment();
                    break;
                }
                break;
            case 18:
                rn8 rn8Var = (rn8) obj2;
                if (i != -1) {
                    if (i != 1) {
                        if (i == 2) {
                            rn8Var.g0(null);
                            break;
                        }
                    } else if (rn8Var.b0 != null) {
                        rn8Var.finishFragment(false);
                        rn8Var.b0.L();
                        break;
                    }
                } else {
                    rn8Var.finishFragment();
                    break;
                }
                break;
            case 19:
                bo8 bo8Var = (bo8) obj2;
                if (i != -1) {
                    if (i == 1) {
                        if (bo8Var.c != null && !bo8Var.f) {
                            ao8 ao8Var = bo8Var.d;
                            float f = ao8Var.f - ao8Var.y;
                            float f2 = ao8Var.w;
                            float f3 = f / f2;
                            float f4 = (ao8Var.h - ao8Var.H) / ao8Var.x;
                            float f5 = ao8Var.d / f2;
                            float f6 = ao8Var.e / f2;
                            bo8 bo8Var2 = ao8Var.L;
                            int width = (int) (f3 * bo8Var2.a.getWidth());
                            int height = (int) (f4 * bo8Var2.a.getHeight());
                            int width2 = (int) (f5 * bo8Var2.a.getWidth());
                            int width3 = (int) (f6 * bo8Var2.a.getWidth());
                            int i4 = width < 0 ? 0 : width;
                            int i5 = height < 0 ? 0 : height;
                            if (i4 + width2 > bo8Var2.a.getWidth()) {
                                width2 = bo8Var2.a.getWidth() - i4;
                            }
                            int i6 = width2;
                            if (i5 + width3 > bo8Var2.a.getHeight()) {
                                width3 = bo8Var2.a.getHeight() - i5;
                            }
                            int i7 = width3;
                            try {
                                bitmap = Bitmap.createBitmap(bo8Var2.a, i4, i5, i6, i7, (Matrix) null, false);
                            } catch (Throwable th) {
                                rk4.g(th, true);
                                System.gc();
                                try {
                                    bitmap = Bitmap.createBitmap(bo8Var2.a, i4, i5, i6, i7, (Matrix) null, false);
                                } catch (Throwable th2) {
                                    rk4.g(th2, true);
                                    bitmap = null;
                                }
                            }
                            if (bitmap == bo8Var.a) {
                                bo8Var.e = true;
                            }
                            bo8Var.c.r(false, bitmap, null);
                            bo8Var.f = true;
                        }
                        bo8Var.finishFragment();
                        break;
                    }
                } else {
                    bo8Var.finishFragment();
                    break;
                }
                break;
            case 20:
                gp8 gp8Var = (gp8) obj2;
                if (i != -1) {
                    if (i != 1) {
                        if (i == 2) {
                            ep8 ep8Var = gp8Var.w0;
                            if (ep8Var != null) {
                                ep8Var.I();
                            }
                            gp8Var.finishFragment();
                            break;
                        }
                    } else {
                        boolean z10 = gp8Var.c0;
                        gp8Var.c0 = !z10;
                        un9 un9Var = gp8Var.O;
                        if (z10) {
                            un9Var.setPadding(cn.M(2.0f), cn.M(2.0f), cn.M(2.0f), cn.M(50.0f));
                        } else {
                            un9Var.setPadding(0, 0, 0, cn.M(48.0f));
                        }
                        gp8Var.O.I0();
                        gp8Var.Q.g1(0, 0);
                        gp8Var.P.f();
                        break;
                    }
                } else {
                    gp8Var.finishFragment();
                    break;
                }
                break;
            case 21:
                if (i == -1) {
                    ((op8) obj2).finishFragment();
                    break;
                }
                break;
            case 22:
                if (i == -1 && (runnable = ((jt8) obj2).r) != null) {
                    cn.g3(runnable);
                    break;
                }
                break;
            case 23:
                if (i == -1) {
                    ((xy8) obj2).dismiss();
                    break;
                }
                break;
            case 24:
                PopupNotificationActivity popupNotificationActivity = (PopupNotificationActivity) obj2;
                if (i != -1) {
                    if (i != 1) {
                        if (i == 2) {
                            int i8 = PopupNotificationActivity.f0;
                            popupNotificationActivity.p();
                            break;
                        }
                    } else {
                        int i9 = PopupNotificationActivity.f0;
                        popupNotificationActivity.k();
                        break;
                    }
                } else {
                    popupNotificationActivity.i();
                    popupNotificationActivity.finish();
                    break;
                }
                break;
            case 25:
                kz8 kz8Var = (kz8) obj2;
                if (i != -1) {
                    if (i == 1) {
                        kz8Var.k0();
                        break;
                    }
                } else if (kz8Var.onBackPressed(true)) {
                    kz8Var.finishFragment();
                    break;
                }
                break;
            case 26:
                if (i == -1) {
                    ((a19) obj2).dismiss();
                    break;
                }
                break;
            case 27:
                if (i == -1) {
                    ((PremiumPreviewFragment) obj2).finishFragment();
                    break;
                }
                break;
            case 28:
                PrivacyControlActivity privacyControlActivity = (PrivacyControlActivity) obj2;
                if (i != -1) {
                    if (i == 1) {
                        privacyControlActivity.R0();
                        break;
                    }
                } else if (privacyControlActivity.H0(true)) {
                    privacyControlActivity.finishFragment();
                    break;
                }
                break;
            default:
                if (i == -1) {
                    ((PrivacySettingsActivity) obj2).finishFragment();
                    break;
                }
                break;
        }
    }
}
