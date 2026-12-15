// default package

import android.content.Context;
import android.graphics.Point;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.LanguageSelectActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class y56 extends zf9 {
    public final /* synthetic */ byte c;
    public final Context d;
    public final boolean e;
    public final /* synthetic */ e f;

    public /* synthetic */ y56(e eVar, Context context, boolean z, byte b) {
        this.c = b;
        this.f = eVar;
        this.d = context;
        this.e = z;
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        switch (this.c) {
            case 0:
                int i = bh9Var.f;
                if (i == 0 || i == 4 || i == 5 || i == 2) {
                    break;
                }
                break;
            default:
                if (bh9Var.f == 0) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // fg9
    public final int b() {
        int i;
        byte b = this.c;
        e eVar = this.f;
        boolean z = this.e;
        switch (b) {
            case 0:
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) eVar;
                if (z) {
                    ArrayList arrayList = languageSelectActivity.e;
                    if (arrayList != null) {
                        return arrayList.size();
                    }
                    return 0;
                }
                if (languageSelectActivity.getMessagesController().N2() || languageSelectActivity.getMessagesController().M2()) {
                    int i2 = languageSelectActivity.getMessagesController().N2() ? 3 : 2;
                    if (languageSelectActivity.getMessagesController().M2() && !languageSelectActivity.getMessagesController().N3()) {
                        i2++;
                    }
                    if (languageSelectActivity.g0() || languageSelectActivity.h0()) {
                        i2++;
                    }
                    i = i2 + 1;
                } else {
                    i = 1;
                }
                int size = languageSelectActivity.f.size() + i + 1;
                return !languageSelectActivity.h.isEmpty() ? size + languageSelectActivity.h.size() + 1 : size;
            default:
                vm9 vm9Var = (vm9) eVar;
                if (!z) {
                    return vm9Var.h.size() + (vm9Var.e < 0 ? 0 : 1);
                }
                ArrayList arrayList2 = vm9Var.f;
                if (arrayList2 != null) {
                    return arrayList2.size();
                }
                return 0;
        }
    }

    @Override // fg9
    public final int d(int i) {
        int i2;
        byte b = this.c;
        e eVar = this.f;
        boolean z = this.e;
        switch (b) {
            case 0:
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) eVar;
                if (!z) {
                    if (languageSelectActivity.getMessagesController().N2() || languageSelectActivity.getMessagesController().M2()) {
                        int i3 = i - 1;
                        if (i != 0) {
                            if (languageSelectActivity.getMessagesController().N2()) {
                                int i4 = i - 2;
                                if (i3 == 0) {
                                    languageSelectActivity.manualTranslationPosition = i;
                                    break;
                                } else {
                                    i3 = i4;
                                }
                            } else {
                                languageSelectActivity.manualTranslationPosition = -1;
                            }
                            if (!languageSelectActivity.getMessagesController().M2() || languageSelectActivity.getMessagesController().N3()) {
                                languageSelectActivity.autoTranslationPosition = -1;
                            } else {
                                int i5 = i3 - 1;
                                if (i3 == 0) {
                                    languageSelectActivity.autoTranslationPosition = i;
                                } else {
                                    i3 = i5;
                                }
                            }
                            if (languageSelectActivity.g0() || languageSelectActivity.h0()) {
                                languageSelectActivity.doNotTranslatePosition = i;
                                int i6 = i3 - 1;
                                if (i3 != 0) {
                                    i3 = i6;
                                }
                            }
                            i2 = i3 - 1;
                            if (i3 == 0) {
                                languageSelectActivity.n = i;
                                break;
                            }
                        }
                    } else {
                        i2 = i;
                    }
                    int i7 = i2 - 1;
                    if (i2 != 0) {
                        if (!languageSelectActivity.h.isEmpty()) {
                            if (i7 != languageSelectActivity.h.size()) {
                                if (i7 == languageSelectActivity.f.size() + languageSelectActivity.h.size() + 1) {
                                }
                            }
                        }
                        if (!languageSelectActivity.h.isEmpty() || i7 != languageSelectActivity.f.size()) {
                            languageSelectActivity.r = i - i7;
                        }
                    }
                }
                break;
            default:
                if (z || i != ((vm9) eVar).e) {
                    break;
                }
                break;
        }
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:171:0x02dd, code lost:
    
        if (r2 == (r0.e.size() - 1)) goto L171;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x0331, code lost:
    
        r0 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003d, code lost:
    
        if (r2 == (r0.f.size() - 1)) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x032f, code lost:
    
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x0301, code lost:
    
        if (r2 == (r0.h.size() - 1)) goto L171;
     */
    /* JADX WARN: Code restructure failed: missing block: B:200:0x032d, code lost:
    
        if (r2 == (r0.f.size() - 1)) goto L171;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0064, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0062, code lost:
    
        if (r2 == (r0.h.size() - 1)) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0184, code lost:
    
        if (r4 <= java.lang.Math.min((r8.x - bm.M(34.0f)) / 2.0f, (r8.x - bm.M(84.0f)) - r1.getTextView().getPaint().measureText(r2))) goto L79;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0189  */
    @Override // fg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(bh9 bh9Var, int i) {
        ci6 ci6Var;
        boolean z;
        int i2;
        int i3;
        String sb;
        boolean z2;
        int i4 = i;
        byte b = this.c;
        boolean z3 = this.e;
        CharSequence charSequence = null;
        r5 = null;
        r5 = null;
        r5 = null;
        sec secVar = null;
        charSequence = null;
        e eVar = this.f;
        switch (b) {
            case 0:
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) eVar;
                int i5 = bh9Var.f;
                View view = bh9Var.a;
                if (i5 == 0) {
                    if (!z3) {
                        i4 -= languageSelectActivity.r;
                    }
                    svb svbVar = (svb) view;
                    svbVar.c();
                    if (!z3) {
                        if (!languageSelectActivity.h.isEmpty() && i4 >= 0 && i4 < languageSelectActivity.h.size()) {
                            ci6Var = (ci6) languageSelectActivity.h.get(i4);
                            break;
                        } else {
                            if (!languageSelectActivity.h.isEmpty()) {
                                i4 = zu2.i(1, i4, languageSelectActivity.h);
                            }
                            ci6Var = (i4 < 0 || i4 >= languageSelectActivity.f.size()) ? null : (ci6) languageSelectActivity.f.get(i4);
                            break;
                        }
                    } else {
                        ci6Var = (i4 < 0 || i4 >= languageSelectActivity.e.size()) ? null : (ci6) languageSelectActivity.e.get(i4);
                        break;
                    }
                    if (ci6Var != null) {
                        boolean h = ci6Var.h();
                        String str = ci6Var.a;
                        if (h) {
                            svbVar.b(String.format("%1$s (%2$s)", str, fi6.M0(2131748772, null)), ci6Var.b, !z);
                        } else {
                            svbVar.b(str, ci6Var.b, !z);
                        }
                    }
                    svbVar.setChecked(ci6Var == fi6.D0().B);
                    break;
                } else {
                    if (i5 == 2) {
                        tub tubVar = (tub) view;
                        View view2 = tubVar.e;
                        TextView textView = tubVar.d;
                        TextView textView2 = tubVar.c;
                        boolean z4 = tubVar.I;
                        boolean z5 = fi6.a0;
                        if (z4 != z5) {
                            tubVar.I = z5;
                            textView2.setGravity((z5 ? 5 : 3) | 16);
                            tubVar.removeView(textView2);
                            boolean z6 = fi6.a0;
                            tubVar.addView(textView2, x2f.d(-1, -1.0f, (z6 ? 5 : 3) | 48, z6 ? 70.0f : tubVar.F, 0.0f, z6 ? tubVar.F : 70.0f, 0.0f));
                            textView.setGravity(fi6.a0 ? 5 : 3);
                            tubVar.removeView(textView);
                            boolean z7 = fi6.a0;
                            tubVar.addView(textView, x2f.d(-2, -2.0f, (z7 ? 5 : 3) | 48, z7 ? 64.0f : tubVar.F, 36.0f, z7 ? tubVar.F : 64.0f, 0.0f));
                            tubVar.removeView(view2);
                            tubVar.addView(view2, x2f.d(37, 20.0f, (fi6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
                        }
                        i2 = languageSelectActivity.manualTranslationPosition;
                        if (i4 != i2) {
                            i3 = languageSelectActivity.autoTranslationPosition;
                            if (i4 == i3) {
                                CharSequence M0 = fi6.M0(2131744960, null);
                                boolean g0 = languageSelectActivity.g0();
                                if (!languageSelectActivity.h0() && !languageSelectActivity.g0()) {
                                    r6 = false;
                                }
                                tubVar.f(M0, g0, r6);
                                tubVar.setCheckBoxIcon(languageSelectActivity.getUserConfig().p() ? 0 : R.drawable.permission_locked);
                                break;
                            }
                        } else {
                            tubVar.f(fi6.M0(2131744961, null), languageSelectActivity.h0(), true);
                            tubVar.setCheckBoxIcon(0);
                            break;
                        }
                    } else if (i5 == 3) {
                        ((tl5) view).setText(fi6.M0((i4 == 0 && (languageSelectActivity.getMessagesController().N2() || languageSelectActivity.getMessagesController().M2())) ? 2131743513 : 2131748775, null));
                        break;
                    } else if (i5 == 4) {
                        nwb nwbVar = (nwb) view;
                        nwbVar.d();
                        HashSet d0 = vm9.d0();
                        String M02 = fi6.M0(2131751317, null);
                        try {
                            boolean[] zArr = new boolean[1];
                            if (d0.size() != 0) {
                                if (d0.size() != 1) {
                                    Iterator it = d0.iterator();
                                    StringBuilder sb2 = new StringBuilder();
                                    Object[] objArr = true;
                                    while (it.hasNext()) {
                                        String str2 = (String) it.next();
                                        if (objArr == false) {
                                            sb2.append(", ");
                                        }
                                        String A0 = qdc.A0(qdc.F0(str2, zArr, null, false));
                                        if (A0 != null) {
                                            sb2.append(A0);
                                            objArr = false;
                                        }
                                    }
                                    sb = sb2.toString();
                                    try {
                                        float measureText = nwbVar.getValueTextView().getPaint().measureText(sb);
                                        Point point = bm.q;
                                        break;
                                    } catch (Exception unused) {
                                        break;
                                    }
                                } else {
                                    charSequence = qdc.A0(qdc.F0((String) d0.iterator().next(), zArr, null, false));
                                }
                            } else {
                                charSequence = "";
                            }
                        } catch (Exception unused2) {
                        }
                        if (charSequence == null) {
                            charSequence = String.format(fi6.J0(d0.size(), "Languages"), Integer.valueOf(d0.size()));
                        }
                        nwbVar.c(M02, charSequence, true, false);
                        break;
                    } else if (i5 == 5) {
                        ((nwb) view).d();
                        break;
                    } else if (i5 == 6) {
                        fvb fvbVar = (fvb) view;
                        gg1 gg1Var = fvbVar.a;
                        boolean z8 = fvbVar.n;
                        boolean z9 = fi6.a0;
                        if (z8 != z9) {
                            fvbVar.n = z9;
                            gg1Var.setGravity(z9 ? 5 : 3);
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) gg1Var.getLayoutParams();
                            layoutParams.gravity = (fi6.a0 ? 5 : 3) | 48;
                            gg1Var.setLayoutParams(layoutParams);
                        }
                        if (i4 != languageSelectActivity.n) {
                            fvbVar.setTopPadding(0);
                            fvbVar.setBottomPadding(16);
                            break;
                        } else {
                            fvbVar.setText(fi6.M0(2131743512, null));
                            fvbVar.setTopPadding(11);
                            fvbVar.setBottomPadding(16);
                            break;
                        }
                    }
                }
                break;
            default:
                vm9 vm9Var = (vm9) eVar;
                int i6 = bh9Var.f;
                View view3 = bh9Var.a;
                if (i6 == 0) {
                    uub uubVar = (uub) view3;
                    if (z3) {
                        if (i4 >= 0 && i4 < vm9Var.f.size()) {
                            secVar = (sec) vm9Var.f.get(i4);
                        }
                        break;
                    } else {
                        int i7 = vm9Var.e;
                        if (i7 >= 0 && i4 > i7) {
                            i4--;
                        }
                        if (i4 >= 0 && i4 < vm9Var.h.size()) {
                            secVar = (sec) vm9Var.h.get(i4);
                            break;
                        }
                        z2 = false;
                    }
                    if (secVar != null) {
                        String str3 = secVar.c;
                        if (str3 == null) {
                            str3 = secVar.b;
                        }
                        uubVar.b(str3, secVar.b, false, !z2);
                        uubVar.setChecked(vm9Var.r.contains(secVar.a));
                        break;
                    }
                } else if (i6 == 1) {
                    break;
                }
                break;
        }
        return;
        charSequence = sb;
        if (charSequence == null) {
        }
        nwbVar.c(M02, charSequence, true, false);
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                if (i != 0) {
                    view = i != 2 ? i != 3 ? (i == 4 || i == 5) ? new nwb(context) : i != 6 ? new wla(context, (ms9) null) : new fvb(context) : new tl5(context) : new tub(context);
                } else {
                    svb svbVar = new svb(context);
                    svbVar.e = 50;
                    svbVar.n = (byte) 21;
                    TextView textView = new TextView(context);
                    svbVar.a = textView;
                    xyb.X(textView, vxb.A6, null);
                    zs8.x(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    textView.setGravity((fi6.a0 ? 5 : 3) | 16);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView.setEllipsize(truncateAt);
                    boolean z = fi6.a0;
                    svbVar.addView(textView, x2f.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 21.0f : 64.0f, 0.0f, z ? 64.0f : 21.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    svbVar.b = textView2;
                    xyb.X(textView2, vxb.t6, null);
                    textView2.setTextSize(1, 13.0f);
                    textView2.setGravity(fi6.a0 ? 5 : 3);
                    textView2.setLines(1);
                    textView2.setMaxLines(1);
                    textView2.setSingleLine(true);
                    textView2.setPadding(0, 0, 0, 0);
                    textView2.setEllipsize(truncateAt);
                    boolean z2 = fi6.a0;
                    svbVar.addView(textView2, x2f.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21.0f : 64.0f, 36.0f, z2 ? 64.0f : 21.0f, 0.0f));
                    RadioButton radioButton = new RadioButton(context);
                    svbVar.c = radioButton;
                    radioButton.setSize(bm.M(20.0f));
                    xyb.O(radioButton, vxb.a7, vxb.b7, null);
                    svbVar.addView(radioButton, x2f.d(20, 20.0f, (fi6.a0 ? 5 : 3) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
                    svbVar.h = fi6.a0;
                    svbVar.setClipChildren(false);
                    view = svbVar;
                }
                return new kf9(view);
            default:
                if (i == 0) {
                    view2 = new uub(context);
                } else if (i != 2) {
                    view2 = new wla(context, (ms9) null);
                } else {
                    tl5 tl5Var = new tl5(context);
                    tl5Var.setText(fi6.M0(2131752083, null));
                    view2 = tl5Var;
                }
                return new kf9(view2);
        }
    }

    @Override // fg9
    public final void y(bh9 bh9Var) {
        switch (this.c) {
            case 0:
                View view = bh9Var.a;
                if (view instanceof svb) {
                    ((svb) view).c();
                    break;
                }
                break;
        }
    }
}
