// default package

import android.app.Dialog;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.p;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z93 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ z93(v06 v06Var, boolean z, ku7 ku7Var, String str) {
        this.a = (byte) 1;
        this.d = v06Var;
        this.b = z;
        this.e = ku7Var;
        this.c = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:140:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0297  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        TLRPC.TL_secureRequiredType tL_secureRequiredType;
        TLRPC.SecureValueType secureValueType;
        boolean z;
        int size;
        int i;
        int i2;
        byte b = this.a;
        byte b2 = 2;
        byte b3 = 3;
        final boolean z2 = this.b;
        Object obj = this.e;
        Object obj2 = this.c;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj3;
                String str = (String) obj2;
                AlertDialog$Builder alertDialog$Builder = (AlertDialog$Builder) obj;
                dataSettingsActivity.getClass();
                if (!TextUtils.equals(joa.d0, str)) {
                    if (z2) {
                        joa.d0 = str;
                        joa.x();
                        joa.a = false;
                        dataSettingsActivity.t0(dataSettingsActivity.n);
                        ut5.z().e(new w93(dataSettingsActivity, b2));
                        alertDialog$Builder.a.J0.run();
                        break;
                    } else {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(dataSettingsActivity.getParentActivity());
                        String M0 = ki6.M0(2131751560, null);
                        de deVar = alertDialog$Builder2.a;
                        deVar.S = M0;
                        deVar.U = ki6.M0(2131745479, null);
                        alertDialog$Builder2.j(ki6.M0(2131746387, null), new ww2(dataSettingsActivity, str, alertDialog$Builder, b3));
                        ft8.z(null, 2131753742, alertDialog$Builder2, null);
                        break;
                    }
                }
                break;
            case 1:
                ku7 ku7Var = (ku7) obj;
                String str2 = (String) obj2;
                ((v06) obj3).v();
                if (!z2 && ku7Var != null) {
                    ku7Var.a(str2);
                    break;
                }
                break;
            case 2:
                final u98 u98Var = (u98) obj3;
                final ArrayList arrayList = (ArrayList) obj2;
                final TLRPC.TL_secureRequiredType tL_secureRequiredType2 = (TLRPC.TL_secureRequiredType) obj;
                if (arrayList != null) {
                    int size2 = arrayList.size();
                    for (0; i2 < size2; i2 + 1) {
                        tL_secureRequiredType = (TLRPC.TL_secureRequiredType) arrayList.get(i2);
                        i2 = (u98Var.m1(tL_secureRequiredType, false) == null && size2 != 1) ? i2 + 1 : 0;
                        secureValueType = tL_secureRequiredType2.type;
                        if (!(secureValueType instanceof TLRPC.TL_secureValueTypePersonalDetails) || (secureValueType instanceof TLRPC.TL_secureValueTypeAddress)) {
                            if (tL_secureRequiredType == null && arrayList != null && !arrayList.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(u98Var.getParentActivity());
                                alertDialog$Builder3.j(ki6.M0(2131752564, null), null);
                                TLRPC.SecureValueType secureValueType2 = tL_secureRequiredType2.type;
                                z = secureValueType2 instanceof TLRPC.TL_secureValueTypePersonalDetails;
                                de deVar2 = alertDialog$Builder3.a;
                                if (!z) {
                                    deVar2.S = ki6.M0(2131747207, null);
                                } else if (secureValueType2 instanceof TLRPC.TL_secureValueTypeAddress) {
                                    deVar2.S = ki6.M0(2131747244, null);
                                }
                                ArrayList arrayList2 = new ArrayList();
                                size = arrayList.size();
                                for (i = 0; i < size; i++) {
                                    TLRPC.SecureValueType secureValueType3 = ((TLRPC.TL_secureRequiredType) arrayList.get(i)).type;
                                    if (secureValueType3 instanceof TLRPC.TL_secureValueTypeDriverLicense) {
                                        arrayList2.add(ki6.M0(2131747257, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypePassport) {
                                        arrayList2.add(ki6.M0(2131747256, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeInternalPassport) {
                                        arrayList2.add(ki6.M0(2131747259, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeIdentityCard) {
                                        arrayList2.add(ki6.M0(2131747262, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeUtilityBill) {
                                        arrayList2.add(ki6.M0(2131747264, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeBankStatement) {
                                        arrayList2.add(ki6.M0(2131747266, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeRentalAgreement) {
                                        arrayList2.add(ki6.M0(2131747268, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeTemporaryRegistration) {
                                        arrayList2.add(ki6.M0(2131747252, null));
                                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypePassportRegistration) {
                                        arrayList2.add(ki6.M0(2131747254, null));
                                    }
                                }
                                alertDialog$Builder3.e((CharSequence[]) arrayList2.toArray(new CharSequence[0]), new DialogInterface.OnClickListener() { // from class: q88
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public final void onClick(DialogInterface dialogInterface, int i3) {
                                        ArrayList arrayList3 = arrayList;
                                        u98.this.I1(tL_secureRequiredType2, (TLRPC.TL_secureRequiredType) arrayList3.get(i3), arrayList3, z2);
                                    }
                                });
                                u98Var.showDialog(deVar2);
                                break;
                            }
                        } else {
                            boolean z3 = secureValueType instanceof TLRPC.TL_secureValueTypePhone;
                            if ((z3 || (secureValueType instanceof TLRPC.TL_secureValueTypeEmail)) && u98Var.m1(tL_secureRequiredType2, false) != null) {
                                AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(u98Var.getParentActivity());
                                alertDialog$Builder4.j(ki6.M0(2131747473, null), new vh((Object) u98Var, (Object) tL_secureRequiredType2, z2, (byte) 11));
                                alertDialog$Builder4.g(ki6.M0(2131752564, null), null);
                                String M02 = ki6.M0(R.string.AppName, null);
                                de deVar3 = alertDialog$Builder4.a;
                                deVar3.S = M02;
                                deVar3.U = ki6.M0(z3 ? 2131747227 : 2131747230, null);
                                u98Var.showDialog(deVar3);
                                break;
                            }
                        }
                        u98Var.I1(tL_secureRequiredType2, tL_secureRequiredType, arrayList, z2);
                        break;
                    }
                }
                tL_secureRequiredType = null;
                secureValueType = tL_secureRequiredType2.type;
                if (!(secureValueType instanceof TLRPC.TL_secureValueTypePersonalDetails)) {
                }
                if (tL_secureRequiredType == null) {
                    AlertDialog$Builder alertDialog$Builder32 = new AlertDialog$Builder(u98Var.getParentActivity());
                    alertDialog$Builder32.j(ki6.M0(2131752564, null), null);
                    TLRPC.SecureValueType secureValueType22 = tL_secureRequiredType2.type;
                    z = secureValueType22 instanceof TLRPC.TL_secureValueTypePersonalDetails;
                    de deVar22 = alertDialog$Builder32.a;
                    if (!z) {
                    }
                    ArrayList arrayList22 = new ArrayList();
                    size = arrayList.size();
                    while (i < size) {
                    }
                    alertDialog$Builder32.e((CharSequence[]) arrayList22.toArray(new CharSequence[0]), new DialogInterface.OnClickListener() { // from class: q88
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i3) {
                            ArrayList arrayList3 = arrayList;
                            u98.this.I1(tL_secureRequiredType2, (TLRPC.TL_secureRequiredType) arrayList3.get(i3), arrayList3, z2);
                        }
                    });
                    u98Var.showDialog(deVar22);
                }
                u98Var.I1(tL_secureRequiredType2, tL_secureRequiredType, arrayList, z2);
                break;
            case 3:
                ((p) obj3).u0((e41) obj2, z2, (TLRPC.Message) obj);
                break;
            case 4:
                ((p) obj3).s0((e41) obj2, z2, (TLRPC.Message[]) obj);
                break;
            case 5:
                cf8 cf8Var = (cf8) obj3;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj2;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(storyItem);
                hf8 hf8Var = cf8Var.x;
                egb O1 = oj7.s1(hf8Var.d2).O1();
                long j = hf8Var.c1;
                boolean z4 = this.b;
                O1.r0(j, arrayList3, z4, new ex1(cf8Var, storyItem, z4, (s83) obj));
                cf8 cf8Var2 = hf8Var.U0;
                if (cf8Var2 != null) {
                    cf8Var2.a();
                    break;
                }
                break;
            case 6:
                ut8 ut8Var = (ut8) obj3;
                e eVar = (e) obj2;
                qu8 qu8Var = (qu8) obj;
                if (eVar instanceof gw1) {
                    gw1 gw1Var = (gw1) eVar;
                    gw1Var.L5(true);
                    o51 o51Var = gw1Var.Y1;
                    if (o51Var != null) {
                        o51Var.W(true);
                    }
                }
                e Q = LaunchActivity.Q();
                int i3 = 0;
                while (i3 < 2) {
                    e eVar2 = i3 == 0 ? eVar : Q;
                    if (eVar2 != null && eVar2.getLastStoryViewer() != null) {
                        smb lastStoryViewer = eVar2.getLastStoryViewer();
                        Dialog dialog = lastStoryViewer.v0;
                        if (dialog != null) {
                            dialog.dismiss();
                        }
                        jh0 jh0Var = lastStoryViewer.w0;
                        if (jh0Var != null) {
                            jh0Var.dismiss();
                        }
                        hf8 w = lastStoryViewer.w();
                        if (w != null) {
                            md9 md9Var = w.G1;
                            if (md9Var != null && md9Var.getReactionsWindow() != null) {
                                w.G1.getReactionsWindow().d();
                            }
                            ge8 ge8Var = w.A2;
                            if (ge8Var != null) {
                                ge8Var.dismiss();
                            }
                            w.A0();
                        }
                    }
                    if (eVar2 != null && eVar2.getVisibleDialog() != null) {
                        eVar2.getVisibleDialog().dismiss();
                    }
                    i3++;
                }
                if (z2 || ut8Var.v1) {
                    PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, PremiumPreviewFragment.q0(qu8Var.a));
                    if (eVar instanceof a1c) {
                        kh0 kh0Var = new kh0();
                        kh0Var.a = true;
                        eVar.showAsSheet(premiumPreviewFragment, kh0Var);
                    } else if (eVar != null) {
                        eVar.presentFragment(premiumPreviewFragment);
                    } else {
                        e S = LaunchActivity.S();
                        if (S != null) {
                            S.presentFragment(premiumPreviewFragment);
                        }
                    }
                } else {
                    PremiumPreviewFragment.p0(eVar, ut8Var.z1, PremiumPreviewFragment.q0(qu8Var.a), null);
                }
                ut8Var.dismiss();
                break;
            default:
                ecb ecbVar = (ecb) obj3;
                cyb cybVar = (cyb) obj;
                if (((TLRPC.User) obj2).premium) {
                    if (ecbVar.i1) {
                        ecbVar.dismiss();
                        cl3 cl3Var = ecbVar.k1;
                        if (cl3Var != null) {
                            cl3Var.a(false);
                            break;
                        }
                    } else {
                        egb O12 = oj7.s1(ecbVar.a).O1();
                        TL_stories.TL_storiesStealthMode tL_storiesStealthMode = O12.B;
                        if (tL_storiesStealthMode == null || ConnectionsManager.getInstance(ecbVar.a).getCurrentTime() > tL_storiesStealthMode.cooldown_until_date) {
                            TL_stories.TL_stories_activateStealthMode tL_stories_activateStealthMode = new TL_stories.TL_stories_activateStealthMode();
                            tL_stories_activateStealthMode.future = true;
                            tL_stories_activateStealthMode.past = true;
                            TL_stories.TL_storiesStealthMode tL_storiesStealthMode2 = new TL_stories.TL_storiesStealthMode();
                            tL_storiesStealthMode2.flags |= 3;
                            int currentTime = ConnectionsManager.getInstance(ecbVar.a).getCurrentTime();
                            ev2 ev2Var = oj7.s1(ecbVar.a).n4.n3;
                            TimeUnit timeUnit = TimeUnit.SECONDS;
                            tL_storiesStealthMode2.cooldown_until_date = currentTime + ((int) ev2Var.g(timeUnit));
                            tL_storiesStealthMode2.active_until_date = ConnectionsManager.getInstance(ecbVar.a).getCurrentTime() + ((int) oj7.s1(ecbVar.a).n4.m3.g(timeUnit));
                            O12.h0(tL_storiesStealthMode2);
                            ConnectionsManager.getInstance(ecbVar.a).sendRequest(tL_stories_activateStealthMode, new eh2((byte) 8));
                            try {
                                ecbVar.b.performHapticFeedback(3);
                            } catch (Exception unused) {
                            }
                            ecbVar.dismiss();
                            if (!z2) {
                                ecb.y0();
                            }
                            cl3 cl3Var2 = ecbVar.k1;
                            if (cl3Var2 != null) {
                                cl3Var2.a(true);
                                break;
                            }
                        } else if (ecbVar.i1) {
                            ecbVar.dismiss();
                            cl3 cl3Var3 = ecbVar.k1;
                            if (cl3Var3 != null) {
                                cl3Var3.a(false);
                                break;
                            }
                        } else {
                            new m41(ecbVar.c, cybVar).t(bm.V2(ki6.M0(2131744444, null)), null).k(true);
                            break;
                        }
                    }
                } else {
                    ecbVar.dismiss();
                    e Q2 = LaunchActivity.Q();
                    if (Q2 != null) {
                        Q2.showDialog(new ut8(Q2, 14, false));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ z93(u98 u98Var, ArrayList arrayList, TLRPC.TL_secureRequiredType tL_secureRequiredType, boolean z) {
        this.a = (byte) 2;
        this.d = u98Var;
        this.c = arrayList;
        this.e = tL_secureRequiredType;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ z93(ecb ecbVar, TLRPC.User user, int i, cyb cybVar) {
        this.a = (byte) 7;
        this.d = ecbVar;
        this.c = user;
        this.b = i;
        this.e = cybVar;
    }

    public /* synthetic */ z93(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = obj2;
        this.b = z;
        this.e = obj3;
    }
}
