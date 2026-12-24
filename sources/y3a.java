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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class y3a extends oa {
    public final /* synthetic */ SaveToGallerySettingsActivity d;

    public y3a(SaveToGallerySettingsActivity saveToGallerySettingsActivity) {
        this.d = saveToGallerySettingsActivity;
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        int i = cj9Var.f;
        return i == 1 || i == 2 || i == 4 || i == 6;
    }

    @Override // gi9
    public final int b() {
        return this.d.s.size();
    }

    @Override // gi9
    public final int d(int i) {
        return ((z3a) this.d.s.get(i)).a;
    }

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        String str;
        View view = cj9Var.a;
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.d;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        if (((z3a) arrayList.get(i)).a == 1) {
            ((gxb) view).setNeedDivider(saveToGallerySettingsActivity.w.size() > 0);
            return;
        }
        if (((z3a) arrayList.get(i)).a == 6) {
            kxb kxbVar = (kxb) view;
            c4a c0 = saveToGallerySettingsActivity.c0();
            if (i == saveToGallerySettingsActivity.e) {
                kxbVar.f(wi6.M0(2131745510, null), c0.a, true);
                int i2 = p0c.Uj;
                kxbVar.c(saveToGallerySettingsActivity.getThemedColor(i2), R.drawable.msg_filled_data_photos);
                saveToGallerySettingsActivity.b0(kxbVar, i2);
                return;
            }
            kxbVar.f(wi6.M0(2131745503, null), c0.b, false);
            int i3 = p0c.Rj;
            kxbVar.c(saveToGallerySettingsActivity.getThemedColor(i3), R.drawable.msg_filled_data_videos);
            saveToGallerySettingsActivity.b0(kxbVar, i3);
            return;
        }
        if (((z3a) arrayList.get(i)).a == 7) {
            wxb wxbVar = (wxb) view;
            if (i != saveToGallerySettingsActivity.h) {
                wxbVar.setText(((z3a) arrayList.get(i)).d);
                return;
            }
            long j = saveToGallerySettingsActivity.c0().c;
            if (saveToGallerySettingsActivity.c != null) {
                wxbVar.setText(wi6.a0("SaveToGalleryVideoHintCurrent", null, 2131745506, new Object[0]));
                return;
            }
            int i4 = saveToGallerySettingsActivity.a;
            if (i4 == 1) {
                wxbVar.setText(wi6.a0("SaveToGalleryVideoHintUser", null, 2131745504, new Object[0]));
                return;
            } else if (i4 == 4) {
                wxbVar.setText(wi6.a0("SaveToGalleryVideoHintChannels", null, 2131745507, new Object[0]));
                return;
            } else {
                if (i4 == 2) {
                    wxbVar.setText(wi6.a0("SaveToGalleryVideoHintGroup", null, 2131745505, new Object[0]));
                    return;
                }
                return;
            }
        }
        if (((z3a) arrayList.get(i)).a == 5) {
            ((jm5) view).setText(((z3a) arrayList.get(i)).d);
            return;
        }
        if (((z3a) arrayList.get(i)).a == 2) {
            wnc wncVar = (wnc) view;
            b4a b4aVar = ((z3a) arrayList.get(i)).c;
            TLObject d2 = saveToGallerySettingsActivity.getMessagesController().d2(b4aVar.d);
            if (d2 instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) d2;
                str = user.self ? wi6.M0(2131745491, null) : yx2.m(0, user.first_name, user.last_name);
            } else {
                str = d2 instanceof TLRPC.Chat ? ((TLRPC.Chat) d2).title : null;
            }
            wncVar.setSelfAsSavedMessages(true);
            StringBuilder sb = new StringBuilder();
            if (b4aVar.a()) {
                if (b4aVar.a) {
                    sb.append(wi6.M0(2131745510, null));
                }
                if (b4aVar.b) {
                    if (sb.length() != 0) {
                        sb.append(", ");
                    }
                    long j2 = b4aVar.c;
                    if (j2 <= 0 || j2 >= 4194304000L) {
                        sb.append(wi6.a0("SaveToGalleryVideos", null, 2131745503, new Object[0]));
                    } else {
                        sb.append(wi6.a0("SaveToGalleryVideosUpTo", null, 2131745502, bm.j0(j2, true, false)));
                    }
                }
            } else {
                sb.append(wi6.M0(2131745511, null));
            }
            wncVar.d(d2, str, sb, i == arrayList.size() - 1 || ((z3a) arrayList.get(i + 1)).a == 2);
        }
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        TLObject M0;
        int i3;
        View view2;
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.d;
        View view3 = null;
        switch (i) {
            case 1:
                gxb gxbVar = new gxb(viewGroup.getContext());
                gxbVar.o(R.drawable.msg_contact_add, wi6.M0(2131747516, null), true);
                gxbVar.g(p0c.p6, p0c.o6);
                r1c.h(p0c.X5, null, gxbVar);
                view3 = gxbVar;
                break;
            case 2:
                View wncVar = new wnc(4, 0, null, viewGroup.getContext(), false, false);
                r1c.h(p0c.X5, null, wncVar);
                view = wncVar;
                view3 = view;
                break;
            case 3:
                view2 = new aoa(viewGroup.getContext(), (nu9) null);
                view3 = view2;
                break;
            case 4:
                gxb gxbVar2 = new gxb(viewGroup.getContext());
                gxbVar2.k(wi6.M0(2131747508, null), false);
                gxbVar2.g(-1, p0c.j7);
                r1c.h(p0c.X5, null, gxbVar2);
                view2 = gxbVar2;
                view3 = view2;
                break;
            case 5:
                View jm5Var = new jm5(viewGroup.getContext());
                r1c.h(p0c.X5, null, jm5Var);
                view2 = jm5Var;
                view3 = view2;
                break;
            case 6:
                View kxbVar = new kxb(viewGroup.getContext());
                r1c.h(p0c.X5, null, kxbVar);
                view2 = kxbVar;
                view3 = view2;
                break;
            case 7:
                view3 = new wxb(viewGroup.getContext());
                break;
            case 8:
                LinearLayout linearLayout = new LinearLayout(saveToGallerySettingsActivity.getParentActivity());
                linearLayout.setOrientation(1);
                q9a q9aVar = new q9a(saveToGallerySettingsActivity.getParentActivity());
                FrameLayout frameLayout = new FrameLayout(saveToGallerySettingsActivity.getParentActivity());
                a4a a4aVar = new a4a(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                a4aVar.setTextSize(bm.M(13.0f));
                a4aVar.setText(bm.j0(524288L, true, false));
                frameLayout.addView(a4aVar, o6f.e(-2, -2, 83));
                a4a a4aVar2 = new a4a(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                a4aVar2.setTextSize(bm.M(13.0f));
                frameLayout.addView(a4aVar2, o6f.e(-2, -2, 81));
                a4a a4aVar3 = new a4a(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                a4aVar3.setTextSize(bm.M(13.0f));
                a4aVar3.setText(bm.j0(4194304000L, true, false));
                frameLayout.addView(a4aVar3, o6f.e(-2, -2, 85));
                linearLayout.addView(frameLayout, o6f.t(-1, 20, 0, 21, 10, 21, 0));
                linearLayout.addView(q9aVar, o6f.t(-1, 38, 0, 5, 0, 5, 4));
                long j = saveToGallerySettingsActivity.c0().c;
                if (j < 0 || j > 4194304000L) {
                    j = 4194304000L;
                }
                q9aVar.setReportChanges(true);
                q9aVar.setDelegate(new ko2(this, q9aVar, a4aVar, a4aVar2, a4aVar3));
                q9aVar.setProgress(((float) j) > 7.340032E7f ? o40.B(j - 104857600, 4.0894464E9f, 0.3f, 0.7f) : ((j - 524288) / 1.0433331E8f) * 0.7f);
                q9aVar.y.l(false, q9aVar.getProgress());
                r1c.h(p0c.X5, null, linearLayout);
                view = linearLayout;
                view3 = view;
                break;
            case 9:
                vnc vncVar = new vnc(saveToGallerySettingsActivity.getParentActivity(), saveToGallerySettingsActivity.getResourceProvider());
                if (qi3.D(saveToGallerySettingsActivity.b)) {
                    i3 = ((e) saveToGallerySettingsActivity).currentAccount;
                    M0 = pk7.u1(i3).Z1(Long.valueOf(saveToGallerySettingsActivity.b));
                } else {
                    i2 = ((e) saveToGallerySettingsActivity).currentAccount;
                    M0 = pk7.u1(i2).M0(Long.valueOf(-saveToGallerySettingsActivity.b));
                }
                vncVar.a(null, M0);
                r1c.h(p0c.X5, saveToGallerySettingsActivity.getResourceProvider(), vncVar);
                view2 = vncVar;
                view3 = view2;
                break;
            case 10:
                view2 = new aoa(viewGroup.getContext(), (nu9) null);
                view3 = view2;
                break;
        }
        return j47.h(view3, view3, -1, -2);
    }
}
