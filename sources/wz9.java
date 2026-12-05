// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.SaveToGallerySettingsActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class wz9 extends la {
    public final /* synthetic */ SaveToGallerySettingsActivity d;

    public wz9(SaveToGallerySettingsActivity saveToGallerySettingsActivity) {
        this.d = saveToGallerySettingsActivity;
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        int i = ue9Var.f;
        return i == 1 || i == 2 || i == 4 || i == 6;
    }

    @Override // yd9
    public final int b() {
        return this.d.s.size();
    }

    @Override // yd9
    public final int d(int i) {
        return ((xz9) this.d.s.get(i)).a;
    }

    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
        String str;
        View view = ue9Var.a;
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.d;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        if (((xz9) arrayList.get(i)).a == 1) {
            ((dsb) view).setNeedDivider(saveToGallerySettingsActivity.w.size() > 0);
            return;
        }
        if (((xz9) arrayList.get(i)).a == 6) {
            hsb hsbVar = (hsb) view;
            a0a c0 = saveToGallerySettingsActivity.c0();
            if (i == saveToGallerySettingsActivity.e) {
                hsbVar.f(ag6.M0(2131745592, null), c0.a, true);
                int i2 = lvb.ck;
                hsbVar.c(saveToGallerySettingsActivity.getThemedColor(i2), R.drawable.msg_filled_data_photos);
                saveToGallerySettingsActivity.b0(hsbVar, i2);
                return;
            }
            hsbVar.f(ag6.M0(2131745585, null), c0.b, false);
            int i3 = lvb.Zj;
            hsbVar.c(saveToGallerySettingsActivity.getThemedColor(i3), R.drawable.msg_filled_data_videos);
            saveToGallerySettingsActivity.b0(hsbVar, i3);
            return;
        }
        if (((xz9) arrayList.get(i)).a == 7) {
            tsb tsbVar = (tsb) view;
            if (i != saveToGallerySettingsActivity.h) {
                tsbVar.setText(((xz9) arrayList.get(i)).d);
                return;
            }
            long j = saveToGallerySettingsActivity.c0().c;
            if (saveToGallerySettingsActivity.c != null) {
                tsbVar.setText(ag6.a0("SaveToGalleryVideoHintCurrent", null, 2131745588, new Object[0]));
                return;
            }
            int i4 = saveToGallerySettingsActivity.a;
            if (i4 == 1) {
                tsbVar.setText(ag6.a0("SaveToGalleryVideoHintUser", null, 2131745586, new Object[0]));
                return;
            } else if (i4 == 4) {
                tsbVar.setText(ag6.a0("SaveToGalleryVideoHintChannels", null, 2131745589, new Object[0]));
                return;
            } else {
                if (i4 == 2) {
                    tsbVar.setText(ag6.a0("SaveToGalleryVideoHintGroup", null, 2131745587, new Object[0]));
                    return;
                }
                return;
            }
        }
        if (((xz9) arrayList.get(i)).a == 5) {
            ((pj5) view).setText(((xz9) arrayList.get(i)).d);
            return;
        }
        if (((xz9) arrayList.get(i)).a == 2) {
            kic kicVar = (kic) view;
            zz9 zz9Var = ((xz9) arrayList.get(i)).c;
            TLObject b2 = saveToGallerySettingsActivity.getMessagesController().b2(zz9Var.d);
            if (b2 instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) b2;
                str = user.self ? ag6.M0(2131745573, null) : ix2.m(0, user.first_name, user.last_name);
            } else {
                str = b2 instanceof TLRPC.Chat ? ((TLRPC.Chat) b2).title : null;
            }
            kicVar.setSelfAsSavedMessages(true);
            StringBuilder sb = new StringBuilder();
            if (zz9Var.a()) {
                if (zz9Var.a) {
                    sb.append(ag6.M0(2131745592, null));
                }
                if (zz9Var.b) {
                    if (sb.length() != 0) {
                        sb.append(", ");
                    }
                    long j2 = zz9Var.c;
                    if (j2 <= 0 || j2 >= 4194304000L) {
                        sb.append(ag6.a0("SaveToGalleryVideos", null, 2131745585, new Object[0]));
                    } else {
                        sb.append(ag6.a0("SaveToGalleryVideosUpTo", null, 2131745584, pl.j0(j2, true, false)));
                    }
                }
            } else {
                sb.append(ag6.M0(2131745593, null));
            }
            kicVar.d(b2, str, sb, i == arrayList.size() - 1 || ((xz9) arrayList.get(i + 1)).a == 2);
        }
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        TLObject M0;
        int i3;
        View view2;
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.d;
        View view3 = null;
        switch (i) {
            case 1:
                dsb dsbVar = new dsb(viewGroup.getContext());
                dsbVar.o(R.drawable.msg_contact_add, ag6.M0(2131747597, null), true);
                dsbVar.g(lvb.v6, lvb.u6);
                jwb.h(lvb.d6, null, dsbVar);
                view3 = dsbVar;
                break;
            case 2:
                View kicVar = new kic(4, 0, null, viewGroup.getContext(), false, false);
                jwb.h(lvb.d6, null, kicVar);
                view = kicVar;
                view3 = view;
                break;
            case 3:
                view2 = new mja(viewGroup.getContext(), (io9) null);
                view3 = view2;
                break;
            case 4:
                dsb dsbVar2 = new dsb(viewGroup.getContext());
                dsbVar2.k(ag6.M0(2131747589, null), false);
                dsbVar2.g(-1, lvb.p7);
                jwb.h(lvb.d6, null, dsbVar2);
                view2 = dsbVar2;
                view3 = view2;
                break;
            case 5:
                View pj5Var = new pj5(viewGroup.getContext());
                jwb.h(lvb.d6, null, pj5Var);
                view2 = pj5Var;
                view3 = view2;
                break;
            case 6:
                View hsbVar = new hsb(viewGroup.getContext());
                jwb.h(lvb.d6, null, hsbVar);
                view2 = hsbVar;
                view3 = view2;
                break;
            case 7:
                view3 = new tsb(viewGroup.getContext());
                break;
            case 8:
                LinearLayout linearLayout = new LinearLayout(saveToGallerySettingsActivity.getParentActivity());
                linearLayout.setOrientation(1);
                n5a n5aVar = new n5a(saveToGallerySettingsActivity.getParentActivity());
                FrameLayout frameLayout = new FrameLayout(saveToGallerySettingsActivity.getParentActivity());
                yz9 yz9Var = new yz9(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                yz9Var.setTextSize(pl.M(13.0f));
                yz9Var.setText(pl.j0(524288L, true, false));
                frameLayout.addView(yz9Var, j0f.e(-2, -2, 83));
                yz9 yz9Var2 = new yz9(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                yz9Var2.setTextSize(pl.M(13.0f));
                frameLayout.addView(yz9Var2, j0f.e(-2, -2, 81));
                yz9 yz9Var3 = new yz9(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                yz9Var3.setTextSize(pl.M(13.0f));
                yz9Var3.setText(pl.j0(4194304000L, true, false));
                frameLayout.addView(yz9Var3, j0f.e(-2, -2, 85));
                linearLayout.addView(frameLayout, j0f.t(-1, 20, 0, 21, 10, 21, 0));
                linearLayout.addView(n5aVar, j0f.t(-1, 38, 0, 5, 0, 5, 4));
                long j = saveToGallerySettingsActivity.c0().c;
                if (j < 0 || j > 4194304000L) {
                    j = 4194304000L;
                }
                n5aVar.setReportChanges(true);
                n5aVar.setDelegate(new rn2(this, n5aVar, yz9Var, yz9Var2, yz9Var3));
                n5aVar.setProgress(((float) j) > 7.340032E7f ? a10.B(j - 104857600, 4.0894464E9f, 0.3f, 0.7f) : ((j - 524288) / 1.0433331E8f) * 0.7f);
                n5aVar.y.n(false, n5aVar.getProgress());
                jwb.h(lvb.d6, null, linearLayout);
                view = linearLayout;
                view3 = view;
                break;
            case 9:
                jic jicVar = new jic(saveToGallerySettingsActivity.getParentActivity(), saveToGallerySettingsActivity.getResourceProvider());
                if (uh3.D(saveToGallerySettingsActivity.b)) {
                    i3 = ((e) saveToGallerySettingsActivity).currentAccount;
                    M0 = kh7.s1(i3).X1(Long.valueOf(saveToGallerySettingsActivity.b));
                } else {
                    i2 = ((e) saveToGallerySettingsActivity).currentAccount;
                    M0 = kh7.s1(i2).M0(Long.valueOf(-saveToGallerySettingsActivity.b));
                }
                jicVar.a(null, M0);
                jwb.h(lvb.d6, saveToGallerySettingsActivity.getResourceProvider(), jicVar);
                view2 = jicVar;
                view3 = view2;
                break;
            case 10:
                view2 = new mja(viewGroup.getContext(), (io9) null);
                view3 = view2;
                break;
        }
        return wx6.h(view3, view3, -1, -2);
    }
}
